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
package adalid.core.page.format;

/**
 * @author Jorge Campins
 */
public class CustomPageFormat extends AbstractPageFormat {

    public static CustomPageFormat of(int pageWidth, int pageHeight, int topMargin, int bottomMargin, int leftMargin, int rightMargin) {
        return new CustomPageFormat(pageWidth, pageHeight, topMargin, bottomMargin, leftMargin, rightMargin);
    }

    private CustomPageFormat(int pageWidth, int pageHeight, int topMargin, int bottomMargin, int leftMargin, int rightMargin) {
        super(null, pageWidth, pageHeight, topMargin, bottomMargin, leftMargin, rightMargin);
    }

}
