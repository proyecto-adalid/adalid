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
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class JasperReportDataField {

    JasperReportDataField(JasperReportClass reportClass, String name) {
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

    private String _javaExpression;

    public String getJavaExpression() {
        return _javaExpression == null && _name != null ? "$F{" + _name + "}" : _javaExpression;
    }

    /**
     * El método setJavaExpression establece la expresión Java para darle valor al dato del informe; puede incluir texto, invocaciones a métodos y
     * referencias a campos ($F), parámetros ($P) o variables ($V). Si no se especifica, adopta el valor predeterminado {@code $F{<nombre>}}.
     *
     * @param javaExpression expresión Java del dato
     * @return esta instancia de dato de informe Jasper (fluent)
     */
    public JasperReportDataField setJavaExpression(String javaExpression) {
        _javaExpression = StringUtils.trimToNull(javaExpression);
        return this;
    }

    private String _description;

    public String getDescription() {
        return _description;
    }

    /**
     * El método setDescription se utiliza para establecer la descripción del dato del informe Jasper.
     *
     * @param description descripción del dato
     * @return esta instancia de dato de informe Jasper (fluent)
     */
    public JasperReportDataField setDescription(String description) {
        _description = StringUtils.trimToNull(description);
        return this;
    }

}
