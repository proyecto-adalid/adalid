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
import meta.entidad.comun.control.acceso.Usuario;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.OPERATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityReportOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.TRUE, mode = EntityViewMode.READING,
    readingViewWesternToolbarSnippet = EjecucionRutinaUsuario.RVWTS, readingViewRowNumberSnippet = EjecucionRutinaUsuario.RVRNS)
@EntityDetailView(enabled = Kleenean.TRUE, mode = EntityViewMode.READING)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
@EntityWarnings(aboutBusinessKey = Kleenean.FALSE)
public class EjecucionRutinaUsuario extends AbstractPersistentEntity {

    static final String ERU = "/resources/snippets/base/entity/EjecucionRutinaUsuario/",
        RVWTS = ERU + "botonComenzarRutina",
        RVRNS = ERU + "botonContinuarRutina";

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public EjecucionRutinaUsuario(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        // <editor-fold defaultstate="collapsed" desc="localization of EjecucionRutina's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "routine execution");
        setLocalizedLabel(SPANISH, "ejecución de rutina");
        setLocalizedShortLabel(ENGLISH, "routine");
        setLocalizedShortLabel(SPANISH, "rutina");
        setLocalizedCollectionLabel(ENGLISH, "Routine Executions");
        setLocalizedCollectionLabel(SPANISH, "Ejecuciones de Rutinas");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Routine Executions") + " represents an "
            + "individual execution run of a routine"
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Ejecuciones de Rutinas") + " representa una "
            + "ejecución individual de una rutina"
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "individual execution run of a routine");
        setLocalizedShortDescription(SPANISH, "ejecución individual de una rutina");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @NameProperty
    public StringProperty nombre;

    @DescriptionProperty
    @StringField(richTextFormat = Kleenean.TRUE)
    public StringProperty descripcion;

    @OwnerProperty
    @SegmentProperty
    @ColumnField(nullable = Kleenean.FALSE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, search = Kleenean.TRUE)
    public Usuario usuario;

    @StateProperty
    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, search = Kleenean.TRUE, defaultCondition = DefaultCondition.IF_NULL_ON_INSERT)
    @EntityReferenceDisplay(style = EntityReferenceStyle.CHARACTER_KEY)
    public CondicionEjecucionRutina condicion;

    @UserProperty
    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    public Usuario usuarioCondicion;

    @ColumnField(nullable = Kleenean.FALSE)
    public TimestampProperty fechaHoraCondicion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE, defaultCondition = DefaultCondition.IF_NULL_ON_INSERT)
    public TimestampProperty fechaHoraCondicionIniciada;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(hidden = Kleenean.TRUE)
    public TimestampProperty fechaHoraCondicionFinalizada;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(hidden = Kleenean.TRUE)
    public TimestampProperty fechaHoraCondicionCancelada;

    @OneToMany(targetEntity = EjecucionPasoRutina.class, mappedBy = "ejecucion")
    @EntityCollectionField(detail = Kleenean.FALSE)
    EntityCollection pasos;

    @OneToMany(targetEntity = EjecucionVariableRutina.class, mappedBy = "ejecucion")
    @EntityCollectionField(detail = Kleenean.FALSE)
    EntityCollection variables;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        setOrderBy(condicion, id);
        /**/
        condicion.setDefaultValue(condicion.INICIADA);
        condicion.setInitialValue(condicion.INICIADA);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of EjecucionRutina's properties">
        /**/
        nombre.setLocalizedLabel(ENGLISH, "routine name");
        nombre.setLocalizedLabel(SPANISH, "nombre de la rutina");
        nombre.setLocalizedShortLabel(ENGLISH, "name");
        nombre.setLocalizedShortLabel(SPANISH, "nombre");
        /**/
        descripcion.setLocalizedLabel(ENGLISH, "routine description");
        descripcion.setLocalizedLabel(SPANISH, "descripción de la rutina");
        descripcion.setLocalizedShortLabel(ENGLISH, "description");
        descripcion.setLocalizedShortLabel(SPANISH, "descripción");
        /**/
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        usuario.setLocalizedDescription(ENGLISH, "user executing the routine");
        usuario.setLocalizedDescription(SPANISH, "usuario que ejecuta la rutina");
        /**/
        condicion.setLocalizedLabel(ENGLISH, "condition");
        condicion.setLocalizedLabel(SPANISH, "condición");
        condicion.setLocalizedDescription(ENGLISH, "execution lifecycle condition");
        condicion.setLocalizedDescription(SPANISH, "condición del ciclo de vida de la ejecución");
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
        fechaHoraCondicionIniciada.setLocalizedLabel(ENGLISH, "started timestamp");
        fechaHoraCondicionIniciada.setLocalizedLabel(SPANISH, "fecha y hora iniciada");
        fechaHoraCondicionIniciada.setLocalizedDescription(ENGLISH, "timestamp of the transition to the \"Started\" condition");
        fechaHoraCondicionIniciada.setLocalizedDescription(SPANISH, "fecha y hora de la transición a la condición \"Iniciada\"");
        fechaHoraCondicionIniciada.setDefaultValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        fechaHoraCondicionIniciada.setInitialValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        /**/
        fechaHoraCondicionFinalizada.setLocalizedLabel(ENGLISH, "finished timestamp");
        fechaHoraCondicionFinalizada.setLocalizedLabel(SPANISH, "fecha y hora finalizada");
        fechaHoraCondicionFinalizada.setLocalizedDescription(ENGLISH, "timestamp of the transition to the \"Finished\" condition");
        fechaHoraCondicionFinalizada.setLocalizedDescription(SPANISH, "fecha y hora de la transición a la condición \"Finalizada\"");
        /**/
        fechaHoraCondicionCancelada.setLocalizedLabel(ENGLISH, "cancelled timestamp");
        fechaHoraCondicionCancelada.setLocalizedLabel(SPANISH, "fecha y hora cancelada");
        fechaHoraCondicionCancelada.setLocalizedDescription(ENGLISH, "timestamp of the transition to the \"Cancelled\" condition");
        fechaHoraCondicionCancelada.setLocalizedDescription(SPANISH, "fecha y hora de la transición a la condición \"Cancelada\"");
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
    protected void settleCollections() {
        super.settleCollections();
        // <editor-fold defaultstate="collapsed" desc="localization of EjecucionRutina's collections">
        /**/
        pasos.setLocalizedLabel(ENGLISH, "executed steps");
        pasos.setLocalizedLabel(SPANISH, "pasos ejecutados");
        pasos.setLocalizedDescription(ENGLISH, "collection of step execution records for this routine");
        pasos.setLocalizedDescription(SPANISH, "colección de registros de ejecución de pasos de esta rutina");
        /**/
        variables.setLocalizedLabel(ENGLISH, "execution variables");
        variables.setLocalizedLabel(SPANISH, "variables de ejecución");
        variables.setLocalizedDescription(ENGLISH, "collection of runtime variable values for this execution");
        variables.setLocalizedDescription(SPANISH, "colección de valores de variables de esta ejecución");
        /**/
        // </editor-fold>
    }

    protected State iniciada, finalizadaSinOmisiones, finalizadaConOmisiones, cancelada;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        iniciada = condicion.isEqualTo(condicion.INICIADA);
        iniciada.setLocalizedShortLabel(ENGLISH, "Started");
        iniciada.setLocalizedShortLabel(SPANISH, "Iniciada");
        iniciada.setLocalizedErrorMessage(ENGLISH, "the routine execution is not in \"Started\" condition");
        iniciada.setLocalizedErrorMessage(SPANISH, "la ejecución de rutina no se encuentra en condición \"Iniciada\"");
        iniciada.setTransitionTimestamp(fechaHoraCondicionIniciada);
        iniciada.setLocalizedCollectionLabel(ENGLISH, "all routines that are neither finished nor cancelled");
        iniciada.setLocalizedCollectionLabel(SPANISH, "todas las rutinas no finalizadas ni canceladas");
        iniciada.setLocalizedCollectionShortLabel(ENGLISH, "Started routines");
        iniciada.setLocalizedCollectionShortLabel(SPANISH, "Rutinas iniciadas");
        /**/
        finalizadaSinOmisiones = condicion.isEqualTo(condicion.FINALIZADA_SIN_OMISIONES);
        finalizadaSinOmisiones.setLocalizedShortLabel(ENGLISH, "Finished without omissions");
        finalizadaSinOmisiones.setLocalizedShortLabel(SPANISH, "Finalizada sin omisiones");
        finalizadaSinOmisiones.setLocalizedErrorMessage(ENGLISH, "the routine execution is not in \"Finished without omissions\" condition");
        finalizadaSinOmisiones.setLocalizedErrorMessage(SPANISH, "la ejecución de rutina no se encuentra en condición \"Finalizada sin omisiones\"");
        finalizadaSinOmisiones.setTransitionTimestamp(fechaHoraCondicionFinalizada);
        /**/
        finalizadaConOmisiones = condicion.isEqualTo(condicion.FINALIZADA_CON_OMISIONES);
        finalizadaConOmisiones.setLocalizedShortLabel(ENGLISH, "Finished with omissions");
        finalizadaConOmisiones.setLocalizedShortLabel(SPANISH, "Finalizada con omisiones");
        finalizadaConOmisiones.setLocalizedErrorMessage(ENGLISH, "the routine execution is not in \"Finished with omissions\" condition");
        finalizadaConOmisiones.setLocalizedErrorMessage(SPANISH, "la ejecución de rutina no se encuentra en condición \"Finalizada con omisiones\"");
        finalizadaConOmisiones.setTransitionTimestamp(fechaHoraCondicionFinalizada);
        /**/
        cancelada = condicion.isEqualTo(condicion.CANCELADA);
        cancelada.setLocalizedShortLabel(ENGLISH, "Cancelled");
        cancelada.setLocalizedShortLabel(SPANISH, "Cancelada");
        cancelada.setLocalizedErrorMessage(ENGLISH, "the routine execution is not in \"Cancelled\" condition");
        cancelada.setLocalizedErrorMessage(SPANISH, "la ejecución de rutina no se encuentra en condición \"Cancelada\"");
        cancelada.setTransitionTimestamp(fechaHoraCondicionCancelada);
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        addSelectSegment(iniciada, true);
    }

    protected Finalizar finalizar;

    @OperationClass(access = OperationAccess.PRIVATE)
    @ProcessOperationClass(serviceable = Kleenean.FALSE)
    public class Finalizar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            setLocalizedLabel(ENGLISH, "finish");
            setLocalizedLabel(SPANISH, "finalizar");
            setLocalizedDescription(ENGLISH, "change the routine execution condition to \"Finished\"");
            setLocalizedDescription(SPANISH, "cambiar la condición de la ejecución de rutina a \"Finalizada\"");
            setLocalizedSuccessMessage(ENGLISH, "the routine execution condition was successfully updated");
            setLocalizedSuccessMessage(SPANISH, "el cambio de condición de la ejecución de rutina se ejecutó con éxito");
        }

        @InstanceReference
        protected EjecucionRutinaUsuario ejecucion;

        @Override
        protected void settleParameters() {
            super.settleParameters();
//          ejecucion.condicion.setCurrentValue(ejecucion.condicion.FINALIZADA);
            ejecucion.fechaHoraCondicion.setCurrentValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            ejecucion.usuarioCondicion.setCurrentValue(SpecialEntityValue.CURRENT_USER);
        }

    }

    protected Cancelar cancelar;

    @OperationClass(access = OperationAccess.RESTRICTED, confirmation = Kleenean.TRUE)
    @ProcessOperationClass(serviceable = Kleenean.FALSE)
    public class Cancelar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            setLocalizedLabel(ENGLISH, "cancel");
            setLocalizedLabel(SPANISH, "cancelar");
            setLocalizedDescription(ENGLISH, "change the routine execution condition to \"Cancelled\"");
            setLocalizedDescription(SPANISH, "cambiar la condición de la ejecución de rutina a \"Cancelada\"");
            setLocalizedSuccessMessage(ENGLISH, "the routine execution condition was successfully updated");
            setLocalizedSuccessMessage(SPANISH, "el cambio de condición de la ejecución de rutina se ejecutó con éxito");
        }

        @InstanceReference
        protected EjecucionRutinaUsuario ejecucion;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            ejecucion.condicion.setCurrentValue(ejecucion.condicion.CANCELADA);
            ejecucion.fechaHoraCondicion.setCurrentValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            ejecucion.usuarioCondicion.setCurrentValue(SpecialEntityValue.CURRENT_USER);
        }

    }

    @Override
    protected void settleOperations() {
        super.settleOperations();
        /**/
        insert.addTransition(null, iniciada);
        finalizar.addTransition(iniciada, finalizadaSinOmisiones);
        finalizar.addTransition(iniciada, finalizadaConOmisiones);
        cancelar.addTransition(iniciada, cancelada);
        /**/
    }

}
