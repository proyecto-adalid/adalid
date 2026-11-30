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
package adalid.core.importers;

import adalid.core.ProcessOperation;
import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class JsonImportSettings extends FileImportSettings<JsonImportSettings> {

    private static final Pattern json_pointer_pattern = Pattern.compile("^(/([^/~]|~0|~1)*)*$");

    public static JsonImportSettings of(ProcessOperation operation) {
        return new JsonImportSettings(operation);
    }

    private JsonImportSettings(ProcessOperation operation) {
        super(operation, JsonImportOperation.class);
    }

    @Override
    public final ImportFileType getImportFileType() {
        return ImportFileType.JSON;
    }

    @Override
    public Locale getLocale() {
        return super.getLocale() instanceof Locale locale ? locale : Locale.ENGLISH;
    }

    private boolean geoJson;

    public boolean isGeoJson() {
        return geoJson;
    }

    public JsonImportSettings setGeoJson(boolean geoJson) {
        this.geoJson = geoJson;
        return this;
    }

    private String primaryNodePointer;

    public String getPrimaryNodePointer() {
        return geoJson && primaryNodePointer == null ? "/features" : primaryNodePointer;
    }

    public JsonImportSettings setPrimaryNodePointer(String pointer) {
        pointer = StringUtils.trimToNull(pointer);
        if (pointer != null && json_pointer_pattern.matcher(pointer).matches()) {
            this.primaryNodePointer = pointer;
        } else {
            error("primary node pointer of " + getOperationFullName() + " is not a valid JSON Pointer (RFC 6901)");
        }
        return this;
    }

    private String stopperNodePointer;

    public String getStopperNodePointer() {
        return stopperNodePointer;
    }

    public JsonImportSettings setStopperNodePointer(String pointer) {
        pointer = StringUtils.trimToNull(pointer);
        if (pointer != null && json_pointer_pattern.matcher(pointer).matches()) {
            this.stopperNodePointer = pointer;
        } else {
            error("stopper node pointer of " + getOperationFullName() + " is not a valid JSON Pointer (RFC 6901)");
        }
        return this;
    }

}
