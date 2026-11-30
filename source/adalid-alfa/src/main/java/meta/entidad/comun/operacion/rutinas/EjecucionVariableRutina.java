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
import meta.entidad.comun.configuracion.basica.ClaseRecurso;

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
public class EjecucionVariableRutina extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public EjecucionVariableRutina(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings(
            "ejecucion.usuario"
        );
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        // <editor-fold defaultstate="collapsed" desc="localization of EjecucionVariableRutina's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "variable value");
        setLocalizedLabel(SPANISH, "valor de variable");
        setLocalizedShortLabel(ENGLISH, "variable");
        setLocalizedShortLabel(SPANISH, "variable");
        setLocalizedCollectionLabel(ENGLISH, "Variable Values");
        setLocalizedCollectionLabel(SPANISH, "Valores de Variables");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Variable Values") + " represents the "
            + "value of a variable during the execution of a routine"
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Valores de Variables") + " representa el "
            + "valor de una variable durante la ejecución de una rutina"
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "value of a variable during the execution of a routine");
        setLocalizedShortDescription(SPANISH, "valor de una variable durante la ejecución de una rutina");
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
//  20171213: remove foreign-key referring to ClaseRecurso
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public ClaseRecurso claseRecurso;

    @ColumnField(nullable = Kleenean.TRUE)
    public LongProperty idRecursoValor;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(table = Kleenean.TRUE, search = Kleenean.TRUE, hiddenWhenNull = Kleenean.TRUE)
    public StringProperty codigoRecursoValor;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(table = Kleenean.TRUE, search = Kleenean.TRUE, hiddenWhenNull = Kleenean.TRUE)
    public StringProperty nombreRecursoValor;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        setOrderBy(ejecucion, nombre);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of EjecucionVariableRutina's properties">
        /**/
        ejecucion.setLocalizedLabel(ENGLISH, "routine");
        ejecucion.setLocalizedLabel(SPANISH, "rutina");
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
        idRecursoValor.setLocalizedLabel(ENGLISH, "resource");
        idRecursoValor.setLocalizedLabel(SPANISH, "recurso");
        /**/
        codigoRecursoValor.setLocalizedLabel(ENGLISH, "resource code");
        codigoRecursoValor.setLocalizedLabel(SPANISH, "código del recurso");
        /**/
        nombreRecursoValor.setLocalizedLabel(ENGLISH, "resource name");
        nombreRecursoValor.setLocalizedLabel(SPANISH, "nombre del recurso");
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

    @Override
    protected void settleFilters() {
        super.settleFilters();
        idRecursoValor.setRenderingFilter(codigoRecursoValor.isNull().and(nombreRecursoValor.isNull()));
    }

}
