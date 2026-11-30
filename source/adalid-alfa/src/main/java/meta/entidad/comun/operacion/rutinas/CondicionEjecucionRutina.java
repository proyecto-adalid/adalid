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

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, access = OperationAccess.PUBLIC, rowsLimit = 0)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.FALSE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
@EntityReferenceDisplay(filterType = EntityReferenceFilterType.LIST, style = EntityReferenceStyle.CHARACTER_KEY)
public class CondicionEjecucionRutina extends AbstractPersistentEnumerationEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public CondicionEjecucionRutina(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @PrimaryKey
    public IntegerProperty numero;

    @BusinessKey
    public StringProperty codigo;

    @NameProperty
    public StringProperty nombre;

    public Instance INICIADA;

    public Instance FINALIZADA_SIN_OMISIONES;

    public Instance FINALIZADA_CON_OMISIONES;

    public Instance CANCELADA;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        // <editor-fold defaultstate="collapsed" desc="localization of CondicionEjecucionRutina's attributes">
        setLocalizedLabel(ENGLISH, "routine execution condition");
        setLocalizedLabel(SPANISH, "condición de ejecución de rutina");
        setLocalizedShortLabel(ENGLISH, "condition");
        setLocalizedShortLabel(SPANISH, "condición");
        setLocalizedCollectionLabel(ENGLISH, "Routine Execution Conditions");
        setLocalizedCollectionLabel(SPANISH, "Condiciones de Ejecución de Rutina");
        setLocalizedCollectionShortLabel(ENGLISH, "Conditions");
        setLocalizedCollectionShortLabel(SPANISH, "Condiciones");
        // </editor-fold>
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        // <editor-fold defaultstate="collapsed" desc="localization of CondicionEjecucionRutina's properties">
        /**/
        numero.setLocalizedLabel(ENGLISH, "condition number");
        numero.setLocalizedLabel(SPANISH, "número de la condición");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        codigo.setLocalizedLabel(ENGLISH, "condition code");
        codigo.setLocalizedLabel(SPANISH, "código de la condición");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        /**/
        nombre.setLocalizedLabel(ENGLISH, "condition name");
        nombre.setLocalizedLabel(SPANISH, "nombre de la condición");
        nombre.setLocalizedShortLabel(ENGLISH, "name");
        nombre.setLocalizedShortLabel(SPANISH, "nombre");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleInstances() {
        super.settleInstances();
        /**/
        INICIADA.setCustomTag(InstanceTag.BLUE.copy().setPillShaped(true));
        FINALIZADA_SIN_OMISIONES.setCustomTag(InstanceTag.GREEN.copy().setPillShaped(true));
        FINALIZADA_CON_OMISIONES.setCustomTag(InstanceTag.GREENISH.copy().setPillShaped(true));
        CANCELADA.setCustomTag(InstanceTag.RED.copy().setPillShaped(true));
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of CondicionEjecucionRutina's instances">
        /**/
        INICIADA.newInstanceField(codigo, "Started", ENGLISH);
        INICIADA.newInstanceField(codigo, "Iniciada", SPANISH);
        /**/
        FINALIZADA_SIN_OMISIONES.newInstanceField(codigo, "Without omissions", ENGLISH);
        FINALIZADA_SIN_OMISIONES.newInstanceField(codigo, "Sin omisiones", SPANISH);
        /**/
        FINALIZADA_CON_OMISIONES.newInstanceField(codigo, "With omissions", ENGLISH);
        FINALIZADA_CON_OMISIONES.newInstanceField(codigo, "Con omisiones", SPANISH);
        /**/
        CANCELADA.newInstanceField(codigo, "Cancelled", ENGLISH);
        CANCELADA.newInstanceField(codigo, "Cancelada", SPANISH);
        /**/
        INICIADA.newInstanceField(nombre, "Started", ENGLISH);
        INICIADA.newInstanceField(nombre, "Iniciada", SPANISH);
        /**/
        FINALIZADA_SIN_OMISIONES.newInstanceField(nombre, "Finished without omissions", ENGLISH);
        FINALIZADA_SIN_OMISIONES.newInstanceField(nombre, "Finalizada sin omisiones", SPANISH);
        /**/
        FINALIZADA_CON_OMISIONES.newInstanceField(nombre, "Finished with omissions", ENGLISH);
        FINALIZADA_CON_OMISIONES.newInstanceField(nombre, "Finalizada con omisiones", SPANISH);
        /**/
        CANCELADA.newInstanceField(nombre, "Cancelled", ENGLISH);
        CANCELADA.newInstanceField(nombre, "Cancelada", SPANISH);
        /**/
        // </editor-fold>
    }

}
