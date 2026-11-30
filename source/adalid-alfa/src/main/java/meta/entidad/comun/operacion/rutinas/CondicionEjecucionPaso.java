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
public class CondicionEjecucionPaso extends AbstractPersistentEnumerationEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public CondicionEjecucionPaso(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @PrimaryKey
    public IntegerProperty numero;

    @BusinessKey
    public StringProperty codigo;

    @NameProperty
    public StringProperty nombre;

    public Instance BLOQUEADA;

    public Instance PENDIENTE;

    public Instance FINALIZADA;

    public Instance OMITIDA;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        // <editor-fold defaultstate="collapsed" desc="localization of CondicionEjecucionPaso's attributes">
        setLocalizedLabel(ENGLISH, "step execution condition");
        setLocalizedLabel(SPANISH, "condición de ejecución de paso");
        setLocalizedShortLabel(ENGLISH, "condition");
        setLocalizedShortLabel(SPANISH, "condición");
        setLocalizedCollectionLabel(ENGLISH, "Step Execution Conditions");
        setLocalizedCollectionLabel(SPANISH, "Condiciones de Ejecución de Paso");
        setLocalizedCollectionShortLabel(ENGLISH, "Conditions");
        setLocalizedCollectionShortLabel(SPANISH, "Condiciones");
        // </editor-fold>
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        // <editor-fold defaultstate="collapsed" desc="localization of CondicionEjecucionPaso's properties">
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
        BLOQUEADA.setCustomTag(InstanceTag.RED.copy().setPillShaped(true));
        PENDIENTE.setCustomTag(InstanceTag.BLUE.copy().setPillShaped(true));
        FINALIZADA.setCustomTag(InstanceTag.GREEN.copy().setPillShaped(true));
        OMITIDA.setCustomTag(InstanceTag.YELLOW.copy().setPillShaped(true));
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of CondicionEjecucionPaso's instances">
        /**/
        BLOQUEADA.newInstanceField(codigo, "Blocked", ENGLISH);
        BLOQUEADA.newInstanceField(codigo, "Bloqueada", SPANISH);
        /**/
        PENDIENTE.newInstanceField(codigo, "Pending", ENGLISH);
        PENDIENTE.newInstanceField(codigo, "Pendiente", SPANISH);
        /**/
        FINALIZADA.newInstanceField(codigo, "Finished", ENGLISH);
        FINALIZADA.newInstanceField(codigo, "Finalizada", SPANISH);
        /**/
        OMITIDA.newInstanceField(codigo, "Skipped", ENGLISH);
        OMITIDA.newInstanceField(codigo, "Omitida", SPANISH);
        /**/
        BLOQUEADA.newInstanceField(nombre, "Blocked", ENGLISH);
        BLOQUEADA.newInstanceField(nombre, "Bloqueado", SPANISH);
        /**/
        PENDIENTE.newInstanceField(nombre, "Pending", ENGLISH);
        PENDIENTE.newInstanceField(nombre, "Pendiente", SPANISH);
        /**/
        FINALIZADA.newInstanceField(nombre, "Executed", ENGLISH);
        FINALIZADA.newInstanceField(nombre, "Ejecutado", SPANISH);
        /**/
        OMITIDA.newInstanceField(nombre, "Skipped", ENGLISH);
        OMITIDA.newInstanceField(nombre, "Omitido", SPANISH);
        /**/
        // </editor-fold>
    }

}
