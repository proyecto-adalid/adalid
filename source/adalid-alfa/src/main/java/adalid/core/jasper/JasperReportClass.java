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
import adalid.core.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Jorge Campins
 */
public abstract class JasperReportClass {

    private static final Logger logger = LogManager.getLogger(JasperReportClass.class);

    public static final String HTML_ROOT = ResourceReader.HTML_ROOT + "meta/jasper/";

    public static final String HTML_TYPE = ResourceReader.HTML_TYPE;

    public static final int DEFAULT_FONT_SIZE_ADJUSTMENT = 4;

    public static final int MIN_FONT_SIZE_ADJUSTMENT = 0;

    public static final int MAX_FONT_SIZE_ADJUSTMENT = 4;

    public static final int MAX_CODE_LENGTH = 30;

    public static final int MAX_NAME_LENGTH = 100;

    public static final int MAX_DESCRIPTION_LENGTH = 2000;

    public static final int MAX_JAVA_EXPRESSION_LENGTH = 2000;

    public static final int MAX_FIELD_NAME_LENGTH = 30;

    private static final Pattern FIELD_NAME_PATTERN = Pattern.compile("^[a-zA-Z]\\w*$");

    public JasperReportClass() {
        _project = TLC.getProject();
        _simple = getClass().getSimpleName();
        _id = 0 - LongUtils.getNewId();
        initialise();
    }

    private final Project _project;

    private final String _simple;

    private final Long _id;

    public Long getId() {
        return _id;
    }

    private String _code, _defaultCode;

    public String getCode() {
        return _code == null ? _defaultCode : _code.startsWith("/") ? _code : "/" + _code;
    }

    /**
     * El método setCode se utiliza para establecer el código de la clase de informe Jasper.
     *
     * @param code código de la clase de informe
     */
    public void setCode(String code) {
        _code = StringUtils.trimToNull(code);
    }

    private String _name, _defaultName;

    public String getName() {
        return _name == null ? _defaultName : _name;
    }

    /**
     * El método setName se utiliza para establecer el nombre de la clase de informe Jasper.
     * <p>
     * Al asignar el nombre, si no se ha establecido un código explícito mediante {@link #setCode(String)}, el framework deriva automáticamente un
     * código predeterminado anteponiendo una barra y sustituyendo los espacios por barras (por ejemplo, {@code "Pedidos Resumidos"} genera el código
     * {@code "/Pedidos/Resumidos"}).
     *
     * @param name nombre de la clase de informe
     */
    public void setName(String name) {
        _name = StringUtils.trimToNull(name);
        if (_name != null) {
            _defaultCode = "/" + _name.replace(' ', '/');
        }
    }

    private String _description;

    public String getDescription() {
        return _description;
    }

    /**
     * El método setDescription se utiliza para establecer la descripción general de la clase de informe Jasper.
     *
     * @param description descripción de la clase de informe
     */
    public void setDescription(String description) {
        _description = StringUtils.trimToNull(description);
    }

    private int _fontSizeAdjustment = DEFAULT_FONT_SIZE_ADJUSTMENT;

    public int getFontSizeAdjustment() {
        return _fontSizeAdjustment;
    }

    /**
     * El método setFontSizeAdjustment establece la cantidad a restar al tamaño de la fuente para que el texto se imprima correctamente en el informe
     * (valor entero entre 0 y 4; valor predeterminado 4).
     *
     * @param adjustment ajuste de fuente entre 0 y 4
     */
    public void setFontSizeAdjustment(int adjustment) {
        if (adjustment < MIN_FONT_SIZE_ADJUSTMENT || adjustment > MAX_FONT_SIZE_ADJUSTMENT) {
            error("font size adjustment " + adjustment + " must be between " + MIN_FONT_SIZE_ADJUSTMENT + " and " + MAX_FONT_SIZE_ADJUSTMENT);
        } else {
            _fontSizeAdjustment = adjustment;
        }
    }

    private Class<? extends ReportOperation> _operationClass;

    public Class<? extends ReportOperation> getReportOperationClass() {
        return _operationClass;
    }

    /**
     * El método setReportOperationClass asocia la operación de informe ({@link ReportOperation}) a la cual pertenece esta clase de informe Jasper.
     *
     * @param operationClass clase de la operación de informe
     */
    public void setReportOperationClass(Class<? extends ReportOperation> operationClass) {
        _operationClass = operationClass;
    }

    private Operation _operation;

    public Operation getOperation() {
        return _operation;
    }

    private Entity _entity;

    public Entity getEntity() {
        return _entity;
    }

    private final Map<String, JasperReportDataField> _dataFields = new LinkedHashMap<>();

    public Map<String, JasperReportDataField> getDataFields() {
        return Collections.unmodifiableMap(_dataFields);
    }

    private final Map<String, JasperReportExpression> _expressions = new LinkedHashMap<>();

    public Map<String, JasperReportExpression> getExpressions() {
        return Collections.unmodifiableMap(_expressions);
    }

    private boolean _invalid;

    public boolean isInvalid() {
        return _invalid;
    }

    public boolean isValid() {
        return !isInvalid();
    }

    private boolean _unavailable;

    public boolean isUnavailable() {
        return _unavailable;
    }

    /**
     * Método para definir la clase de informe Jasper.
     */
    private void initialise() {
        logger.trace("initialise " + _simple);
        if (_project == null) {
            throw new InstantiationError("project is null");
        }
        settleAttributes();
        settleDataFields();
        settleExpressions();
        finalise();
    }

    /**
     * Método para complementar y validar la definición de la clase de informe Jasper.
     */
    private void finalise() {
        logger.trace("finalise " + _simple);
        checkLengths();
        finaliseOperation();
        for (JasperReportDataField dataField : _dataFields.values()) {
            finalise(dataField);
        }
        for (JasperReportExpression expression : _expressions.values()) {
            finalise(expression);
        }
    }

    private void checkLengths() {
        String code = getCode();
        if (code != null && code.length() > MAX_CODE_LENGTH) {
            warn("code \"" + code + "\" has more than " + MAX_CODE_LENGTH + " characters and will be truncated");
        }
        String name = getName();
        if (name != null && name.length() > MAX_NAME_LENGTH) {
            warn("name \"" + name + "\" has more than " + MAX_NAME_LENGTH + " characters and will be truncated");
        }
        if (_description != null && _description.length() > MAX_DESCRIPTION_LENGTH) {
            warn("description has more than " + MAX_DESCRIPTION_LENGTH + " characters and will be truncated");
        }
    }

    private void finaliseOperation() {
        if (_operationClass == null) {
            error("report operation class is null");
            return;
        }
        List<Operation> matches = new ArrayList<>();
        for (Entity entity : _project.getEntitiesList()) {
            Operation op = entity.getOperation(_operationClass);
            if (op != null) {
                matches.add(op);
            }
        }
        if (matches.isEmpty()) {
            error("report operation class " + operationClassName(_operationClass) + " is not an operation of any entity in this project");
            return;
        }
        if (matches.size() > 1) {
            List<String> names = new ArrayList<>(matches.size());
            for (Operation match : matches) {
                Entity declaring = match.getDeclaringEntity();
                names.add(declaring != null ? declaring.getName() : match.getFullName());
            }
            error("report operation class " + operationClassName(_operationClass) + " is ambiguous; found in entities " + names);
            return;
        }
        Operation op = matches.get(0);
        Entity entity = op.getDeclaringEntity();
        if (op.getOperationAccess() == OperationAccess.PRIVATE) {
            error("report operation class " + _operationClass.getSimpleName() + " is a private operation of entity " + entity.getName());
            return;
        }
        if (isForeign(entity)) {
            return;
        }
        _entity = entity;
        _operation = op;
    }

    private String operationClassName(Class<? extends ReportOperation> clazz) {
        String name = clazz.getName();
        return name.contains("$") ? StringUtils.substringAfterLast(name, ".") : name;
    }

    private boolean isForeign(Entity entity) {
        boolean foreign = _project.isMultiApplication() && entity != null && !entity.isApplicationDefaultLocation();
        if (foreign) {
            logger.debug("jasper report class " + _simple + ": " + entity + " is a foreign entity");
            _invalid = true;
            _unavailable = true;
        }
        return foreign;
    }

    private void finalise(JasperReportDataField dataField) {
        String expr = dataField.getJavaExpression();
        if (StringUtils.isBlank(expr)) {
            error(dataField, "Java expression is null or blank");
        } else if (expr.length() > MAX_JAVA_EXPRESSION_LENGTH) {
            warn(dataField, "Java expression has more than " + MAX_JAVA_EXPRESSION_LENGTH + " characters and will be truncated");
        }
        String desc = dataField.getDescription();
        if (desc != null && desc.length() > MAX_DESCRIPTION_LENGTH) {
            warn(dataField, "data field description has more than " + MAX_DESCRIPTION_LENGTH + " characters and will be truncated");
        }
    }

    private void finalise(JasperReportExpression expression) {
        String name = StringUtils.trimToNull(expression.getTextName());
        if (name != null) {
            String text = readText(name);
            if (text == null) {
                error(expression, "text file " + getResourceName(name) + " could not be read");
            } else {
                expression.setText(text);
            }
        } else if (StringUtils.isBlank(expression.getRawText())) {
            error(expression, "neither text nor textName was specified");
        }
    }

    private String readText(String textName) {
        String name = getResourceName(textName);
        InputStream stream = getResourceAsStream(name);
        if (stream == null) {
            return null;
        }
        try (InputStream is = stream) {
            return StringUtils.trimToNull(new String(is.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException e) {
            logger.error("error reading " + name + ": " + e.getMessage(), e);
            return null;
        }
    }

    private String getResourceName(String name) {
        return HTML_ROOT + _simple + "/" + (name.endsWith(HTML_TYPE) ? name : name + HTML_TYPE);
    }

    private InputStream getResourceAsStream(String name) {
        InputStream stream = XS2.getResourceAsStream(name, getClass().getClassLoader());
        return stream != null ? stream : XS2.getResourceAsStream(name, Thread.currentThread().getContextClassLoader());
    }

    /**
     * Método para establecer código, nombre, descripción, operación de informe y ajuste de fuente de la clase de informe Jasper.
     */
    protected void settleAttributes() {
        _defaultName = StrUtils.getWordyString(_simple);
        _defaultCode = "/" + _defaultName.replace(' ', '/');
    }

    /**
     * Método para agregar datos en clases concretas, ejecutando el método {@link #addDataField(String)} para cada dato del informe.
     */
    protected void settleDataFields() {
        logger.trace("add data fields to " + _simple);
    }

    /**
     * Método para agregar expresiones en clases concretas, ejecutando el método {@link #addExpression(String)} para cada expresión del informe.
     */
    protected void settleExpressions() {
        logger.trace("add expressions to " + _simple);
    }

    protected JasperReportDataField addDataField(String name) {
        String normalized = normalizeFieldName(name);
        JasperReportDataField dataField = new JasperReportDataField(this, normalized);
        if (!badFieldName(normalized, "data field", _dataFields)) {
            _dataFields.put(normalized, dataField);
        }
        return dataField;
    }

    protected JasperReportExpression addExpression(String name) {
        String normalized = normalizeFieldName(name);
        JasperReportExpression expression = new JasperReportExpression(this, normalized);
        if (!badFieldName(normalized, "expression", _expressions)) {
            _expressions.put(normalized, expression);
        }
        return expression;
    }

    private String normalizeFieldName(String name) {
        String trimmed = StringUtils.trimToNull(name);
        return trimmed == null ? null : trimmed.toLowerCase();
    }

    private boolean badFieldName(String name, String tag, Map<String, ?> map) {
        if (name == null) {
            return error(tag + " name is null or blank");
        }
        if (name.length() > MAX_FIELD_NAME_LENGTH) {
            return error(tag + " name \"" + name + "\" exceeds " + MAX_FIELD_NAME_LENGTH + " characters");
        }
        if (!FIELD_NAME_PATTERN.matcher(name).matches()) {
            return error(tag + " name \"" + name + "\" does not match " + FIELD_NAME_PATTERN.pattern());
        }
        if (map.containsKey(name)) {
            return error(tag + " " + name + " was already added to this report class");
        }
        return false;
    }

    private void warn(String message) {
        logger.warn("jasper report class " + _simple + ": " + message);
        Project.increaseParserWarningCount();
    }

    private void warn(JasperReportDataField dataField, String message) {
        logger.warn("jasper report class " + _simple + ", data field \"" + dataField.getName() + "\": " + message);
        Project.increaseParserWarningCount();
    }

    private boolean error(String message) {
        logger.error("jasper report class " + _simple + ": " + message);
        Project.increaseParserErrorCount();
        _invalid = true;
        return true;
    }

    private void error(JasperReportDataField dataField, String message) {
        logger.error("jasper report class " + _simple + ", data field \"" + dataField.getName() + "\": " + message);
        Project.increaseParserErrorCount();
        _invalid = true;
    }

    private void error(JasperReportExpression expression, String message) {
        logger.error("jasper report class " + _simple + ", expression \"" + expression.getName() + "\": " + message);
        Project.increaseParserErrorCount();
        _invalid = true;
    }

}
