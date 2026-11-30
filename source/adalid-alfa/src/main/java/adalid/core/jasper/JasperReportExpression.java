/*
 * Copyright 2017-2026 Jorge Campins y David Uzcategui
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
package adalid.core.jasper;

import adalid.commons.util.*;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class JasperReportExpression {

    JasperReportExpression(JasperReportClass reportClass, String name) {
        _reportClass = reportClass;
        _name = name;
        _id = 0 - LongUtils.getNewId();
    }

    private final JasperReportClass _reportClass;

    public JasperReportClass getReportClass() {
        return _reportClass;
    }

    private final String _name;

    public String getName() {
        return _name;
    }

    private final Long _id;

    public Long getId() {
        return _id;
    }

    private String _text;

    String getRawText() {
        return _text;
    }

    public String getText() {
        return _text == null || _textName != null ? _text : StringEscapeUtils.escapeHtml(_text);
    }

    /**
     * El método setText establece el texto o fragmento HTML en línea de la expresión de informe Jasper.
     * <p>
     * Para expresiones extensas o formateadas con estilos enriquecidos, se recomienda utilizar un archivo HTML externo mediante
     * {@link #setTextName(String)}.
     *
     * @param text texto o fragmento HTML de la expresión
     * @return esta instancia de expresión de informe Jasper (fluent)
     */
    public JasperReportExpression setText(String text) {
        _text = StringUtils.trimToNull(text);
        return this;
    }

    private String _textName;

    public String getTextName() {
        return _textName;
    }

    /**
     * El método setTextName se utiliza para establecer el nombre del recurso externo (archivo HTML) que contiene el texto enriquecido de la expresión
     * de informe Jasper.
     * <p>
     * El archivo HTML debe ubicarse en el subdirectorio {@code html/meta/jasper/{nombre_clase_informe}} dentro de {@code src/main/resources}, donde
     * {@code {nombre_clase_informe}} corresponde al nombre simple de la clase Java del informe Jasper que contiene esta expresión.
     * <p>
     * La extensión {@code .html} se infiere automáticamente si se omite.
     *
     * @param textName nombre del archivo o recurso HTML de texto de la expresión (con o sin extensión .html)
     * @return esta instancia de expresión de informe Jasper (fluent)
     */
    public JasperReportExpression setTextName(String textName) {
        _textName = StringUtils.trimToNull(textName);
        return this;
    }

}
