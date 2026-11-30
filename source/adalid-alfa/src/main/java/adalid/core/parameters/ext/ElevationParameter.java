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
public class ElevationParameter extends BigDecimalParameter {

    {
        /**/
        setMaxValue(9000);
        setMinValue(-11000);
        setPrecision(6);
        setScale(1);
        /**/
        setLocalizedDescription(ENGLISH, ""
            + "this is a geographic elevation in meters; "
            + "its value must be in the range from -11000 to 9000; "
            + "for example: 900.0"
            + "");
        setLocalizedDescription(SPANISH, ""
            + "esta es una elevación geográfica en metros; "
            + "su valor debe estar en el rango de -11000 a 9000; "
            + "por ejemplo: 900.0"
            + "");
        /**/
    }

}
