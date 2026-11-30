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
package meta.entidad.comun.operacion.basica;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.NEUTER)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, access = OperationAccess.PUBLIC, rowsLimit = 0)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.FALSE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
public class PorUltimaVez extends AbstractPersistentEnumerationEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public PorUltimaVez(Artifact declaringArtifact, Field declaringValue) {
        super(declaringArtifact, declaringValue);
    }
    // </editor-fold>

    @PrimaryKey
    public IntegerProperty numero;

    @BusinessKey
    public StringProperty codigo;

    public Instance VISTO, AGREGADO, EDITADO, HOY, AYER, HACE_DIAS, HACE_MUCHO_TIEMPO;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of PorUltimaVez's attributes">
        setLocalizedLabel(ENGLISH, "for the last time");
        setLocalizedLabel(SPANISH, "por última vez");
        setLocalizedCollectionLabel(ENGLISH, "For the Last Time");
        setLocalizedCollectionLabel(SPANISH, "Por Última Vez");
        // </editor-fold>
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        // <editor-fold defaultstate="collapsed" desc="localization of PorUltimaVez's properties">
        /**/
        numero.setLocalizedLabel(ENGLISH, "for the last time number");
        numero.setLocalizedLabel(SPANISH, "número de por última vez");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        codigo.setLocalizedLabel(ENGLISH, "for the last time code");
        codigo.setLocalizedLabel(SPANISH, "código de por última vez");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleInstances() {
        super.settleInstances();
        // <editor-fold defaultstate="collapsed" desc="localization of PorUltimaVez's instances">
        /**/
        VISTO.newInstanceField(codigo, "Viewed", ENGLISH);
        VISTO.newInstanceField(codigo, "Visto", SPANISH);
        /**/
        AGREGADO.newInstanceField(codigo, "Added", ENGLISH);
        AGREGADO.newInstanceField(codigo, "Agregado", SPANISH);
        /**/
        EDITADO.newInstanceField(codigo, "Edited", ENGLISH);
        EDITADO.newInstanceField(codigo, "Editado", SPANISH);
        /**/
        HOY.newInstanceField(codigo, "today", ENGLISH);
        HOY.newInstanceField(codigo, "hoy", SPANISH);
        /**/
        AYER.newInstanceField(codigo, "yesterday", ENGLISH);
        AYER.newInstanceField(codigo, "ayer", SPANISH);
        /**/
        HACE_DIAS.newInstanceField(codigo, "{0} days ago", ENGLISH);
        HACE_DIAS.newInstanceField(codigo, "hace {0} días", SPANISH);
        /**/
        HACE_MUCHO_TIEMPO.newInstanceField(codigo, "long time ago", ENGLISH);
        HACE_MUCHO_TIEMPO.newInstanceField(codigo, "hace mucho tiempo", SPANISH);
        /**/
        // </editor-fold>
    }

}
