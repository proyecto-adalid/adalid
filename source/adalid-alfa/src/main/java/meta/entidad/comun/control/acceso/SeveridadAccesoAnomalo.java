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
package meta.entidad.comun.control.acceso;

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
public class SeveridadAccesoAnomalo extends AbstractPersistentEnumerationEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public SeveridadAccesoAnomalo(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of SeveridadEvento's attributes">
        setLocalizedLabel(ENGLISH, "anomalous access severity");
        setLocalizedLabel(SPANISH, "severidad de acceso anómalo");
        setLocalizedShortLabel(ENGLISH, "severity");
        setLocalizedShortLabel(SPANISH, "severidad");
        setLocalizedCollectionLabel(ENGLISH, "Severities of Anomalous Accesses");
        setLocalizedCollectionLabel(SPANISH, "Severidades de Accesos Anómalos");
        // </editor-fold>
    }

    @PrimaryKey
    public IntegerProperty numero;

    @BusinessKey
    public StringProperty codigo;

    public Instance ADVERTENCIA;

    public Instance ALARMA;

    public Instance TODAS;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        // <editor-fold defaultstate="collapsed" desc="localization of SeveridadEvento's properties">
        /**/
        numero.setLocalizedLabel(ENGLISH, "severity number");
        numero.setLocalizedLabel(SPANISH, "número de la severidad");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        codigo.setLocalizedLabel(ENGLISH, "severity code");
        codigo.setLocalizedLabel(SPANISH, "código de la severidad");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleInstances() {
        super.settleInstances();
        /**/
        ADVERTENCIA.newInstanceField(numero, 4);
        ADVERTENCIA.setCustomTag(InstanceTag.YELLOW.copy().setPillShaped(true));
        /**/
        ALARMA.newInstanceField(numero, 16);
        ALARMA.setCustomTag(InstanceTag.RED.copy().setPillShaped(true));
        /**/
        TODAS.newInstanceField(numero, 20);
        TODAS.setCustomTag(InstanceTag.ORANGE.copy().setPillShaped(true));
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of SeveridadEvento's instances">
        /**/
        ADVERTENCIA.newInstanceField(codigo, "Warning", ENGLISH);
        ADVERTENCIA.newInstanceField(codigo, "Advertencia", SPANISH);
        /**/
        ALARMA.newInstanceField(codigo, "Alarm", ENGLISH);
        ALARMA.newInstanceField(codigo, "Alarma", SPANISH);
        /**/
        TODAS.newInstanceField(codigo, "All severities", ENGLISH);
        TODAS.newInstanceField(codigo, "Todas las severidades", SPANISH);
        /**/
        // </editor-fold>
    }

}
