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
package adalid.core;

import java.util.Locale;

/**
 * @author Jorge Campins
 */
public class CsvImportSettings {

    public static CsvImportSettings of() {
        return new CsvImportSettings();
    }

    private CsvImportSettings() {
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

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    private String datePattern;

    public String getDatePattern() {
        return datePattern;
    }

    public void setDatePattern(String pattern) {
        this.datePattern = pattern;
    }

    private String timePattern;

    public String getTimePattern() {
        return timePattern;
    }

    public void setTimePattern(String pattern) {
        this.timePattern = pattern;
    }

    private String timestampPattern;

    public String getTimestampPattern() {
        return timestampPattern;
    }

    public void setTimestampPattern(String pattern) {
        this.timestampPattern = pattern;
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

    public void setAmPm(String am, String pm) {
        if (am == null || pm == null) {
            this.am = null;
            this.pm = null;
        } else {
            am = am.trim();
            pm = pm.trim();
            if (am.equals(pm) || invalid(am) || invalid(pm)) {
                this.am = null;
                this.pm = null;
            } else {
                this.am = am;
                this.pm = pm;
            }
        }
    }

    private boolean invalid(String ap) {
        return ap.isBlank() || ap.length() > 4;
    }

    private boolean lenient;

    public boolean isLenient() {
        return lenient;
    }

    public void setLenient(boolean lenient) {
        this.lenient = lenient;
    }

}
