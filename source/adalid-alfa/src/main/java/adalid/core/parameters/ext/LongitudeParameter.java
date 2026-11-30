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

import adalid.core.parameters.BigDecimalParameter;

/**
 * @author Jorge Campins
 */
public class LongitudeParameter extends BigDecimalParameter {

    {
        /**/
        setMaxValue(180);
        setMinValue(-180);
        setPrecision(18);
        setScale(15);
        /**/
        setLocalizedDescription(ENGLISH, ""
            + "this is a geographic longitude in decimal degrees; "
            + "its value must be in the range from -180 to 180; "
            + "for example: -66.85666273368281"
            + "");
        setLocalizedDescription(SPANISH, ""
            + "esta es una longitud geográfica expresada en grados decimales; "
            + "su valor debe estar en el rango de -180 a 180; "
            + "por ejemplo: -66.85666273368281"
            + "");
        /**/
    }

}
