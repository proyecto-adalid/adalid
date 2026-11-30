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
package meta.entidad.comun.configuracion.jasper;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.parameters.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.base.PersistentEntityBase;
import meta.entidad.comun.configuracion.basica.ext.Funcion;
import meta.entidad.comun.control.acceso.GrupoUsuario;
import meta.entidad.comun.control.acceso.Usuario;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.FEMININE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE)
@EntityInsertOperation(enabled = Kleenean.TRUE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE, confirmation = Kleenean.TRUE)
@EntityTableView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING, inserts = Kleenean.FALSE, updates = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.TRUE)
public class ClaseInformeJasper extends PersistentEntityBase {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public ClaseInformeJasper(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings(
            "funcion.tipoFuncion",
            "funcion.dominio.claseRecurso",
            "usuario.grupo"
        );
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "jasper report class");
        setLocalizedLabel(SPANISH, "clase de informe jasper");
        setLocalizedShortLabel(ENGLISH, "report class");
        setLocalizedShortLabel(SPANISH, "clase de informe");
        setLocalizedCollectionLabel(ENGLISH, "Report Classes");
        setLocalizedCollectionLabel(SPANISH, "Clases de Informe");
        /**/
    }

    @BusinessKey
    public StringProperty codigo;

    @NameProperty
    public StringProperty nombre;

    @DescriptionProperty
    public StringProperty descripcion;

    @ColumnField(nullable = Kleenean.FALSE)
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(create = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public Funcion funcion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(create = Kleenean.TRUE)
    public IntegerProperty ajuste;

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

    @OneToMany(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY, targetEntity = DatoInformeJasper.class)
    @EntityCollectionField(create = Kleenean.FALSE, update = Kleenean.FALSE, detail = Kleenean.FALSE)
    EntityCollection datos;

    @OneToMany(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY, targetEntity = ExpresionInformeJasper.class)
    @EntityCollectionField(create = Kleenean.FALSE, update = Kleenean.FALSE, detail = Kleenean.FALSE)
    EntityCollection expresiones;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        codigo.setLocalizedLabel(ENGLISH, "code");
        codigo.setLocalizedLabel(SPANISH, "código");
        /**/
        nombre.setLocalizedLabel(ENGLISH, "name");
        nombre.setLocalizedLabel(SPANISH, "nombre");
        /**/
        descripcion.setLocalizedLabel(ENGLISH, "description");
        descripcion.setLocalizedLabel(SPANISH, "descripción");
        /**/
        ajuste.setDefaultValue(0);
        ajuste.setInitialValue(0);
        ajuste.setMinValue(0);
        ajuste.setMaxValue(4);
        ajuste.setLocalizedLabel(ENGLISH, "font size adjustment");
        ajuste.setLocalizedLabel(SPANISH, "ajuste de fuente");
        ajuste.setLocalizedShortLabel(ENGLISH, "adjustment");
        ajuste.setLocalizedShortLabel(SPANISH, "ajuste");
        ajuste.setLocalizedDescription(ENGLISH, "amount to subtract from the font size so that the text renders correctly in the printed report");
        ajuste.setLocalizedDescription(SPANISH, "cantidad a restar al tamaño de la fuente para que el texto se imprima correctamente en el informe");
        /**/
        especial.setDefaultValue(false);
        especial.setInitialValue(false);
        especial.setLocalizedLabel(ENGLISH, "special");
        especial.setLocalizedLabel(SPANISH, "especial");
        especial.setLocalizedDescription(ENGLISH, "special report class indicator");
        especial.setLocalizedDescription(SPANISH, "indicador de clase de informe especial");
        /**/
        inactiva.setDefaultValue(true);
        inactiva.setInitialValue(true);
        inactiva.setLocalizedLabel(ENGLISH, "inactive");
        inactiva.setLocalizedLabel(SPANISH, "inactiva");
        inactiva.setLocalizedDescription(ENGLISH, "inactive report class indicator");
        inactiva.setLocalizedDescription(SPANISH, "indicador de clase de informe inactiva");
        /**/
        inhabilitada.setDefaultValue(false);
        inhabilitada.setInitialValue(false);
        inhabilitada.setLocalizedLabel(ENGLISH, "disabled");
        inhabilitada.setLocalizedLabel(SPANISH, "inhabilitada");
        inhabilitada.setLocalizedDescription(ENGLISH, "disabled report class indicator (permanently out of service)");
        inhabilitada.setLocalizedDescription(SPANISH, "indicador de clase de informe inhabilitada (permanentemente fuera de servicio)");
        /**/
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        usuario.setLocalizedDescription(ENGLISH, "user who added or last modified the class");
        usuario.setLocalizedDescription(SPANISH, "usuario que agregó la clase o la modificó por última vez");
        /**/
//      grupo.setInitialValue(esRolEspecial.then(grupo.USUARIOS_ESPECIALES).otherwise(grupo.USUARIOS_ORDINARIOS));
//      grupo.setDefaultValue(esRolEspecial.then(grupo.USUARIOS_ESPECIALES).otherwise(grupo.USUARIOS_ORDINARIOS));
        grupo.setInitialValue(usuario.grupo);
        grupo.setDefaultValue(usuario.grupo);
        grupo.setLocalizedLabel(ENGLISH, "user group");
        grupo.setLocalizedLabel(SPANISH, "grupo de usuarios");
        grupo.setLocalizedShortLabel(ENGLISH, "group");
        grupo.setLocalizedShortLabel(SPANISH, "grupo");
        grupo.setLocalizedDescription(ENGLISH, "group to which this report class belongs");
        grupo.setLocalizedDescription(SPANISH, "grupo al que pertenece esta clase de informe");
        grupo.setLocalizedTooltip(ENGLISH, "code of the group to which this report class belongs");
        grupo.setLocalizedTooltip(SPANISH, "código del grupo al que pertenece esta clase de informe");
        /**/
        datos.setLocalizedLabel(ENGLISH, "jasper report data");
        datos.setLocalizedLabel(SPANISH, "datos del informe jasper");
        datos.setLocalizedShortLabel(ENGLISH, "data");
        datos.setLocalizedShortLabel(SPANISH, "datos");
        datos.setLocalizedDescription(ENGLISH, "jasper report data collection");
        datos.setLocalizedDescription(SPANISH, "colección de datos del informe jasper");
        /**/
        expresiones.setLocalizedLabel(ENGLISH, "jasper report expressions");
        expresiones.setLocalizedLabel(SPANISH, "expresiones del informe jasper");
        expresiones.setLocalizedShortLabel(ENGLISH, "expressions");
        expresiones.setLocalizedShortLabel(SPANISH, "expresiones");
        expresiones.setLocalizedDescription(ENGLISH, "jasper report expression collection");
        expresiones.setLocalizedDescription(SPANISH, "colección de expresiones del informe jasper");
        /**/
    }

    Segment modificable;

    Check check0101;

    Check check0201;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        modificable = and(not(especial), not(inhabilitada), inactiva);
        modificable.setLocalizedDescription(ENGLISH, "the report class is not a special class, it is not disabled and it is currently inactive");
        modificable.setLocalizedDescription(SPANISH, "la clase de informe no es una clase especial, no está inhabilitada y actualmente está inactiva");
        modificable.setLocalizedErrorMessage(ENGLISH, "the report class is a special class, it is either disabled or currently active");
        modificable.setLocalizedErrorMessage(SPANISH, "la clase de informe es una clase especial, está inhabilitada o actualmente está activa");
        /**/
        check0101 = funcion.tipoFuncion.isEqualTo(funcion.tipoFuncion.INFORME);
        check0101.setLocalizedDescription(ENGLISH, "the function type must be \"Report\"");
        check0101.setLocalizedDescription(SPANISH, "el tipo de función debe ser \"Informe\"");
        check0101.setLocalizedErrorMessage(ENGLISH, "the function type is not \"Report\"");
        check0101.setLocalizedErrorMessage(SPANISH, "el tipo de función no es \"Informe\"");
        /**/
        check0201 = especial.xnor(codigo.startsWith("/"));
        check0201.setLocalizedDescription(ENGLISH, "report class code must start with '/' if and only if it is a special class");
        check0201.setLocalizedDescription(SPANISH, "código de la clase de informe debe comenzar con '/' si y solo si es una clase especial");
        check0201.setLocalizedErrorMessage(ENGLISH, "report class code must start with '/' if and only if it is a special class");
        check0201.setLocalizedErrorMessage(SPANISH, "código de la clase de informe debe comenzar con '/' si y solo si es una clase especial");
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        setUpdateFilter(modificable);
        setDeleteFilter(modificable);
        /**/
        funcion.setSearchQueryFilter(check0101);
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
            setLocalizedDescription(ENGLISH, "activate a report class that is currently inactive; "
                + "once validated, publishes the class making it available for execution by end users "
                + "and freezes its definition, preventing modification or deletion of the class, its fields, and its expressions "
                + "while active");
            setLocalizedDescription(SPANISH, "activar una clase de informe que se encuentra actualmente inactiva; "
                + "una vez validada, publica la clase haciéndola disponible para su ejecución por los usuarios finales "
                + "y congela su definición, impidiendo modificaciones o eliminación de la clase, sus campos y sus expresiones "
                + "mientras permanezca activa");
            setLocalizedShortDescription(ENGLISH, "activate an inactive report class");
            setLocalizedShortDescription(SPANISH, "activar una clase de informe inactiva");
            setLocalizedSuccessMessage(ENGLISH, "the report class was activated");
            setLocalizedSuccessMessage(SPANISH, "la clase de informe fue activada");
            // </editor-fold>
        }

        @InstanceReference
        protected ClaseInformeJasper clase;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            clase.inactiva.setCurrentValue(false);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of Activar's parameters">
            clase.setLocalizedLabel(ENGLISH, "report class");
            clase.setLocalizedLabel(SPANISH, "clase de informe");
            clase.setLocalizedDescription(ENGLISH, "Code of the report class you want to activate; "
                + "it is a required field and has no default value");
            clase.setLocalizedDescription(SPANISH, "Código de la clase de informe que desea activar; "
                + "es un dato obligatorio y no tiene valor por omisión");
            // </editor-fold>
        }

        Check check101, check102;

        @Override
        protected void settleExpressions() {
            super.settleExpressions();
            /**/
            check101 = clase.inactiva.isTrue();
            check101.setLocalizedDescription(ENGLISH, "the report class must be inactive");
            check101.setLocalizedDescription(SPANISH, "la clase de informe debe estar inactiva");
            check101.setLocalizedErrorMessage(ENGLISH, "the report class is already active");
            check101.setLocalizedErrorMessage(SPANISH, "la clase de informe ya está activa");
            /**/
            check102 = clase.inhabilitada.isFalse();
            check102.setLocalizedDescription(ENGLISH, "the report class must not be disabled");
            check102.setLocalizedDescription(SPANISH, "la clase de informe no debe estar inhabilitada");
            check102.setLocalizedErrorMessage(ENGLISH, "the report class is disabled");
            check102.setLocalizedErrorMessage(SPANISH, "la clase de informe está inhabilitada");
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
            setLocalizedDescription(ENGLISH, "deactivate a report class that is currently active; "
                + "deactivation takes the class out of service, preventing its execution by end users, "
                + "and unfreezes its definition, allowing modification or deletion of the class, its fields, and its expressions");
            setLocalizedDescription(SPANISH, "desactivar una clase de informe que se encuentra actualmente activa; "
                + "la desactivación retira la clase de servicio impidiendo su ejecución por los usuarios finales "
                + "y descongela su definición, permitiendo modificar o eliminar la clase, sus campos y sus expresiones");
            setLocalizedShortDescription(ENGLISH, "deactivate an active report class");
            setLocalizedShortDescription(SPANISH, "desactivar una clase de informe activa");
            setLocalizedSuccessMessage(ENGLISH, "the report class was deactivated");
            setLocalizedSuccessMessage(SPANISH, "la clase de informe fue desactivada");
            // </editor-fold>
        }

        @InstanceReference
        protected ClaseInformeJasper clase;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            clase.inactiva.setCurrentValue(true);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of Desactivar's parameters">
            clase.setLocalizedLabel(ENGLISH, "report class");
            clase.setLocalizedLabel(SPANISH, "clase de informe");
            clase.setLocalizedDescription(ENGLISH, "Code of the report class you want to deactivate; "
                + "it is a required field and has no default value");
            clase.setLocalizedDescription(SPANISH, "Código de la clase de informe que desea desactivar; "
                + "es un dato obligatorio y no tiene valor por omisión");
            // </editor-fold>
        }

        Check check101;

        @Override
        protected void settleExpressions() {
            super.settleExpressions();
            /**/
            check101 = clase.inactiva.isFalse();
            check101.setLocalizedDescription(ENGLISH, "the report class must be active");
            check101.setLocalizedDescription(SPANISH, "la clase de informe debe estar activa");
            check101.setLocalizedErrorMessage(ENGLISH, "the report class is already inactive");
            check101.setLocalizedErrorMessage(SPANISH, "la clase de informe ya está inactiva");
            /**/
        }

    }

    protected Copiar copiar;

    @ProcessOperationClass
    @ConstructionOperationClass(type = ClaseInformeJasper.class, onsuccess = OnConstructionOperationSuccess.DISPLAY_NEW_INSTANCE)
    public class Copiar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of Copiar's attributes">
            /**/
            setLocalizedLabel(ENGLISH, "copy");
            setLocalizedLabel(SPANISH, "copiar");
            /**/
            setLocalizedDescription(ENGLISH, "copy a report class with another code and name; "
                + "the copy includes the fields and expressions of the original report class");
            setLocalizedDescription(SPANISH, "copiar una clase de informe con otro código y nombre; "
                + "la copia incluye los campos y las expresiones de la clase original");
            /**/
            setLocalizedSuccessMessage(ENGLISH, "the report class was successfully copied");
            setLocalizedSuccessMessage(SPANISH, "la clase de informe fue copiada con éxito");
            /**/
            // </editor-fold>
        }

        @InstanceReference
        protected ClaseInformeJasper clase;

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
            clase.setLocalizedLabel(ENGLISH, "report class");
            clase.setLocalizedLabel(SPANISH, "clase de informe");
            clase.setLocalizedDescription(ENGLISH, "Code of the report class you want to copy; "
                + "it is a required field and has no default value");
            clase.setLocalizedDescription(SPANISH, "Código de la clase de informe que desea copiar; "
                + "es un dato obligatorio y no tiene valor por omisión");
            /**/
            codigo.setLocalizedLabel(ENGLISH, "code");
            codigo.setLocalizedLabel(SPANISH, "código");
            codigo.setLocalizedDescription(ENGLISH, "Code of the new report class produced when copying; "
                + "it is a required field and has no default value");
            codigo.setLocalizedDescription(SPANISH, "Código de la nueva clase de informe que produce la copia; "
                + "es un dato obligatorio y no tiene valor por omisión");
            /**/
            nombre.setLocalizedLabel(ENGLISH, "name");
            nombre.setLocalizedLabel(SPANISH, "nombre");
            nombre.setLocalizedDescription(ENGLISH, "Name of the new report class produced when copying; "
                + "it is an optional field; by default, the name of the original report class is used");
            nombre.setLocalizedDescription(SPANISH, "Nombre de la nueva clase de informe que produce la copia; "
                + "es un dato opcional; por omisión se utiliza el nombre de la clase de informe original");
            // </editor-fold>
        }

        Check check101;

        @Override
        protected void settleExpressions() {
            super.settleExpressions();
            /**/
            check101 = codigo.notStartsWith("/");
            check101.setLocalizedErrorMessage(ENGLISH, "new report class code cannot start with '/'");
            check101.setLocalizedErrorMessage(SPANISH, "código de la nueva clase de informe no puede comenzar con '/'");
            /**/
        }

    }

}
