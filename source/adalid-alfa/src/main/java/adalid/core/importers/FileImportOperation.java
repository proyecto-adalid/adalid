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

/**
 * @author Jorge Campins
 */
public interface FileImportOperation extends ImportOperation {

    static final String LANGUAGE_TAG_VALIDATOR = "languageTagValidator";

    static final String DATE_PATTERN_VALIDATOR = "datePatternValidator";

    static final String TIME_PATTERN_VALIDATOR = "timePatternValidator";

    static final String TIMESTAMP_PATTERN_VALIDATOR = "timestampPatternValidator";

    public static final String AM_REGEX = "^[aA]\\.?\\x20?([mM]\\.?)?$";

    public static final String PM_REGEX = "^[pP]\\.?\\x20?([mM]\\.?)?$";

}
