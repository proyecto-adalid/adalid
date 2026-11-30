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
package adalid.jee2.help;

import adalid.core.ResourceReader;

/**
 * Proveedor base abstracto de textos de ayuda para páginas, componentes y módulos del framework. Implementa el patrón Template Method: intenta cargar
 * el recurso HTML correspondiente mediante {@link ResourceReader}; si no existe o falla, recurre al método de contingencia {@link #getLegacyText()}.
 *
 * @author Jorge Campins
 * @deprecated scheduled for removal in version 7.1.0; use {@link adalid.core.ResourceReader#readHtml} instead.
 */
@Deprecated(since = "7.0", forRemoval = false)
public abstract class AbstractHelpProvider {

    /**
     * Retorna el texto de ayuda correspondiente a este proveedor, priorizando el recurso HTML externo.
     *
     * @return texto de ayuda en formato HTML
     */
    public String getHelpPageText() {
        /* commented out in version 7.0.0; scheduled for removal in version 7.1.0
        String text = readHtml();
        return text != null ? text : getLegacyText();
        /**/
        return readHtml();
    }

    /**
     * Carga el recurso HTML asociado a la clase de esta instancia.
     *
     * @return contenido del archivo HTML o {@code null} si no existe
     */
    public String readHtml() {
        return ResourceReader.readHtml(getClass());
    }

    /**
     * Método de respaldo que genera el texto de ayuda mediante la concatenación programática original.
     *
     * @return texto de ayuda de respaldo
     */
//  @Deprecated(since = "7.0", forRemoval = true)
    public String getLegacyText() {
        return null;
    }

}
