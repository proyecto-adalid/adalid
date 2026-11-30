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
import java.util.regex.Pattern;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class ZipImportSettings extends ImportSettings<ZipImportSettings> {

    private static final Pattern folder_pattern = Pattern.compile(
        "^(?!\\.$|\\.\\.$)(?!(?i)(?:CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])$)[^<>:\"/\\\\|?*\\x00-\\x1F]+(?<!\\.)$"
    );

    public static ZipImportSettings of(ProcessOperation operation) {
        return new ZipImportSettings(operation);
    }

    private ZipImportSettings(ProcessOperation operation) {
        super(operation, ZipImportOperation.class);
    }

    @Override
    public final ImportFileType getImportFileType() {
        return ImportFileType.ZIP;
    }

    private ProcessOperation processOperation;

    public ProcessOperation getProcessOperation() {
        return processOperation;
    }

    public ZipImportSettings setProcessOperation(ProcessOperation processOperation) {
        this.processOperation = null;
        if (processOperation == null) {
            error("process operation of " + getOperationFullName() + " is null");
        } else if (processOperation instanceof CsvImportOperation || processOperation instanceof JsonImportOperation) {
            this.processOperation = processOperation;
        } else {
            error("process operation of " + getOperationFullName() + " does not implement CsvImportOperation or JsonImportOperation");
        }
        return this;
    }

    public ZipProcessOperationType getProcessOperationType() {
        if (processOperation instanceof CsvImportOperation) {
            return ZipProcessOperationType.CSV;
        }
        if (processOperation instanceof JsonImportOperation jio && jio.getSettings() instanceof JsonImportSettings jis) {
            return jis.isGeoJson() ? ZipProcessOperationType.GEOJSON : ZipProcessOperationType.JSON;
        }
        return ZipProcessOperationType.NONE;
    }

    private String mediaRootFolder;

    public String getMediaRootFolder() {
        return mediaRootFolder != null ? mediaRootFolder : "Media";
    }

    public ZipImportSettings setMediaRootFolder(String folder) {
        folder = StringUtils.trimToEmpty(folder);
        if (folder.isEmpty() || folder_pattern.matcher(folder).matches()) {
            this.mediaRootFolder = folder;
        } else {
            error("media root folder of " + getOperationFullName() + " is not a valid Linux and Windows folder name");
        }
        return this;
    }

}
