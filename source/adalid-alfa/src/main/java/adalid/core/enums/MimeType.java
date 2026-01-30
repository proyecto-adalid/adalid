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
package adalid.core.enums;

import adalid.commons.util.KonTiki;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * @author Jorge Campins
 */
public enum MimeType {

    APPLICATION, AUDIO, CHEMICAL, IMAGE, MESSAGE, MODEL, MULTIPART, TEXT, VIDEO, X_CONFERENCE; // TODO: mantener sincronizado con KonTiki.TikaType

    private static final String REGEX_PREFIX = "^(.*)(\\.)(";

    private static final String REGEX_SUFFIX = ")$";

    private static final String[] VOID_ARRAY = {};

    public String getRegex() {
        return getRegex(false);
    }

    public String getRegex(boolean lowerAndUpperCase) {
        String extensions = getRegexExtensions();
        return REGEX_PREFIX + extensions + (lowerAndUpperCase ? "|" + extensions.toUpperCase() : "") + REGEX_SUFFIX;
    }

    public String getRegexExtensions() {
        return Arrays.stream(getExtensions()).map(this::escape).collect(Collectors.joining("|")); // map(Pattern::quote) escape each extension
    }

    private String escape(String string) {
        return string.replaceAll("([\\\\.^$|?*+()\\[\\]{}])", "\\\\$1"); // Escapes special characters for compatibility with JavaScript
    }

    public String[] getExtensions() {
        return KonTiki.TikaType.valueOf(name()) instanceof KonTiki.TikaType tikaType ? tikaType.getExtensionsArray() : VOID_ARRAY;
    }

}
