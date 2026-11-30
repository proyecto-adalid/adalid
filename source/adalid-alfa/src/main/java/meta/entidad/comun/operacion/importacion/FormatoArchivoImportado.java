/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package meta.entidad.comun.operacion.importacion;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import java.lang.reflect.Field;
import meta.entidad.base.PersistentEnumerationEntityBase;

@EntityClass(resourceType = ResourceType.CONFIGURATION, startWith = 0)
public class FormatoArchivoImportado extends PersistentEnumerationEntityBase {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public FormatoArchivoImportado(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "file format");
        setLocalizedLabel(SPANISH, "formato de archivo");
        setLocalizedCollectionLabel(ENGLISH, "Imported File Formats");
        setLocalizedCollectionLabel(SPANISH, "Formatos de Archivo Importado");
        setLocalizedCollectionShortLabel(ENGLISH, "File Formats");
        setLocalizedCollectionShortLabel(SPANISH, "Formatos de Archivo");
        /**/
    }

    public Instance INDETERMINADO, CSV, GEOJSON, PLAIN_JSON, ZIP;

    @Override
    protected void settleInstances() {
        super.settleInstances();
        /**/
        INDETERMINADO.newInstanceField(codigo, "Indeterminate", ENGLISH);
        INDETERMINADO.newInstanceField(codigo, "Indeterminado", SPANISH);
        /**/
        CSV.newInstanceField(codigo, "CSV");
        GEOJSON.newInstanceField(codigo, "GeoJSON");
        PLAIN_JSON.newInstanceField(codigo, "JSON");
        /**/
    }

}
