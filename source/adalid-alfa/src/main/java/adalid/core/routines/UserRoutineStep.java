/*
 * Copyright 2017-2026 Jorge Campins y David Uzcategui
 *
 * Este archivo forma parte de Adalid.
 *
 * Adalid es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos de la
 * licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Adalid se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA; sin
 * siquiera las garantias implicitas de COMERCIALIZACION e IDONEIDAD PARA UN PROPOSITO PARTICULAR.
 *
 * Para mas detalles vea la licencia "GNU General Public License" en http://www.gnu.org/licenses
 */
package adalid.core.routines;

import adalid.commons.util.*;
import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.wrappers.*;
import java.lang.reflect.Field;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class UserRoutineStep {

    UserRoutineStep(UserRoutine routine, Class<? extends Entity> entityClass, int number) {
        _routine = routine;
        _entityClass = entityClass;
        _number = number;
        _id = 0 - LongUtils.getNewId();
    }

    private final UserRoutine _routine;

    public UserRoutine getRoutine() {
        return _routine;
    }

    private final Class<? extends Entity> _entityClass;

    public Class<? extends Entity> getEntityClass() {
        return _entityClass;
    }

    private Entity _entity;

    public Entity getEntity() {
        return _entity;
    }

    void setEntity(Entity entity) {
        _entity = entity;
    }

    private final int _number;

    public int getNumber() {
        return _number;
    }

    private final Long _id;

    public Long getId() {
        return _id;
    }

    private String _name;

    public String getName() {
        return _name == null ? defaultName() : _name;
    }

    private String defaultName() {
        return _operation == null ? Integer.toString(_number)
            : (_operation.getWrapper() instanceof ArtifactWrapper aw) ? aw.getValidDefaultLabel() : StrUtils.getWordyString(_operation.getName());
    }

    /**
     * El método setName se utiliza para establecer el nombre del paso de la rutina.
     * <p>
     * La invocación de este método es opcional si el paso tiene asociada una operación o función, ya que el framework deriva automáticamente el
     * nombre predeterminado a partir de la etiqueta de dicha operación (o el número de orden del paso si no hay operación asociada).
     *
     * @param name nombre del paso
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setName(String name) {
        _name = StringUtils.trimToNull(name);
        return this;
    }

    private String _description;

    public String getDescription() {
        String description = description();
        return description == null || _descriptionName != null ? description : StringEscapeUtils.escapeHtml(description);
    }

    private String description() {
        return _description == null ? defaultDescription() : _description;
    }

    private String defaultDescription() {
        return _operation == null ? null : _operation.getDefaultDescription();
    }

    /**
     * El método setDescription se utiliza para establecer la descripción o instrucciones operativas específicas del paso mediante una cadena de texto
     * o fragmento HTML en línea.
     * <p>
     * Para descripciones extensas, estructuradas con listas o formateadas con estilos enriquecidos, se recomienda utilizar un archivo HTML externo
     * mediante {@link #setDescriptionName(String)}.
     * <p>
     * Por omisión, el paso adopta automáticamente la descripción predeterminada de la operación asociada.
     *
     * @param description descripción o instrucciones del paso
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setDescription(String description) {
        _description = StringUtils.trimToNull(description);
        return this;
    }

    private String _descriptionName;

    public String getDescriptionName() {
        return _descriptionName;
    }

    /**
     * El método setDescriptionName se utiliza para establecer el nombre del recurso externo (archivo HTML) que contiene la descripción o
     * instrucciones enriquecidas del paso.
     * <p>
     * El archivo HTML debe ubicarse en el subdirectorio {@code html/meta/rutina/{nombre_clase_rutina}} dentro de {@code src/main/resources}, donde
     * {@code {nombre_clase_rutina}} corresponde al nombre simple de la clase Java de la rutina que contiene este paso.
     * <p>
     * La extensión {@code .html} se infiere automáticamente si se omite.
     *
     * @param descriptionName nombre del archivo o recurso HTML de descripción del paso (con o sin extensión .html)
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setDescriptionName(String descriptionName) {
        _descriptionName = StringUtils.trimToNull(descriptionName);
        return this;
    }

    private Class<? extends Operation> _operationClass;

    public Class<? extends Operation> getOperationClass() {
        return _operationClass;
    }

    /**
     * El método setExportOperationClass se utiliza para asociar una operación de exportación de archivos al paso de la rutina.
     * <p>
     * La asignación de la clase de operación configura implícitamente el tipo de presentación visual del paso como
     * {@link StepDisplayType#PROCESSING_CONSOLE}.
     * <p>
     * Asimismo, el paso adopta automáticamente el nombre y la descripción predeterminados de la operación asignada, por lo que generalmente no es
     * necesario invocar {@link #setName(String)} ni {@link #setDescription(String)}.
     *
     * @param operationClass clase de la operación de exportación
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setExportOperationClass(Class<? extends ExportOperation> operationClass) {
        _operationClass = operationClass;
        return setDisplayType(operationClass);
    }

    /**
     * El método setReportOperationClass se utiliza para asociar una operación de generación de informes al paso de la rutina.
     * <p>
     * La asignación de la clase de operación configura implícitamente el tipo de presentación visual del paso como
     * {@link StepDisplayType#PROCESSING_CONSOLE}.
     * <p>
     * Asimismo, el paso adopta automáticamente el nombre y la descripción predeterminados de la operación asignada, por lo que generalmente no es
     * necesario invocar {@link #setName(String)} ni {@link #setDescription(String)}.
     *
     * @param operationClass clase de la operación de informe
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setReportOperationClass(Class<? extends ReportOperation> operationClass) {
        _operationClass = operationClass;
        _operationType = null;
        return setDisplayType(operationClass);
    }

    /**
     * El método setProcessOperationClass se utiliza para asociar una operación de procesamiento o proceso de negocio al paso de la rutina.
     * <p>
     * La asignación de la clase de operación configura implícitamente el tipo de presentación visual del paso como
     * {@link StepDisplayType#PROCESSING_CONSOLE}.
     * <p>
     * Asimismo, el paso adopta automáticamente el nombre y la descripción predeterminados de la operación asignada, por lo que generalmente no es
     * necesario invocar {@link #setName(String)} ni {@link #setDescription(String)}.
     *
     * @param operationClass clase de la operación de procesamiento
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setProcessOperationClass(Class<? extends ProcessOperation> operationClass) {
        _operationClass = operationClass;
        _operationType = null;
        return setDisplayType(operationClass);
    }

    private Operation _operation;

    public Operation getOperation() {
        return _operation;
    }

    void setOperation(Operation operation) {
        _operation = operation;
    }

    private BasicDatabaseOperationType _operationType;

    public BasicDatabaseOperationType getOperationType() {
        return _operationType;
    }

    /**
     * El método setOperationType se utiliza para establecer el tipo de operación básica de base de datos (SELECT, INSERT, UPDATE) que ejecutará el
     * paso.
     * <p>
     * La asignación del tipo de operación básica configura automáticamente la presentación visual predeterminada del paso
     * ({@link StepDisplayType#READING_TABLE} para {@code SELECT}, y {@link StepDisplayType#WRITING_DETAIL} para {@code INSERT} o {@code UPDATE}), por
     * lo que en la mayoría de los casos no es necesario invocar {@link #setDisplayType(StepDisplayType)} explícitamente.
     *
     * @param type tipo de operación básica de base de datos
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setOperationType(BasicDatabaseOperationType type) {
        _operationType = type;
        return setDisplayType(type);
    }

    private StepDisplayType _displayType;

    public StepDisplayType getDisplayType() {
        return _displayType;
    }

    /**
     * El método setDisplayType se utiliza para establecer explícitamente el tipo de vista o presentación visual que abrirá el paso (por ejemplo:
     * tabla de consulta, formulario de detalle, consola de procesamiento, etc.), anulando cualquier presentación inferida automáticamente a partir de
     * la operación o del tipo de operación.
     *
     * @param stepDisplayType tipo de presentación visual del paso
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setDisplayType(StepDisplayType stepDisplayType) {
        _displayType = stepDisplayType;
        _implicitDisplayType = false;
        return this;
    }

    private UserRoutineStep setDisplayType(Class<? extends Operation> operationClass) {
        _operationType = null;
        _displayType = operationClass == null ? null : StepDisplayType.PROCESSING_CONSOLE;
        _implicitDisplayType = true;
        return this;
    }

    private UserRoutineStep setDisplayType(BasicDatabaseOperationType type) {
        _operationClass = null;
        _displayType = switch (type) {
            case null ->
                null;
            case SELECT ->
                StepDisplayType.READING_TABLE;
            default ->
                StepDisplayType.WRITING_DETAIL;
        };
        _implicitDisplayType = true;
        return this;
    }

    private boolean _implicitDisplayType;

    public boolean isImplicitDisplayType() {
        return _implicitDisplayType;
    }

    public boolean noEntityDetailView() {
        if (_entityClass == null) {
            return true;
        }
        EntityDetailView detailView = _entityClass.getAnnotation(EntityDetailView.class);
        return detailView != null && detailView.enabled() == Kleenean.FALSE;
    }

    public boolean noMasterDetailView() {
        String referenceName = getReferenceName();
        if (referenceName == null) {
            return true;
        }
        for (Field field : _entityClass.getFields()) {
            if (referenceName.equals(field.getName())) {
                ManyToOne manyToOne = field.getAnnotation(ManyToOne.class);
                return manyToOne == null || manyToOne.view() != MasterDetailView.TABLE_AND_DETAIL;
            }
        }
        return true;
    }

    public DisplayMode getDisplayMode() {
        return _displayType == null ? DisplayMode.UNSPECIFIED : _displayType.getDisplayMode();
    }

    public DisplayFormat getDisplayFormat() {
        return _displayType == null ? DisplayFormat.UNSPECIFIED : _displayType.getDisplayFormat();
    }

    private Class<? extends Entity> _masterClass;

    public Class<? extends Entity> getMasterClass() {
        return _masterClass;
    }

    /**
     * El método setMasterClass se utiliza para establecer la clase de la entidad maestra cuando el paso opera sobre una vista maestro-detalle o
     * requiere contexto de una entidad padre.
     *
     * @param masterClass clase de la entidad maestra
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setMasterClass(Class<? extends Entity> masterClass) {
        _masterClass = masterClass;
        return this;
    }

    private Entity _master;

    public Entity getMaster() {
        return _master;
    }

    void setMaster(Entity entity) {
        _master = entity;
    }

    private String _referenceName;

    public String getReferenceName() {
        return _referenceName == null ? defaultReferenceName() : _referenceName;
    }

    private String defaultReferenceName() {
        if (_entityClass == null || _masterClass == null) {
            return null;
        }
        String first = null;
        for (Field field : _entityClass.getFields()) {
            if (_masterClass.equals(field.getType())) {
                ManyToOne manyToOne = field.getAnnotation(ManyToOne.class);
                if (manyToOne != null) {
                    MasterDetailView view = manyToOne.view();
                    if (view == MasterDetailView.TABLE || view == MasterDetailView.TABLE_AND_DETAIL) {
                        if (manyToOne.main() == Kleenean.TRUE) {
                            return field.getName();
                        }
                        if (first == null) {
                            first = field.getName();
                        }
                    }
                }
            }
        }
        return first;
    }

    /**
     * El método setReference se utiliza para establecer el nombre de la referencia o propiedad que vincula la entidad con su entidad maestra en
     * vistas maestro-detalle.
     *
     * @param reference nombre del campo o propiedad de referencia
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setReference(String reference) {
        _referenceName = reference;
        return this;
    }

    private EntityReference _reference;

    public EntityReference getEntityReference() {
        return _reference;
    }

    void setEntityReference(EntityReference reference) {
        _reference = reference;
    }

    private Display _display;

    public Display getDisplay() {
        return _display;
    }

    void setDisplay(Display display) {
        _display = display;
    }

    private boolean _unrestricted;

    public boolean isUnrestricted() {
        return _unrestricted;
    }

    /**
     * El método setUnrestricted se utiliza para indicar si el paso permite el acceso irrestricto sin aplicar filtros de búsqueda o restricciones
     * habituales de navegación.
     *
     * @param unrestricted true si el paso es irrestricto; false en caso contrario
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setUnrestricted(boolean unrestricted) {
        _unrestricted = unrestricted;
        return this;
    }

    private boolean _returnUponCommit;

    public boolean isReturnUponCommit() {
        return _returnUponCommit;
    }

    /**
     * El método setReturnUponCommit se utiliza para indicar si el diálogo modal del paso debe cerrarse automáticamente y retornar al centro de
     * control de rutinas inmediatamente después de confirmar la transacción (commit).
     *
     * @param returnUponCommit true para retornar al confirmar; false para permanecer en la pantalla
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setReturnUponCommit(boolean returnUponCommit) {
        _returnUponCommit = returnUponCommit;
        return this;
    }

    private boolean _mandatory;

    public boolean isMandatory() {
        return _mandatory;
    }

    /**
     * El método setMandatory se utiliza para establecer si el paso es obligatorio para la culminación de la rutina o si puede ser omitido.
     * <p>
     * Los pasos obligatorios no permiten ser omitidos en la interfaz y deben completarse exitosamente antes de que la rutina pueda ser finalizada.
     * Por defecto, los pasos son opcionales ({@code false}).
     *
     * @param mandatory true si el paso es obligatorio; false si es opcional
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setMandatory(boolean mandatory) {
        _mandatory = mandatory;
        return this;
    }

    private UserRoutineVariable _input;

    public UserRoutineVariable getInput() {
        return _input;
    }

    /**
     * El método setInput se utiliza para asignar la variable de entrada de la rutina que provee la instancia o datos necesarios para ejecutar este
     * paso (por ejemplo, el registro padre en una vista maestro-detalle o la entidad a modificar).
     *
     * @param input variable de entrada de la rutina
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setInput(UserRoutineVariable input) {
        _input = input;
        return this;
    }

    private UserRoutineVariable _output;

    public UserRoutineVariable getOutput() {
        return _output;
    }

    /**
     * El método setOutput se utiliza para asignar la variable de salida de la rutina donde se almacenará la instancia resultante de la ejecución de
     * este paso (por ejemplo, el registro creado en un INSERT o seleccionado en una consulta), permitiendo pasarla a pasos subsiguientes.
     *
     * @param output variable de salida de la rutina
     * @return esta instancia de paso de rutina (fluent)
     */
    public UserRoutineStep setOutput(UserRoutineVariable output) {
        _output = output;
        return this;
    }

}
