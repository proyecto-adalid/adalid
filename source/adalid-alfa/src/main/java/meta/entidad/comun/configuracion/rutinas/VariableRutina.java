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
import java.lang.reflect.Field;
import meta.entidad.comun.configuracion.basica.ClaseRecurso;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.FALSE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE)
@EntityInsertOperation(enabled = Kleenean.TRUE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE)
@EntityTableView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING)
@EntityDetailView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
public class VariableRutina extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public VariableRutina(Artifact declaringArtifact, Field declaringField) {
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

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of VariableRutina's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "routine variable");
        setLocalizedLabel(SPANISH, "variable de rutina");
        setLocalizedShortLabel(ENGLISH, "variable");
        setLocalizedShortLabel(SPANISH, "variable");
        setLocalizedCollectionLabel(ENGLISH, "Routine Variables");
        setLocalizedCollectionLabel(SPANISH, "Variables de Rutina");
        setLocalizedCollectionShortLabel(ENGLISH, "Variables");
        setLocalizedCollectionShortLabel(SPANISH, "Variables");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Routine Variables") + " represents a "
            + "field that stores the result of executing one or more steps of a routine"
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Variables de Rutina") + " representa un "
            + "campo que almacena el resultado de la ejecución de uno o mas pasos de una rutina"
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "field that stores the result of executing one or more steps of a routine");
        setLocalizedShortDescription(SPANISH, "campo que almacena el resultado de la ejecución de uno o mas pasos de una rutina");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @NameProperty
    @StringField(maxLength = 50)
    public StringProperty nombre;

    @DescriptionProperty
    @PropertyField(create = Kleenean.TRUE)
    @StringField(richTextFormat = Kleenean.TRUE)
    public StringProperty descripcion;

    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(main = Kleenean.TRUE, navigability = Navigability.BIDIRECTIONAL, view = MasterDetailView.TABLE_AND_DETAIL)
    @ColumnField(nullable = Kleenean.FALSE)
    public RutinaUsuario rutina;

    @ColumnField(nullable = Kleenean.FALSE)
//  20171213: remove foreign-key referring to ClaseRecurso
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(create = Kleenean.TRUE, table = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public ClaseRecurso claseRecurso;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        setOrderBy(rutina, nombre);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of VariableRutina's properties">
        /**/
        nombre.setLocalizedLabel(ENGLISH, "variable name");
        nombre.setLocalizedLabel(SPANISH, "nombre de la variable");
        nombre.setLocalizedShortLabel(ENGLISH, "name");
        nombre.setLocalizedShortLabel(SPANISH, "nombre");
        /**/
        descripcion.setLocalizedLabel(ENGLISH, "variable description");
        descripcion.setLocalizedLabel(SPANISH, "descripción de la variable");
        descripcion.setLocalizedShortLabel(ENGLISH, "description");
        descripcion.setLocalizedShortLabel(SPANISH, "descripción");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleLinks() {
        super.settleLinks();
        linkForeignSegmentProperty(rutina.grupo);
    }

    protected Key uk_variable_rutina_0001;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        /**/
        uk_variable_rutina_0001.setUnique(true);
        uk_variable_rutina_0001.newKeyField(rutina, nombre);
        /**/
        setOrderBy(uk_variable_rutina_0001);
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        setInsertFilter(rutina.modificable);
        setUpdateFilter(and(not(rutina.especial), not(rutina.inhabilitada), rutina.inactiva));
        setDeleteFilter(and(not(rutina.especial), not(rutina.inhabilitada), rutina.inactiva));
        /**/
    }

}
