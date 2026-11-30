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
package adalid.commons.util;

import adalid.commons.enums.DateTimePatternType;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class DateTimePatternValidator {

    // Java DateTimeFormatter letters that strictly represent Date elements
    private static final Pattern DATE_CHARS = Pattern.compile("[GyYuMLQqwWdDFEec]");

    // Java DateTimeFormatter letters that strictly represent Time elements
    private static final Pattern TIME_CHARS = Pattern.compile("[ahHkKmsSAnN]");

    public static boolean isValidDateOnly(String pattern) {
        return getPatternType(pattern) == DateTimePatternType.DATE_ONLY;
    }

    public static boolean isValidTimeOnly(String pattern) {
        return getPatternType(pattern) == DateTimePatternType.TIME_ONLY;
    }

    public static boolean isValidTimestamp(String pattern) {
        return getPatternType(pattern) == DateTimePatternType.TIMESTAMP;
    }

    /**
     * Categorizes a pattern into mutually exclusive types.
     *
     * @param pattern
     * @return the PatternType corresponding to the pattern argument
     */
    public static DateTimePatternType getPatternType(String pattern) {
        if (StringUtils.isBlank(pattern)) {
            return null;
        }
        // Validate if the pattern syntax is completely legal
        try {
            DateTimeFormatter.ofPattern(pattern);
        } catch (IllegalArgumentException e) {
            return null;
        }
        // Strip out all literal text enclosed in single quotes (e.g., 'T', 'Date:') so we don't accidentally evaluate the 'T' as a time character.
        String unquotedPattern = pattern.replaceAll("'.*?'", "");
        // Check for the presence of date vs. time characters
        boolean hasDate = DATE_CHARS.matcher(unquotedPattern).find();
        boolean hasTime = TIME_CHARS.matcher(unquotedPattern).find();
        if (hasDate && hasTime) {
            return DateTimePatternType.TIMESTAMP;
        } else if (hasDate) {
            return DateTimePatternType.DATE_ONLY;
        } else if (hasTime) {
            return DateTimePatternType.TIME_ONLY;
        } else {
            // the pattern might contain only Timezone characters like "Z" or "V"
            return null;
        }
    }

}
