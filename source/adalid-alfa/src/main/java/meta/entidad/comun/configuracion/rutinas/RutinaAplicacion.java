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
import adalid.core.properties.*;
import adalid.core.properties.ext.*;
import java.lang.reflect.Field;
import meta.entidad.comun.configuracion.basica.Aplicacion;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.FALSE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE)
@EntityInsertOperation(enabled = Kleenean.TRUE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE)
@EntityTableView(enabled = Kleenean.TRUE, responsiveMode = TableResponsiveMode.PRIORITY)
@EntityDetailView(enabled = Kleenean.FALSE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
public class RutinaAplicacion extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public RutinaAplicacion(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings(
            "rutina.grupo"
        );
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @NameProperty
    @ColumnField(calculable = Kleenean.TRUE)
    public CloakedStringProperty nombre;

    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(navigability = Navigability.BIDIRECTIONAL, view = MasterDetailView.TABLE, viewSequence = 30)
    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(required = Kleenean.TRUE, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public RutinaUsuario rutina;

//  20171213: remove foreign-key referring to Aplicacion
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE, quickAdding = QuickAddingFilter.MISSING)
    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(required = Kleenean.TRUE, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public Aplicacion aplicacion;

    @ColumnField(nullable = Kleenean.FALSE)
    @BooleanField(displayType = BooleanDisplayType.TOGGLE)
    @PropertyField(create = Kleenean.TRUE, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public BooleanProperty simple;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of RutinaAplicacion's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "routine/application dissociation");
        setLocalizedLabel(SPANISH, "disociación Rutina/Aplicación");
        setLocalizedCollectionLabel(ENGLISH, "Routine/Application Dissociations");
        setLocalizedCollectionLabel(SPANISH, "Disociaciones Rutina/Aplicación");
        /**/
        setLocalizedCollectionLabel(ENGLISH, rutina, "Dissociations by Routine");
        setLocalizedCollectionLabel(SPANISH, rutina, "Disociaciones por Rutina");
        setLocalizedCollectionShortLabel(ENGLISH, rutina, "Dissociations");
        setLocalizedCollectionShortLabel(SPANISH, rutina, "Disociaciones");
        /**/
        setLocalizedDescription(ENGLISH, "By default, all routines are associated with all applications. "
            + "Instances of " + b("Routine/Application Dissociations") + " are used to remove default associations, as follows: "
            + "a " + b("simple") + " dissociation removes the association between the routine and the application; "
            + "a multiple (non-simple) dissociation removes the associations between the routine and all applications "
            + "that do not have a multiple (non-simple) dissociation with the routine. "
            + "");
        setLocalizedDescription(SPANISH, "De manera predeterminada, todas las rutinas están asociadas con todas las aplicaciones. "
            + "Las instancias de " + b("Disociaciones Rutina/Aplicación") + " sirven para eliminar asociaciones predefinidas, de la siguiente manera: "
            + "una disociación " + b("simple") + " elimina la asociación entre la rutina y la aplicación; "
            + "una disociación múltiple (no simple) elimina las asociaciones entre la rutina y todas las aplicaciones "
            + "que no tengan una disociación múltiple (no simple) con la rutina. "
            + "");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        nombre.setCalculableValueExpression(concatenate(aplicacion.codigoAplicacion, SLASH, rutina.codigo));
        /**/
        simple.setDefaultValue(false);
        simple.setInitialValue(false);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RutinaAplicacion's properties">
        /**/
        rutina.setLocalizedLabel(ENGLISH, "routine");
        rutina.setLocalizedLabel(SPANISH, "rutina");
        /**/
        aplicacion.setLocalizedLabel(ENGLISH, "application");
        aplicacion.setLocalizedLabel(SPANISH, "aplicación");
        /**/
        simple.setLocalizedLabel(ENGLISH, "simple");
        simple.setLocalizedLabel(SPANISH, "simple");
        simple.setLocalizedDescription(ENGLISH, ""
            + "a simple dissociation removes the association between the routine and the application; "
            + "a multiple (non-simple) dissociation removes the associations between the routine and all applications "
            + "that do not have a multiple (non-simple) dissociation with the routine. "
            + "");
        simple.setLocalizedDescription(SPANISH, ""
            + "una disociación simple elimina la asociación entre la rutina y la aplicación; "
            + "una disociación múltiple (no simple) elimina las asociaciones entre la rutina y todas las aplicaciones "
            + "que no tengan una disociación múltiple (no simple) con la rutina. "
            + "");
        simple.setLocalizedTooltip(ENGLISH, simple.getLocalizedTooltip(ENGLISH));
        simple.setLocalizedTooltip(SPANISH, simple.getLocalizedTooltip(SPANISH));
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleLinks() {
        super.settleLinks();
        linkForeignSegmentProperty(rutina.grupo);
    }

    protected Key uk_rutina_aplicacion_0001;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        /**/
        uk_rutina_aplicacion_0001.setUnique(true);
        uk_rutina_aplicacion_0001.newKeyField(rutina, aplicacion);
        /**/
    }

}
