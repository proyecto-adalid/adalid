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

import adalid.commons.enums.DateTimePatternType;
import adalid.commons.util.DateTimePatternValidator;
import adalid.core.ProcessOperation;
import java.util.Locale;
import org.apache.commons.lang.StringUtils;

/**
 * @param <T> the specific subtype of FileImportSettings
 *
 * @author Jorge Campins
 */
public abstract class FileImportSettings<T extends FileImportSettings<T>> extends ImportSettings<T> {

    FileImportSettings(ProcessOperation operation, Class<? extends FileImportOperation> interfaz) {
        super(operation, interfaz);
    }

    public boolean isCustomNumberFormat() {
        return locale != null;
    }

    public boolean isCustomDateFormat() {
        return datePattern != null;
    }

    public boolean isCustomTimeFormat() {
        return timePattern != null;
    }

    public boolean isCustomTimestampFormat() {
        return timestampPattern != null;
    }

    private Locale locale;

    public Locale getLocale() {
        return locale;
    }

    public T setLocale(Locale locale) {
        this.locale = locale;
        return self();
    }

    private String datePattern;

    public String getDatePattern() {
        return datePattern;
    }

    public T setDatePattern(String pattern) {
        pattern = StringUtils.trimToNull(pattern);
        if (pattern == null || DateTimePatternValidator.getPatternType(pattern) == DateTimePatternType.DATE_ONLY) {
            datePattern = pattern;
        } else {
            datePattern = null;
            error("the date pattern of " + getOperationFullName() + " is not valid");
        }
        return self();
    }

    private String timePattern;

    public String getTimePattern() {
        return timePattern;
    }

    public T setTimePattern(String pattern) {
        pattern = StringUtils.trimToNull(pattern);
        if (pattern == null || DateTimePatternValidator.getPatternType(pattern) == DateTimePatternType.TIME_ONLY) {
            timePattern = pattern;
        } else {
            timePattern = null;
            error("the time pattern of " + getOperationFullName() + " is not valid");
        }
        return self();
    }

    private String timestampPattern;

    public String getTimestampPattern() {
        return timestampPattern;
    }

    public T setTimestampPattern(String pattern) {
        pattern = StringUtils.trimToNull(pattern);
        if (pattern == null || DateTimePatternValidator.getPatternType(pattern) == DateTimePatternType.TIMESTAMP) {
            timestampPattern = pattern;
        } else {
            timestampPattern = null;
            error("the timestamp pattern of " + getOperationFullName() + " is not valid");
        }
        return self();
    }

    private String am;

    public String getAm() {
        return am;
    }

    private String pm;

    public String getPm() {
        return pm;
    }

    public String[] getAmPm() {
        return am == null || pm == null ? null : new String[]{am, pm};
    }

    public T setAmPm(String am, String pm) {
        am = StringUtils.trimToNull(am);
        pm = StringUtils.trimToNull(pm);
        if (am == null && pm == null) {
        } else if (am == null || pm == null || am.equals(pm) || notAM(am) || notPM(pm)) {
            am = null;
            pm = null;
            error("the AM/PM markers of " + getOperationFullName() + " are not valid");
        }
        this.am = am;
        this.pm = pm;
        return self();
    }

    private boolean notAM(String am) {
        return !am.matches(FileImportOperation.AM_REGEX);
    }

    private boolean notPM(String pm) {
        return !pm.matches(FileImportOperation.PM_REGEX);
    }

    private boolean lenient;

    public boolean isLenient() {
        return lenient;
    }

    public T setLenient(boolean lenient) {
        this.lenient = lenient;
        return self();
    }

    private boolean updateRows = true;

    public boolean isUpdateRows() {
        return updateRows;
    }

    public T setUpdateRows(boolean actualizar) {
        this.updateRows = actualizar;
        return self();
    }

    private boolean insertRows = true;

    public boolean isInsertRows() {
        return insertRows;
    }

    public T setInsertRows(boolean agregar) {
        this.insertRows = agregar;
        return self();
    }

    private int expectedLines;

    public int getExpectedLines() {
        return expectedLines;
    }

    public T setExpectedLines(int lines) {
        this.expectedLines = lines;
        return self();
    }

    private int linesPerBatch = 1000;

    public int getLinesPerBatch() {
        return linesPerBatch;
    }

    public T setLinesPerBatch(int lines) {
        this.linesPerBatch = lines;
        return self();
    }

}
