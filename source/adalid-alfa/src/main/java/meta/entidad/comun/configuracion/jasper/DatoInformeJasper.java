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
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.base.PersistentEntityBase;

/**
 * @author Jorge Campins
 */
@EntityClass(resourceType = ResourceType.CONFIGURATION, independent = Kleenean.FALSE)
@EntityTableView(mode = EntityViewMode.WRITING)
@EntityDetailView(mode = EntityViewMode.WRITING)
public class DatoInformeJasper extends PersistentEntityBase {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public DatoInformeJasper(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings(
            "clase.grupo"
        );
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "jasper report data field");
        setLocalizedLabel(SPANISH, "dato de informe jasper");
        setLocalizedShortLabel(ENGLISH, "report data field");
        setLocalizedShortLabel(SPANISH, "dato de informe");
        setLocalizedCollectionLabel(ENGLISH, "Report Data Fields");
        setLocalizedCollectionLabel(SPANISH, "Datos de Informe");
        /**/
    }

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(view = MasterDetailView.TABLE_AND_DETAIL)
    @PropertyField(create = Kleenean.TRUE, update = Kleenean.FALSE)
    public ClaseInformeJasper clase;

    @NameProperty
    @PropertyField(update = Kleenean.FALSE)
    @StringField(maxLength = 30, regex = "^[a-zA-Z]\\w*$", letterCase = LetterCase.LOWER)
    public StringProperty nombre;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(create = Kleenean.TRUE, table = Kleenean.TRUE)
    @StringField(maxLength = Constants.DEFAULT_STRING_FIELD_MAX_LENGTH)
    public StringProperty expresionJava;

    @DescriptionProperty
    @PropertyField(create = Kleenean.TRUE, table = Kleenean.TRUE)
    public StringProperty descripcion;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        nombre.setLocalizedLabel(ENGLISH, "name");
        nombre.setLocalizedLabel(SPANISH, "nombre");
        nombre.setLocalizedRegexErrorMessage(ENGLISH, "only letters, numbers and the underscore character are allowed; and the first character must be a letter");
        nombre.setLocalizedRegexErrorMessage(SPANISH, "sólo se permiten letras, números y el carácter de subrayado; y el primer carácter debe ser una letra");
        /**/

        expresionJava.setLocalizedLabel(ENGLISH, "Java expression");
        expresionJava.setLocalizedLabel(SPANISH, "expresión Java");
        expresionJava.setLocalizedDescription(ENGLISH, ""
            + "Java expression to set the value of a report field.; "
            + "it can include text, method invocations and references to fields ($F), parameters ($P) or variables ($V); "
            + "for example: \"Hello \" + $F{name} + \"! Your balance is \" + Util.getMontoEscrito($F{balance}) + \" and is due on \" + Util.getDMY($F{date})"
            + "");
        expresionJava.setLocalizedDescription(SPANISH, ""
            + "expresión Java para darle valor a un campo del informe; "
            + "puede incluir texto, invocaciones a métodos y referencias a campos ($F), parámetros ($P) o variables ($V); "
            + "por ejemplo: \"¡Hola \" + $F{nombre} + \"! Su saldo es \" + Util.getMontoEscrito($F{saldo}) + \" y vence el \" + Util.getDMY($F{fecha})"
            + "");
        expresionJava.setDefaultValue(concat("$F{", nombre).concat("}"));
        /**/
        descripcion.setLocalizedLabel(ENGLISH, "description");
        descripcion.setLocalizedLabel(SPANISH, "descripción");
        /**/
    }

    @Override
    protected void settleLinks() {
        super.settleLinks();
        linkForeignSegmentProperty(clase.grupo);
    }

    protected Key uk_dato_informe_jasper_0001;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        /**/
        uk_dato_informe_jasper_0001.setUnique(true);
        uk_dato_informe_jasper_0001.newKeyField(clase, nombre);
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        setInsertFilter(clase.modificable);
        setUpdateFilter(and(not(clase.especial), not(clase.inhabilitada), clase.inactiva));
        setDeleteFilter(and(not(clase.especial), not(clase.inhabilitada), clase.inactiva));
        /**/
    }

}
