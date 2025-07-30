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
package adalid.core.parameters.ext;

import adalid.core.constants.GoogleMapsConstants;
import adalid.core.parameters.StringParameter;
import java.util.regex.Pattern;

/**
 * @author Jorge Campins
 */
public class CoordinateParameter extends StringParameter {

    {
        /**/
        setMaxLength(GoogleMapsConstants.MAX_COORDINATE_LENGTH);
        setPattern(Pattern.compile(GoogleMapsConstants.COORDINATE_REGEX));
        setSpecialConverterName(GoogleMapsConstants.COORDINATE_CONVERTER);
        setSpecialValidatorName(GoogleMapsConstants.COORDINATE_VALIDATOR);
        /**/
        setLocalizedDescription(ENGLISH, GoogleMapsConstants.COORDINATE_REGEX_ENGLISH_DESCRIPTION);
        setLocalizedDescription(SPANISH, GoogleMapsConstants.COORDINATE_REGEX_SPANISH_DESCRIPTION);
        setLocalizedRegexErrorMessage(ENGLISH, GoogleMapsConstants.COORDINATE_REGEX_ENGLISH_ERROR_MESSAGE);
        setLocalizedRegexErrorMessage(SPANISH, GoogleMapsConstants.COORDINATE_REGEX_SPANISH_ERROR_MESSAGE);
        /**/
    }

}
