/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package meta.entidad.comun.auditoria;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;

public class TipoRastroAuditoria extends AbstractPersistentEnumerationEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public TipoRastroAuditoria(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "audit trail type");
        setLocalizedLabel(SPANISH, "tipo de rastro de auditoría");
        setLocalizedShortLabel(ENGLISH, "trail type");
        setLocalizedShortLabel(SPANISH, "tipo de rastro");
        setLocalizedCollectionLabel(ENGLISH, "Audit Trail Types");
        setLocalizedCollectionLabel(SPANISH, "Tipos de Rastros de Auditoría");
        /**/
    }

    @PrimaryKey
    public IntegerProperty numero;

    @BusinessKey
    public StringProperty codigo;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        // <editor-fold defaultstate="collapsed" desc="localization of AccionArchivoCargado's properties">
        numero.setLocalizedLabel(ENGLISH, "audit trail type number");
        numero.setLocalizedLabel(SPANISH, "número de tipo de rastro");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        codigo.setLocalizedLabel(ENGLISH, "audit trail type code");
        codigo.setLocalizedLabel(SPANISH, "código de tipo de rastro");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        // </editor-fold>
    }

    public Instance FUNCION, INFORME, PROCESO;

    @Override
    protected void settleInstances() {
        super.settleInstances();
        /**/
        FUNCION.newInstanceField(codigo, "Function", ENGLISH);
        FUNCION.newInstanceField(codigo, "Función", SPANISH);
        /**/
        INFORME.newInstanceField(codigo, "Report", ENGLISH);
        INFORME.newInstanceField(codigo, "informe", SPANISH);
        /**/
        PROCESO.newInstanceField(codigo, "Process", ENGLISH);
        PROCESO.newInstanceField(codigo, "Proceso", SPANISH);
        /**/
    }

}
