/*
 * Copyright 2017 Jorge Campins y David Uzcategui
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
package meta.entidad.comun.operacion.rutinas;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.comun.configuracion.basica.Pagina;
import meta.entidad.comun.configuracion.basica.ext.Funcion;
import meta.entidad.comun.control.acceso.Usuario;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.FALSE, resourceType = ResourceType.OPERATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityReportOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.TRUE, mode = EntityViewMode.READING)
@EntityDetailView(enabled = Kleenean.TRUE, mode = EntityViewMode.READING)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
@EntityWarnings(aboutBusinessKey = Kleenean.FALSE)
public class EjecucionPasoRutina extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public EjecucionPasoRutina(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings(
            "funcion.tipoFuncion",
            "ejecucion.usuario"
        );
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        // <editor-fold defaultstate="collapsed" desc="localization of EjecucionPasoRutina's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "step execution");
        setLocalizedLabel(SPANISH, "ejecución de paso");
        setLocalizedShortLabel(ENGLISH, "step");
        setLocalizedShortLabel(SPANISH, "paso");
        setLocalizedCollectionLabel(ENGLISH, "Step Executions");
        setLocalizedCollectionLabel(SPANISH, "Ejecuciones de Pasos");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Step Executions") + " represents the "
            + "execution of an step within a routine"
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Ejecuciones de Pasos") + " representa la "
            + "ejecución de un paso dentro de una rutina"
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "execution of an step within a routine");
        setLocalizedShortDescription(SPANISH, "ejecución de un paso dentro de una rutina");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(main = Kleenean.TRUE, navigability = Navigability.BIDIRECTIONAL, view = MasterDetailView.TABLE_AND_DETAIL)
    @ColumnField(nullable = Kleenean.FALSE)
    public EjecucionRutinaUsuario ejecucion;

    @NameProperty
    @StringField(maxLength = 50)
    public StringProperty nombre;

    @DescriptionProperty
    @StringField(richTextFormat = Kleenean.TRUE)
    public StringProperty descripcion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE)
    public IntegerProperty numero;

    @ColumnField(nullable = Kleenean.FALSE)
//  20171213: remove foreign-key referring to Pagina
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME_AND_CHARACTER_KEY)
    public Pagina pagina;

    @ColumnField(nullable = Kleenean.FALSE)
//  20171213: remove foreign-key referring to Funcion
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME)
    public Funcion funcion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(anchorType = AnchorType.INLINE, anchor = "funcion")
    public BooleanProperty sinRestricciones;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(anchorType = AnchorType.INLINE, anchor = "funcion")
    public BooleanProperty retornarAlConfirmar;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(anchorType = AnchorType.INLINE, anchor = "funcion")
    public BooleanProperty obligatorio;

    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, hiddenWhenNull = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME)
    public EjecucionVariableRutina entrada;

    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, hiddenWhenNull = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME)
    public EjecucionVariableRutina salida;

    @StateProperty
    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, search = Kleenean.TRUE, defaultCondition = DefaultCondition.IF_NULL_ON_INSERT)
    public CondicionEjecucionPaso condicion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, overlay = Kleenean.TRUE, anchorType = AnchorType.INLINE, anchor = "condicion")
    public BooleanProperty condicionInferida;

    @UserProperty
    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    public Usuario usuarioCondicion;

    @ColumnField(nullable = Kleenean.FALSE)
    public TimestampProperty fechaHoraCondicion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE, defaultCondition = DefaultCondition.IF_NULL_ON_INSERT)
    public TimestampProperty fechaHoraCondicionBloqueada;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(hidden = Kleenean.TRUE)
    public TimestampProperty fechaHoraCondicionPendiente;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(hidden = Kleenean.TRUE)
    public TimestampProperty fechaHoraCondicionFinalizada;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(hidden = Kleenean.TRUE)
    public TimestampProperty fechaHoraCondicionOmitida;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        sinRestricciones.setDefaultValue(false);
        sinRestricciones.setInitialValue(false);
        /**/
        retornarAlConfirmar.setDefaultValue(false);
        retornarAlConfirmar.setInitialValue(false);
        /**/
        obligatorio.setDefaultValue(false);
        obligatorio.setInitialValue(false);
        /**/
        condicion.setDefaultValue(condicion.BLOQUEADA);
        condicion.setInitialValue(condicion.BLOQUEADA);
        /**/
        condicionInferida.setDefaultValue(false);
        condicionInferida.setInitialValue(false);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of EjecucionPasoRutina's properties">
        /**/
        ejecucion.setLocalizedLabel(ENGLISH, "routine");
        ejecucion.setLocalizedLabel(SPANISH, "rutina");
        /**/
        nombre.setLocalizedLabel(ENGLISH, "routine step name");
        nombre.setLocalizedLabel(SPANISH, "nombre del paso de rutina");
        nombre.setLocalizedShortLabel(ENGLISH, "name");
        nombre.setLocalizedShortLabel(SPANISH, "nombre");
        /**/
        descripcion.setLocalizedLabel(ENGLISH, "routine step description");
        descripcion.setLocalizedLabel(SPANISH, "descripción del paso de rutina");
        descripcion.setLocalizedShortLabel(ENGLISH, "description");
        descripcion.setLocalizedShortLabel(SPANISH, "descripción");
        /**/
        numero.setLocalizedLabel(ENGLISH, "step number");
        numero.setLocalizedLabel(SPANISH, "número del paso");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        funcion.setLocalizedAnchoredLabel(ENGLISH, "name");
        funcion.setLocalizedAnchoredLabel(SPANISH, "nombre");
        /**/
        sinRestricciones.setLocalizedLabel(ENGLISH, "unrestricted access");
        sinRestricciones.setLocalizedLabel(SPANISH, "acceso sin restricciones");
        /**/
        retornarAlConfirmar.setLocalizedLabel(ENGLISH, "return upon commit");
        retornarAlConfirmar.setLocalizedLabel(SPANISH, "retorno al confirmar");
        /**/
        obligatorio.setLocalizedLabel(ENGLISH, "mandatory");
        obligatorio.setLocalizedLabel(SPANISH, "obligatorio");
        /**/
        entrada.setLocalizedLabel(ENGLISH, "input variable");
        entrada.setLocalizedLabel(SPANISH, "variable de entrada");
        entrada.setLocalizedShortLabel(ENGLISH, "input");
        entrada.setLocalizedShortLabel(SPANISH, "entrada");
        entrada.setLocalizedDescription(ENGLISH, "variable that stores the instance for which the step should be executed"
            + "; its class must match that of the page's domain or master domain."
            + ", depending on whether it is an instance operation or a Master/Detail page, respectively");
        entrada.setLocalizedDescription(SPANISH, "variable que almacena la instancia para la que se debe ejecutar el paso"
            + "; su clase debe coincidir con la del dominio o dominio maestro de la página"
            + ", dependiendo de si se trata de una operación de instancia o una página Maestro/Detalle, respectivamente");
        /**/
        salida.setLocalizedLabel(ENGLISH, "output variable");
        salida.setLocalizedLabel(SPANISH, "variable de salida");
        salida.setLocalizedShortLabel(ENGLISH, "output");
        salida.setLocalizedShortLabel(SPANISH, "salida");
        salida.setLocalizedDescription(ENGLISH, "variable where the result of the step execution is stored");
        salida.setLocalizedDescription(SPANISH, "variable donde se almacena el resultado de la ejecución del paso");
        /**/
        condicion.setLocalizedLabel(ENGLISH, "condition");
        condicion.setLocalizedLabel(SPANISH, "condición");
        condicion.setLocalizedDescription(ENGLISH, "step execution condition");
        condicion.setLocalizedDescription(SPANISH, "condición de la ejecución del paso");
        /**/
        condicionInferida.setLocalizedLabel(ENGLISH, "inferred condition");
        condicionInferida.setLocalizedLabel(SPANISH, "condición inferida");
        condicionInferida.setLocalizedAnchoredLabel(ENGLISH, "inferred");
        condicionInferida.setLocalizedAnchoredLabel(SPANISH, "inferida");
        /**/
        fechaHoraCondicion.setLocalizedLabel(ENGLISH, "last transition timestamp");
        fechaHoraCondicion.setLocalizedLabel(SPANISH, "fecha y hora de última transición");
        fechaHoraCondicion.setLocalizedShortLabel(ENGLISH, "transition timestamp");
        fechaHoraCondicion.setLocalizedShortLabel(SPANISH, "fecha transición");
        fechaHoraCondicion.setLocalizedDescription(ENGLISH, "timestamp of the last lifecycle condition transition");
        fechaHoraCondicion.setLocalizedDescription(SPANISH, "fecha y hora de la última transición (cambio de condición)");
        fechaHoraCondicion.setDefaultValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        fechaHoraCondicion.setInitialValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        /**/
        fechaHoraCondicionBloqueada.setLocalizedLabel(ENGLISH, "blocked timestamp");
        fechaHoraCondicionBloqueada.setLocalizedLabel(SPANISH, "fecha y hora bloqueada");
        fechaHoraCondicionBloqueada.setLocalizedDescription(ENGLISH, "timestamp of the transition to the \"Blocked\" condition");
        fechaHoraCondicionBloqueada.setLocalizedDescription(SPANISH, "fecha y hora de la transición a la condición \"Bloqueada\"");
        fechaHoraCondicionBloqueada.setDefaultValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        fechaHoraCondicionBloqueada.setInitialValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        /**/
        fechaHoraCondicionPendiente.setLocalizedLabel(ENGLISH, "pending timestamp");
        fechaHoraCondicionPendiente.setLocalizedLabel(SPANISH, "fecha y hora pendiente");
        fechaHoraCondicionPendiente.setLocalizedDescription(ENGLISH, "timestamp of the transition to the \"Pending\" condition");
        fechaHoraCondicionPendiente.setLocalizedDescription(SPANISH, "fecha y hora de la transición a la condición \"Pendiente\"");
        /**/
        fechaHoraCondicionFinalizada.setLocalizedLabel(ENGLISH, "completed timestamp");
        fechaHoraCondicionFinalizada.setLocalizedLabel(SPANISH, "fecha y hora finalizada");
        fechaHoraCondicionFinalizada.setLocalizedDescription(ENGLISH, "timestamp of the transition to the \"Completed\" condition");
        fechaHoraCondicionFinalizada.setLocalizedDescription(SPANISH, "fecha y hora de la transición a la condición \"Finalizada\"");
        /**/
        fechaHoraCondicionOmitida.setLocalizedLabel(ENGLISH, "skipped timestamp");
        fechaHoraCondicionOmitida.setLocalizedLabel(SPANISH, "fecha y hora omitida");
        fechaHoraCondicionOmitida.setLocalizedDescription(ENGLISH, "timestamp of the transition to the \"Skipped\" condition");
        fechaHoraCondicionOmitida.setLocalizedDescription(SPANISH, "fecha y hora de la transición a la condición \"Omitida\"");
        /**/
        usuarioCondicion.setLocalizedLabel(ENGLISH, "last transition user");
        usuarioCondicion.setLocalizedLabel(SPANISH, "usuario de última transición");
        usuarioCondicion.setLocalizedShortLabel(ENGLISH, "transition user");
        usuarioCondicion.setLocalizedShortLabel(SPANISH, "usuario transición");
        usuarioCondicion.setLocalizedDescription(ENGLISH, "user who performed the last condition transition");
        usuarioCondicion.setLocalizedDescription(SPANISH, "usuario que realizó la última transición (cambio de condición)");
        usuarioCondicion.setDefaultValue(SpecialEntityValue.CURRENT_USER);
        usuarioCondicion.setInitialValue(SpecialEntityValue.CURRENT_USER);
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleLinks() {
        super.settleLinks();
        /**/
        linkForeignOwnerProperty(ejecucion.usuario);
        linkForeignSegmentProperty(ejecucion.usuario);
        /**/
    }

    protected Key uk_ejecucion_paso_rutina_0001;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        /**/
        uk_ejecucion_paso_rutina_0001.setUnique(true);
        uk_ejecucion_paso_rutina_0001.newKeyField(ejecucion, numero, id);
        /**/
        setOrderBy(uk_ejecucion_paso_rutina_0001);
        /**/
    }

    protected State bloqueada, pendiente, finalizada, omitida;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        bloqueada = condicion.isEqualTo(condicion.BLOQUEADA);
        bloqueada.setLocalizedShortLabel(ENGLISH, "Blocked");
        bloqueada.setLocalizedShortLabel(SPANISH, "Bloqueada");
        bloqueada.setLocalizedErrorMessage(ENGLISH, "the step execution is not in \"Blocked\" condition");
        bloqueada.setLocalizedErrorMessage(SPANISH, "la ejecución de paso no se encuentra en condición \"Bloqueada\"");
        bloqueada.setTransitionTimestamp(fechaHoraCondicionBloqueada);
        /**/
        pendiente = condicion.isEqualTo(condicion.PENDIENTE);
        pendiente.setLocalizedShortLabel(ENGLISH, "Pending");
        pendiente.setLocalizedShortLabel(SPANISH, "Pendiente");
        pendiente.setLocalizedErrorMessage(ENGLISH, "the step execution is not in \"Pending\" condition");
        pendiente.setLocalizedErrorMessage(SPANISH, "la ejecución de paso no se encuentra en condición \"Pendiente\"");
        pendiente.setTransitionTimestamp(fechaHoraCondicionPendiente);
        /**/
        finalizada = condicion.isEqualTo(condicion.FINALIZADA);
        finalizada.setLocalizedShortLabel(ENGLISH, "Completed");
        finalizada.setLocalizedShortLabel(SPANISH, "Finalizada");
        finalizada.setLocalizedErrorMessage(ENGLISH, "the step execution is not in \"Completed\" condition");
        finalizada.setLocalizedErrorMessage(SPANISH, "la ejecución de paso no se encuentra en condición \"Finalizada\"");
        finalizada.setTransitionTimestamp(fechaHoraCondicionFinalizada);
        /**/
        omitida = condicion.isEqualTo(condicion.OMITIDA);
        omitida.setLocalizedShortLabel(ENGLISH, "Skipped");
        omitida.setLocalizedShortLabel(SPANISH, "Omitida");
        omitida.setLocalizedErrorMessage(ENGLISH, "the step execution is not in \"Skipped\" condition");
        omitida.setLocalizedErrorMessage(SPANISH, "la ejecución de paso no se encuentra en condición \"Omitida\"");
        omitida.setTransitionTimestamp(fechaHoraCondicionOmitida);
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        BooleanExpression SELECT = funcion.tipoFuncion.isEqualTo(funcion.tipoFuncion.CONSULTA);
        sinRestricciones.setRenderingFilter(SELECT);
        /**/
        BooleanExpression UPSERT = funcion.tipoFuncion.isIn(funcion.tipoFuncion.CREACION, funcion.tipoFuncion.MODIFICACION);
        retornarAlConfirmar.setRenderingFilter(UPSERT);
        /**/
    }

    protected Desbloquear desbloquear;

    @OperationClass(access = OperationAccess.PRIVATE)
    @ProcessOperationClass(serviceable = Kleenean.FALSE)
    public class Desbloquear extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            setLocalizedLabel(ENGLISH, "unblock");
            setLocalizedLabel(SPANISH, "desbloquear");
            setLocalizedDescription(ENGLISH, "change the step execution condition to \"Pending\"");
            setLocalizedDescription(SPANISH, "cambiar la condición de la ejecución de paso a \"Pendiente\"");
            setLocalizedSuccessMessage(ENGLISH, "the step execution condition was successfully updated");
            setLocalizedSuccessMessage(SPANISH, "el cambio de condición de la ejecución de paso se ejecutó con éxito");
        }

        @InstanceReference
        protected EjecucionPasoRutina ejecucion;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            ejecucion.condicion.setCurrentValue(ejecucion.condicion.PENDIENTE);
            ejecucion.fechaHoraCondicion.setCurrentValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            ejecucion.usuarioCondicion.setCurrentValue(SpecialEntityValue.CURRENT_USER);
        }

    }

    protected Finalizar finalizar;

    @OperationClass(access = OperationAccess.PRIVATE)
    @ProcessOperationClass(serviceable = Kleenean.FALSE)
    public class Finalizar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            setLocalizedLabel(ENGLISH, "complete");
            setLocalizedLabel(SPANISH, "finalizar");
            setLocalizedDescription(ENGLISH, "change the step execution condition to \"Completed\"");
            setLocalizedDescription(SPANISH, "cambiar la condición de la ejecución de paso a \"Finalizada\"");
            setLocalizedSuccessMessage(ENGLISH, "the step execution condition was successfully updated");
            setLocalizedSuccessMessage(SPANISH, "el cambio de condición de la ejecución de paso se ejecutó con éxito");
        }

        @InstanceReference
        protected EjecucionPasoRutina ejecucion;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            ejecucion.condicion.setCurrentValue(ejecucion.condicion.FINALIZADA);
            ejecucion.fechaHoraCondicion.setCurrentValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            ejecucion.usuarioCondicion.setCurrentValue(SpecialEntityValue.CURRENT_USER);
        }

    }

    protected Omitir omitir;

    @OperationClass(access = OperationAccess.PRIVATE, confirmation = Kleenean.TRUE)
    @ProcessOperationClass(serviceable = Kleenean.FALSE)
    public class Omitir extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            setLocalizedLabel(ENGLISH, "skip");
            setLocalizedLabel(SPANISH, "omitir");
            setLocalizedDescription(ENGLISH, "change the step execution condition to \"Skipped\"");
            setLocalizedDescription(SPANISH, "cambiar la condición de la ejecución de paso a \"Omitida\"");
            setLocalizedSuccessMessage(ENGLISH, "the step execution condition was successfully updated");
            setLocalizedSuccessMessage(SPANISH, "el cambio de condición de la ejecución de paso se ejecutó con éxito");
        }

        @InstanceReference
        protected EjecucionPasoRutina ejecucion;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            ejecucion.condicion.setCurrentValue(ejecucion.condicion.OMITIDA);
            ejecucion.fechaHoraCondicion.setCurrentValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            ejecucion.usuarioCondicion.setCurrentValue(SpecialEntityValue.CURRENT_USER);
        }

    }

    @Override
    protected void settleOperations() {
        super.settleOperations();
        /**/
        insert.addTransition(null, bloqueada);
        desbloquear.addTransition(bloqueada, pendiente);
        finalizar.addTransition(pendiente, finalizada);
        omitir.addTransition(bloqueada, omitida);
        omitir.addTransition(pendiente, omitida);
        /**/
    }

}
