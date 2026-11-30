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
package meta.entidad.comun.configuracion.rutinas;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.parameters.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.comun.control.acceso.GrupoUsuario;
import meta.entidad.comun.control.acceso.Usuario;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE)
@EntityInsertOperation(enabled = Kleenean.TRUE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE, confirmation = Kleenean.TRUE)
@EntityTableView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING, inserts = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.TRUE)
public class RutinaUsuario extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public RutinaUsuario(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings(
            "entrada.rutina",
            "usuario.grupo"
        );
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of RutinaUsuario's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "routine");
        setLocalizedLabel(SPANISH, "rutina");
        setLocalizedCollectionLabel(ENGLISH, "Routines");
        setLocalizedCollectionLabel(SPANISH, "Rutinas");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Routines") + " represents a "
            + "sequence of steps the user must follow through the application interface to complete a task: "
            + "make a reservation, purchase a product, subscribe to something"
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Rutinas") + " representa una "
            + "secuencia de pasos que el usuario debe seguir a través de la interfaz de la aplicación para completar una tarea: "
            + "hacer una reserva, comprar un producto, suscribirse a algo"
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, ""
            + "sequence of steps the user must follow through the application interface to complete a task: "
            + "make a reservation, purchase a product, subscribe to something"
            + "");
        setLocalizedShortDescription(SPANISH, ""
            + "secuencia de pasos que el usuario debe seguir a través de la interfaz de la aplicación para completar una tarea: "
            + "hacer una reserva, comprar un producto, suscribirse a algo"
            + "");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @BusinessKey
    public StringProperty codigo;

    @NameProperty
    public StringProperty nombre;

    @DescriptionProperty
    @PropertyField(create = Kleenean.TRUE)
    @StringField(richTextFormat = Kleenean.TRUE)
    public StringProperty descripcion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, table = Kleenean.TRUE, report = Kleenean.TRUE, overlay = Kleenean.TRUE, prominent = Kleenean.FALSE)
    public BooleanProperty especial;

    @InactiveIndicator
    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, table = Kleenean.TRUE, report = Kleenean.TRUE, overlay = Kleenean.TRUE, prominent = Kleenean.FALSE)
    public BooleanProperty inactiva;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, table = Kleenean.TRUE, report = Kleenean.TRUE, overlay = Kleenean.TRUE, prominent = Kleenean.FALSE)
    public BooleanProperty inhabilitada;

    @UserProperty
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(hidden = Kleenean.TRUE)
    public Usuario usuario;

    @SegmentProperty
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.CHARACTER_KEY_AND_NAME, displayMode = DisplayMode.WRITING, returnUponCommit = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.TABLE_AND_DETAIL)
    @PropertyField(create = Kleenean.TRUE, update = Kleenean.TRUE, required = Kleenean.TRUE, hiddenWhenNull = Kleenean.TRUE, table = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public GrupoUsuario grupo;

    @OneToMany(targetEntity = VariableRutina.class)
    @EntityCollectionField(create = Kleenean.FALSE, update = Kleenean.FALSE, detail = Kleenean.FALSE)
    EntityCollection variables;

    @OneToMany(targetEntity = PasoRutina.class, mappedBy = "rutina")
    @EntityCollectionField(create = Kleenean.FALSE, update = Kleenean.FALSE, detail = Kleenean.FALSE)
    EntityCollection pasos;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        setOrderBy(nombre);
        /**/
        especial.setDefaultValue(false);
        especial.setInitialValue(false);
        /**/
        inactiva.setDefaultValue(true);
        inactiva.setInitialValue(true);
        /**/
        inhabilitada.setDefaultValue(false);
        inhabilitada.setInitialValue(false);
        /**/
//      grupo.setInitialValue(esRolEspecial.then(grupo.USUARIOS_ESPECIALES).otherwise(grupo.USUARIOS_ORDINARIOS));
//      grupo.setDefaultValue(esRolEspecial.then(grupo.USUARIOS_ESPECIALES).otherwise(grupo.USUARIOS_ORDINARIOS));
        grupo.setInitialValue(usuario.grupo);
        grupo.setDefaultValue(usuario.grupo);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RutinaUsuario's properties">
        /**/
        codigo.setLocalizedLabel(ENGLISH, "routine code");
        codigo.setLocalizedLabel(SPANISH, "código de la rutina");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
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
        especial.setLocalizedLabel(ENGLISH, "special");
        especial.setLocalizedLabel(SPANISH, "especial");
        especial.setLocalizedDescription(ENGLISH, "special routine indicator");
        especial.setLocalizedDescription(SPANISH, "indicador de rutina especial");
        /**/
        inactiva.setLocalizedLabel(ENGLISH, "inactive");
        inactiva.setLocalizedLabel(SPANISH, "inactiva");
        inactiva.setLocalizedDescription(ENGLISH, "inactive routine indicator");
        inactiva.setLocalizedDescription(SPANISH, "indicador de rutina inactiva");
        /**/
        inhabilitada.setLocalizedLabel(ENGLISH, "disabled");
        inhabilitada.setLocalizedLabel(SPANISH, "inhabilitada");
        inhabilitada.setLocalizedDescription(ENGLISH, "disabled routine indicator (permanently out of service)");
        inhabilitada.setLocalizedDescription(SPANISH, "indicador de rutina inhabilitada (permanentemente fuera de servicio)");
        /**/
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        usuario.setLocalizedDescription(ENGLISH, "user who added or last modified the routine");
        usuario.setLocalizedDescription(SPANISH, "usuario que agregó la rutina o la modificó por última vez");
        /**/
        grupo.setLocalizedLabel(ENGLISH, "user group");
        grupo.setLocalizedLabel(SPANISH, "grupo de usuarios");
        grupo.setLocalizedShortLabel(ENGLISH, "group");
        grupo.setLocalizedShortLabel(SPANISH, "grupo");
        grupo.setLocalizedDescription(ENGLISH, "group to which this routine belongs");
        grupo.setLocalizedDescription(SPANISH, "grupo al que pertenece esta rutina");
        grupo.setLocalizedTooltip(ENGLISH, "code of the group to which this routine belongs");
        grupo.setLocalizedTooltip(SPANISH, "código del grupo al que pertenece esta rutina");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleCollections() {
        super.settleCollections();
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RutinaUsuario's collections">
        /**/
        variables.setLocalizedLabel(ENGLISH, "routine variables");
        variables.setLocalizedLabel(SPANISH, "variables de la rutina");
        variables.setLocalizedShortLabel(ENGLISH, "variables");
        variables.setLocalizedShortLabel(SPANISH, "variables");
        variables.setLocalizedDescription(ENGLISH, "routine variable collection");
        variables.setLocalizedDescription(SPANISH, "colección de variables de la rutina");
        /**/
        pasos.setLocalizedLabel(ENGLISH, "routine steps");
        pasos.setLocalizedLabel(SPANISH, "pasos de la rutina");
        pasos.setLocalizedShortLabel(ENGLISH, "steps");
        pasos.setLocalizedShortLabel(SPANISH, "pasos");
        pasos.setLocalizedDescription(ENGLISH, "routine step collection");
        pasos.setLocalizedDescription(SPANISH, "colección de pasos de la rutina");
        /**/
        // </editor-fold>
    }

    Segment modificable;

    Check check101;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        modificable = and(not(especial), not(inhabilitada), inactiva);
        modificable.setLocalizedDescription(ENGLISH, "the routine is not a special routine, it is not disabled and it is currently inactive");
        modificable.setLocalizedDescription(SPANISH, "la rutina no es una rutina especial, no está inhabilitada y actualmente está inactiva");
        modificable.setLocalizedErrorMessage(ENGLISH, "the routine is a special routine, it is either disabled or currently active");
        modificable.setLocalizedErrorMessage(SPANISH, "la rutina es una rutina especial, está inhabilitada o actualmente está activa");
        /**/
        check101 = especial.xnor(codigo.startsWith("/"));
        check101.setLocalizedDescription(ENGLISH, "routine code must start with '/' if and only if it is a special routine");
        check101.setLocalizedDescription(SPANISH, "código de la rutina debe comenzar con '/' si y solo si es una rutina especial");
        check101.setLocalizedErrorMessage(ENGLISH, "routine code must start with '/' if and only if it is a special routine");
        check101.setLocalizedErrorMessage(SPANISH, "código de la rutina debe comenzar con '/' si y solo si es una rutina especial");
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        setUpdateFilter(modificable);
        setDeleteFilter(modificable);
        /**/
    }

    protected Activar activar;

    @OperationClass(confirmation = Kleenean.TRUE)
    @ProcessOperationClass(builtIn = true)
    public class Activar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of Activar's attributes">
            setLocalizedLabel(ENGLISH, "activate");
            setLocalizedLabel(SPANISH, "activar");
            setLocalizedDescription(ENGLISH, "activate a user routine that is currently inactive; "
                + "activation verifies that the routine has at least two steps and that every variable required as input to a step "
                + "is produced as output by a preceding step in the sequence; "
                + "once validated, publishes the routine making it available for execution by end users "
                + "and freezes its definition, preventing modification or deletion of the routine, its steps, and its variables "
                + "while active");
            setLocalizedDescription(SPANISH, "activar una rutina de usuario que se encuentra actualmente inactiva; "
                + "la activación verifica que la rutina tenga al menos dos pasos y que cada variable requerida como entrada de un paso "
                + "haya sido producida como salida por un paso anterior en la secuencia; "
                + "una vez validada, publica la rutina haciéndola disponible para su ejecución por los usuarios finales "
                + "y congela su definición, impidiendo modificaciones o eliminación de la rutina, sus pasos y sus variables "
                + "mientras permanezca activa");
            setLocalizedShortDescription(ENGLISH, "activate an inactive routine");
            setLocalizedShortDescription(SPANISH, "activar una rutina inactiva");
            setLocalizedSuccessMessage(ENGLISH, "the routine was activated");
            setLocalizedSuccessMessage(SPANISH, "la rutina fue activada");
            // </editor-fold>
        }

        @InstanceReference
        protected RutinaUsuario rutina;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            rutina.inactiva.setCurrentValue(false);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of Activar's parameters">
            rutina.setLocalizedLabel(ENGLISH, "routine");
            rutina.setLocalizedLabel(SPANISH, "rutina");
            rutina.setLocalizedDescription(ENGLISH, "Code of the routine you want to activate; "
                + "it is a required field and has no default value");
            rutina.setLocalizedDescription(SPANISH, "Código de la rutina que desea activar; "
                + "es un dato obligatorio y no tiene valor por omisión");
            // </editor-fold>
        }

        Check check101, check102;

        @Override
        protected void settleExpressions() {
            super.settleExpressions();
            /**/
            check101 = rutina.inactiva.isTrue();
            check101.setLocalizedDescription(ENGLISH, "the routine must be inactive");
            check101.setLocalizedDescription(SPANISH, "la rutina debe estar inactiva");
            check101.setLocalizedErrorMessage(ENGLISH, "the routine is already active");
            check101.setLocalizedErrorMessage(SPANISH, "la rutina ya está activa");
            /**/
            check102 = rutina.inhabilitada.isFalse();
            check102.setLocalizedDescription(ENGLISH, "the routine must not be disabled");
            check102.setLocalizedDescription(SPANISH, "la rutina no debe estar inhabilitada");
            check102.setLocalizedErrorMessage(ENGLISH, "the routine is disabled");
            check102.setLocalizedErrorMessage(SPANISH, "la rutina está inhabilitada");
            /**/
        }

    }

    protected Desactivar desactivar;

    @OperationClass(confirmation = Kleenean.TRUE)
    @ProcessOperationClass(builtIn = true)
    public class Desactivar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of Desactivar's attributes">
            setLocalizedLabel(ENGLISH, "deactivate");
            setLocalizedLabel(SPANISH, "desactivar");
            setLocalizedDescription(ENGLISH, "deactivate a user routine that is currently active; "
                + "deactivation takes the routine out of service, preventing its execution by end users, "
                + "and unfreezes its definition, allowing modification or deletion of the routine, its steps, and its variables");
            setLocalizedDescription(SPANISH, "desactivar una rutina de usuario que se encuentra actualmente activa; "
                + "la desactivación retira la rutina de servicio impidiendo su ejecución por los usuarios finales "
                + "y descongela su definición, permitiendo modificar o eliminar la rutina, sus pasos y sus variables");
            setLocalizedShortDescription(ENGLISH, "deactivate an active routine");
            setLocalizedShortDescription(SPANISH, "desactivar una rutina activa");
            setLocalizedSuccessMessage(ENGLISH, "the routine was deactivated");
            setLocalizedSuccessMessage(SPANISH, "la rutina fue desactivada");
            // </editor-fold>
        }

        @InstanceReference
        protected RutinaUsuario rutina;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            rutina.inactiva.setCurrentValue(true);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of Desactivar's parameters">
            rutina.setLocalizedLabel(ENGLISH, "routine");
            rutina.setLocalizedLabel(SPANISH, "rutina");
            rutina.setLocalizedDescription(ENGLISH, "Code of the routine you want to deactivate; "
                + "it is a required field and has no default value");
            rutina.setLocalizedDescription(SPANISH, "Código de la rutina que desea desactivar; "
                + "es un dato obligatorio y no tiene valor por omisión");
            // </editor-fold>
        }

        Check check101;

        @Override
        protected void settleExpressions() {
            super.settleExpressions();
            /**/
            check101 = rutina.inactiva.isFalse();
            check101.setLocalizedDescription(ENGLISH, "the routine must be active");
            check101.setLocalizedDescription(SPANISH, "la rutina debe estar activa");
            check101.setLocalizedErrorMessage(ENGLISH, "the routine is already inactive");
            check101.setLocalizedErrorMessage(SPANISH, "la rutina ya está inactiva");
            /**/
        }

    }

    protected Copiar copiar;

    @ProcessOperationClass
    @ConstructionOperationClass(type = RutinaUsuario.class, onsuccess = OnConstructionOperationSuccess.DISPLAY_NEW_INSTANCE)
    public class Copiar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of Copiar's attributes">
            /**/
            setLocalizedLabel(ENGLISH, "copy");
            setLocalizedLabel(SPANISH, "copiar");
            /**/
            setLocalizedDescription(ENGLISH, "copy a routine with another code and name; "
                + "the copy includes the steps and variables of the original routine");
            setLocalizedDescription(SPANISH, "copiar una rutina con otro código y nombre; "
                + "la copia incluye los pasos y las variables de la rutina original");
            /**/
            setLocalizedSuccessMessage(ENGLISH, "the routine was successfully copied");
            setLocalizedSuccessMessage(SPANISH, "la rutina fue copiada con éxito");
            /**/
            // </editor-fold>
        }

        @InstanceReference
        protected RutinaUsuario rutina;

        @ParameterField(required = Kleenean.TRUE)
        @StringField(maxLength = 30)
        protected StringParameter codigo;

        @ParameterField(required = Kleenean.FALSE)
        @StringField(maxLength = 100)
        protected StringParameter nombre;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            // <editor-fold defaultstate="collapsed" desc="localization of Copiar's parameters">
            rutina.setLocalizedLabel(ENGLISH, "routine");
            rutina.setLocalizedLabel(SPANISH, "rutina");
            rutina.setLocalizedDescription(ENGLISH, "Code of the routine you want to copy; "
                + "it is a required field and has no default value");
            rutina.setLocalizedDescription(SPANISH, "Código de la rutina que desea copiar; "
                + "es un dato obligatorio y no tiene valor por omisión");
            /**/
            codigo.setLocalizedLabel(ENGLISH, "code");
            codigo.setLocalizedLabel(SPANISH, "código");
            codigo.setLocalizedDescription(ENGLISH, "Code of the new routine produced when copying; "
                + "it is a required field and has no default value");
            codigo.setLocalizedDescription(SPANISH, "Código de la nueva rutina que produce la copia; "
                + "es un dato obligatorio y no tiene valor por omisión");
            /**/
            nombre.setLocalizedLabel(ENGLISH, "name");
            nombre.setLocalizedLabel(SPANISH, "nombre");
            nombre.setLocalizedDescription(ENGLISH, "Name of the new routine produced when copying; "
                + "it is an optional field; by default, the name of the original routine is used");
            nombre.setLocalizedDescription(SPANISH, "Nombre de la nueva rutina que produce la copia; "
                + "es un dato opcional; por omisión se utiliza el nombre de la rutina original");
            // </editor-fold>
        }

        Check check101;

        @Override
        protected void settleExpressions() {
            super.settleExpressions();
            /**/
            check101 = codigo.notStartsWith("/");
            check101.setLocalizedErrorMessage(ENGLISH, "new routine code cannot start with '/'");
            check101.setLocalizedErrorMessage(SPANISH, "código de la nueva rutina no puede comenzar con '/'");
            /**/
        }

    }

}
