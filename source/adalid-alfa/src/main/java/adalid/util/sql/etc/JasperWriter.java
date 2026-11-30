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
package adalid.util.sql.etc;

import adalid.commons.util.*;
import adalid.commons.velocity.*;
import adalid.core.jasper.*;
import adalid.util.*;
import adalid.util.sql.*;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import javax.lang.model.SourceVersion;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * JasperWriter genera clases meta-java de clases de informe Jasper (JasperReportClass) a partir de las definiciones almacenadas en una base de datos.
 * <p>
 * JasperWriter utiliza la plataforma meta-java-jasper para generar código meta-java de clases de informe Jasper a partir de las tablas de
 * configuración de informes Jasper de la base de datos (clase_informe_jasper, dato_informe_jasper, expresion_informe_jasper y funcion). El
 * constructor de JasperWriter requiere los siguientes argumentos: manejador (dbms), servidor (host), puerto (port), usuario (user), contraseña
 * (password), base de datos (database) y esquema (schema).
 * <p>
 * Alternativamente, los argumentos pueden especificarse mediante una propiedad en el archivo private.properties o bootstrapping.properties. La
 * propiedad debe llamarse args y su valor debe ser una lista de valores separada por comas; por ejemplo:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>meta.util.JasperWriter.args=postgresql, localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>meta.util.JasperWriter.args=oracle, localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * ADVERTENCIA: para conectarse a una base de datos Oracle es necesario agregar el correspondiente driver a las dependencias del proyecto. Revise los
 * comentarios generados en el archivo pom.xml.
 * <p>
 * Alternativamente, si se utiliza más de un manejador de base de datos con frecuencia, podría escribir una propiedad para cada manejador, de la
 * siguiente manera:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>adalid.util.sql.etc.JasperWriter.postgresql.args=localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>adalid.util.sql.etc.JasperWriter.oracle.args=localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * En este caso, se le pedirá que elija el manejador en tiempo de ejecución para determinar la lista de argumentos a utilizar.
 * <p>
 * Las meta-clases se generan en el paquete meta.jasper, el cual se almacena en el subdirectorio definido por la propiedad metajava.path del archivo
 * bootstrapping.properties, y cuyo valor predeterminado es src/test/java. Consulte el Manual de Referencia para obtener más información acerca del
 * archivo bootstrapping.properties.
 * <p>
 * Los fragmentos HTML de las expresiones se generan en el subdirectorio html/meta/jasper/NombreClaseInforme, donde NombreClaseInforme corresponde al
 * nombre simple de la meta-clase generada, en el subdirectorio resources que corresponde al subdirectorio java definido por la propiedad
 * metajava.path del archivo bootstrapping.properties; por lo tanto, su valor predeterminado es
 * src/test/resources/html/meta/jasper/NombreClaseInforme.
 *
 * @author Jorge Campins
 */
public class JasperWriter extends SqlUtil {

    private static final Logger logger = LogManager.getLogger(JasperWriter.class);

    private static final String html_root = JasperReportClass.HTML_ROOT;

    private static final String html_type = JasperReportClass.HTML_TYPE;

    private static final String meta_java_package = "meta.jasper";

    // <editor-fold defaultstate="collapsed" desc="select statements">
    private static final String SELECT_ALL_REPORT_CLASSES
        = "SELECT c.id, c.codigo, c.nombre, c.descripcion, c.ajuste, c.especial, c.inactiva, c.inhabilitada, "
        + "f.clase_java AS clase_java_funcion, "
        + "cr.paquete_clase_recurso AS paquete_entidad, cr.clase_java_clase_recurso AS clase_entidad "
        + "FROM clase_informe_jasper c "
        + "JOIN funcion f ON f.id = c.funcion "
        + "LEFT JOIN dominio d ON d.id = f.dominio "
        + "LEFT JOIN clase_recurso cr ON cr.id = d.clase_recurso "
        + "ORDER BY c.codigo";

    private static final String SELECT_DATA_FIELDS_BY_CLASS
        = "SELECT nombre, expresion_java, descripcion "
        + "FROM dato_informe_jasper "
        + "WHERE clase = ? "
        + "ORDER BY nombre, id";

    private static final String SELECT_EXPRESSIONS_BY_CLASS
        = "SELECT nombre, texto "
        + "FROM expresion_informe_jasper "
        + "WHERE clase = ? "
        + "ORDER BY nombre, id";
    // </editor-fold>

    private final List<ReportClassModel> _reportClasses = new ArrayList<>();

    public JasperWriter() {
        super();
    }

    public JasperWriter(String[] args) {
        super(args);
    }

    @Override
    public String getTargetMetajavaPackage() {
        return meta_java_package;
    }

    public Collection<ReportClassModel> getReportClasses() {
        return Collections.unmodifiableList(_reportClasses);
    }

    public boolean write() {
        logger.info("write jasper report classes");
        if (read()) {
            Writer writer = new Writer(this, "reader");
            writer.write(Platform.META_JAVA_JASPER);
            writeTextFiles();
            return true;
        }
        return false;
    }

    private void writeTextFiles() {
        for (ReportClassModel reportClass : _reportClasses) {
            File folder = new File(getResourcesPath(), html_root + reportClass.getJavaName());
            FileUtils.deleteQuietly(folder);
            for (ExpressionModel expression : reportClass.getExpressions()) {
                if (expression.getText().hasName()) {
                    writeTextFile(folder, expression.getText());
                }
            }
        }
    }

    private void writeTextFile(File folder, TextModel textModel) {
        File file = new File(folder, textModel.getName() + html_type);
        try {
            FileUtils.writeStringToFile(file, textModel.getHtml(), StandardCharsets.UTF_8);
            logger.info("wrote expression text file: " + file.getPath());
        } catch (IOException ex) {
            logger.error("failed to write expression text file " + file.getPath(), ex);
        }
    }

    private boolean read() {
        if (!connect()) {
            return false;
        }
        _reportClasses.clear();
        try {
            PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_ALL_REPORT_CLASSES);
            try (ResultSet rs = psw.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String code = rs.getString("codigo");
                    String name = rs.getString("nombre");
                    String description = rs.getString("descripcion");
                    int adjustment = rs.getInt("ajuste");
                    boolean especial = rs.getBoolean("especial");
                    boolean inactiva = rs.getBoolean("inactiva");
                    boolean inhabilitada = rs.getBoolean("inhabilitada");
                    String operationJavaClass = rs.getString("clase_java_funcion");
                    String entityPackage = rs.getString("paquete_entidad");
                    String entityClass = rs.getString("clase_entidad");
                    ReportClassModel reportClass = new ReportClassModel(
                        id, code, name, description, adjustment, especial, inactiva, inhabilitada,
                        operationJavaClass, entityPackage, entityClass
                    );
                    _reportClasses.add(reportClass);
                }
            }
            if (_reportClasses.isEmpty()) {
                logger.warn("no jasper report classes found");
                return false;
            }
            resolveClassNameCollisions(_reportClasses);
            if (!GraphicsEnvironment.isHeadless()) {
                List<ReportClassModel> chosen = chooseReportClass(_reportClasses);
                if (chosen == null) {
                    _reportClasses.clear();
                    logger.info("generation cancelled");
                    return false;
                }
                _reportClasses.clear();
                _reportClasses.addAll(chosen);
            }
            for (ReportClassModel reportClass : _reportClasses) {
                reportClass.resolveOperation();
                readDataFields(reportClass);
                readExpressions(reportClass);
            }
            logger.info("loaded jasper report classes: " + _reportClasses.size());
            return !_reportClasses.isEmpty();
        } catch (SQLException ex) {
            logger.error("failed to read jasper report classes", ex);
            return false;
        } finally {
            close();
        }
    }

    private void resolveClassNameCollisions(List<ReportClassModel> reportClasses) {
        Map<String, Integer> counts = new HashMap<>();
        for (ReportClassModel rc : reportClasses) {
            counts.merge(rc.getJavaName(), 1, Integer::sum);
        }
        for (ReportClassModel rc : reportClasses) {
            if (counts.get(rc.getJavaName()) > 1) {
                rc.setJavaName(rc.getJavaName() + rc.getId());
            }
        }
    }

    private List<ReportClassModel> chooseReportClass(List<ReportClassModel> reportClasses) {
        final String title = "Choose Report Class";
        final int type = JOptionPane.QUESTION_MESSAGE;
        final int optionType = JOptionPane.OK_CANCEL_OPTION;
        String[] columnNames = {"Code", "Name"};
        Object[][] data = new Object[reportClasses.size()][2];
        for (int i = 0; i < reportClasses.size(); i++) {
            ReportClassModel rc = reportClasses.get(i);
            data[i][0] = rc.getCode();
            data[i][1] = rc.getName();
        }
        DefaultTableModel model = new DefaultTableModel(data, columnNames) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        table.getColumnModel().getColumn(0).setPreferredWidth(180);
        table.getColumnModel().getColumn(1).setPreferredWidth(340);
        table.selectAll();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(540, Math.min(360, Math.max(120, (reportClasses.size() + 2) * table.getRowHeight()))));
        int result = JOptionPane.showConfirmDialog(null, scrollPane, title, optionType, type);
        if (result != JOptionPane.OK_OPTION) {
            return null;
        }
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length == 0) {
            return null;
        }
        List<ReportClassModel> selected = new ArrayList<>(selectedRows.length);
        for (int row : selectedRows) {
            selected.add(reportClasses.get(table.convertRowIndexToModel(row)));
        }
        return selected;
    }

    private void readDataFields(ReportClassModel reportClass) throws SQLException {
        PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_DATA_FIELDS_BY_CLASS);
        try (ResultSet rs = psw.executeQuery(new Object[]{reportClass.getId()})) {
            while (rs.next()) {
                String name = rs.getString("nombre");
                String javaExpression = rs.getString("expresion_java");
                String description = rs.getString("descripcion");
                DataFieldModel dataField = new DataFieldModel(name, javaExpression, description);
                reportClass.addDataField(dataField);
            }
        }
    }

    private void readExpressions(ReportClassModel reportClass) throws SQLException {
        PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_EXPRESSIONS_BY_CLASS);
        try (ResultSet rs = psw.executeQuery(new Object[]{reportClass.getId()})) {
            while (rs.next()) {
                String name = rs.getString("nombre");
                String text = rs.getString("texto");
                ExpressionModel expression = new ExpressionModel(name, text);
                reportClass.addExpression(expression);
            }
        }
    }

    public static class TextModel {

        private static final int MAX_LINE_LENGTH = 120;

        private static final int MAX_TEXT_LENGTH = MAX_LINE_LENGTH * 5;

        private static final Pattern HTML_TAG_PATTERN = Pattern.compile("<[a-zA-Z/][^>]*>");

        private static final String BOP = "<p>", EOP = "</p>";

        private final String _html, _name, _text;

        private final List<String> _lines = new ArrayList<>();

        public TextModel(String value) {
            this(value, null);
        }

        public TextModel(String value, String htmlFileName) {
            String trimmed = StringUtils.trimToNull(value);
            if (trimmed != null) {
                if (htmlFileName != null) {
                    String inner = trimmed;
                    String lower = inner.toLowerCase();
                    if (lower.startsWith(BOP) && lower.endsWith(EOP)) {
                        inner = StringUtils.removeEndIgnoreCase(StringUtils.removeStartIgnoreCase(inner, BOP), EOP).trim();
                    }
                    boolean hasTags = HTML_TAG_PATTERN.matcher(inner).find();
                    if (hasTags) {
                        _html = trimmed;
                        _name = htmlFileName;
                        _text = null;
                    } else if (inner.length() > MAX_TEXT_LENGTH) {
                        _html = BOP + inner + EOP;
                        _name = htmlFileName;
                        _text = null;
                    } else {
                        _html = null;
                        _name = null;
                        _text = escapeJava(StringEscapeUtils.unescapeHtml(inner).trim());
                        if (_text.length() > MAX_LINE_LENGTH) {
                            splitText();
                        }
                    }
                } else {
                    _html = null;
                    _name = null;
                    _text = escapeJava(trimmed);
                    if (_text.length() > MAX_LINE_LENGTH) {
                        splitText();
                    }
                }
            } else {
                _html = null;
                _name = null;
                _text = null;
            }
        }

        private String escapeJava(String string) {
            if (string == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder(string.length() + 16);
            for (int i = 0; i < string.length(); i++) {
                char c = string.charAt(i);
                switch (c) {
                    case '"' ->
                        sb.append("\\\"");
                    case '\\' ->
                        sb.append("\\\\");
                    case '\b' ->
                        sb.append("\\b");
                    case '\f' ->
                        sb.append("\\f");
                    case '\n' ->
                        sb.append("\\n");
                    case '\r' ->
                        sb.append("\\r");
                    case '\t' ->
                        sb.append("\\t");
                    default -> {
                        if (c < 32 || c == 127) {
                            sb.append(String.format("\\u%04x", (int) c));
                        } else {
                            sb.append(c); // Preserves á, é, í, ó, ú, ñ, etc. as natural UTF-8!
                        }
                    }
                }
            }
            return sb.toString();
        }

        public boolean isNull() {
            return _html == null && _text == null;
        }

        public boolean hasHtml() {
            return _html != null;
        }

        public String getHtml() {
            return _html;
        }

        public boolean hasName() {
            return _name != null;
        }

        public String getName() {
            return _name;
        }

        public boolean hasText() {
            return _text != null;
        }

        public String getText() {
            return _text;
        }

        public boolean hasLines() {
            return !_lines.isEmpty();
        }

        public List<String> getLines() {
            return _lines;
        }

        private void splitText() {
            String[] words = _text.split("\\s+");
            StringBuilder line = new StringBuilder();
            for (String word : words) {
                if (word.isEmpty()) {
                    continue;
                }
                if (line.isEmpty()) {
                    line.append(word);
                } else if (line.length() + word.length() + 1 > MAX_LINE_LENGTH) {
                    _lines.add(line.toString());
                    line.setLength(0);
                    line.append(word);
                } else {
                    line.append(" ").append(word);
                }
            }
            if (line.length() > 0) {
                _lines.add(line.toString());
            }
        }

    }

    public static class ReportClassModel {

        private final Long _id;

        private final String _code;

        private final String _name;

        private final TextModel _description;

        private final int _fontSizeAdjustment;

        private final String _operationJavaClass;

        private final String _entityPackage;

        private final String _entityClass;

        private final String _operationSimple;

        private String _operationPackage;

        private String _javaName;

        private final boolean _especial;

        private final boolean _inactiva;

        private final boolean _inhabilitada;

        private final List<DataFieldModel> _dataFields = new ArrayList<>();

        private final List<ExpressionModel> _expressions = new ArrayList<>();

        public ReportClassModel(Long id, String code, String name, String description, int fontSizeAdjustment,
            boolean especial, boolean inactiva, boolean inhabilitada,
            String operationJavaClass, String entityPackage, String entityClass) {
            _id = id;
            _code = code;
            _name = name;
            _description = new TextModel(description);
            _fontSizeAdjustment = fontSizeAdjustment;
            _operationJavaClass = operationJavaClass;
            _entityPackage = entityPackage;
            _entityClass = entityClass;
            _operationSimple = StringUtils.isBlank(operationJavaClass)
                ? null
                : StringUtils.replace(operationJavaClass.trim(), "$", ".");
            _javaName = getClassName(code);
            _especial = especial;
            _inactiva = inactiva;
            _inhabilitada = inhabilitada;
        }

        void resolveOperation() {
            _operationPackage = resolveOperationPackage(_operationJavaClass, _entityPackage, _entityClass);
        }

        private String resolveOperationPackage(String claseJavaFuncion, String entPkg, String entClass) {
            if (StringUtils.isBlank(claseJavaFuncion)) {
                return null;
            }
            String cleanOp = claseJavaFuncion.trim();
            if (cleanOp.contains("$")) {
                return StringUtils.trimToNull(entPkg);
            }
            Class<?> opClass = OperationClassResolver.resolveOperationClass(entPkg, entClass, cleanOp);
            return opClass == null ? null : opClass.getPackageName();
        }

        private String getClassName(String string) {
            String str1 = StrUtils.getIdentifier(string);
            String str2 = StringUtils.strip(str1, "_");
            if (StringUtils.isBlank(str2)) {
                return "AnonymousReportClass" + _id;
            }
            String str3 = str2.replaceAll("_+", "_");
            String str4 = Character.isLetter(str2.charAt(0)) ? str3 : "J" + str3;
            String str5 = StrUtils.getUpperCamelCase(str4);
            return SourceVersion.isKeyword(str5) ? str5 + "X" : str5;
        }

        public Long getId() {
            return _id;
        }

        public String getCode() {
            return _code;
        }

        public String getName() {
            return _name;
        }

        public TextModel getDescription() {
            return _description;
        }

        public int getFontSizeAdjustment() {
            return _fontSizeAdjustment;
        }

        public String getOperationClass() {
            if (_operationSimple == null) {
                return "null";
            }
            String importSimple = StringUtils.substringBefore(_operationSimple, ".");
            if (_operationPackage != null && importSimple.equals(_javaName)) {
                return _operationPackage + "." + _operationSimple + ".class";
            }
            return _operationSimple + ".class";
        }

        public Set<String> getImports() {
            if (_operationSimple == null || _operationPackage == null) {
                return Collections.emptySet();
            }
            String importSimple = StringUtils.substringBefore(_operationSimple, ".");
            if (importSimple.equals(_javaName)) {
                return Collections.emptySet();
            }
            return Collections.singleton(_operationPackage + "." + importSimple);
        }

        public String getJavaName() {
            return _javaName;
        }

        void setJavaName(String javaName) {
            _javaName = javaName;
        }

        public boolean isEspecial() {
            return _especial;
        }

        public boolean isInactiva() {
            return _inactiva;
        }

        public boolean isInhabilitada() {
            return _inhabilitada;
        }

        public void addDataField(DataFieldModel dataField) {
            if (dataField != null) {
                _dataFields.add(dataField);
            }
        }

        public boolean hasDataFields() {
            return !_dataFields.isEmpty();
        }

        public List<DataFieldModel> getDataFields() {
            return Collections.unmodifiableList(_dataFields);
        }

        public void addExpression(ExpressionModel expression) {
            if (expression != null) {
                _expressions.add(expression);
            }
        }

        public boolean hasExpressions() {
            return !_expressions.isEmpty();
        }

        public List<ExpressionModel> getExpressions() {
            return Collections.unmodifiableList(_expressions);
        }

        @Override
        public String toString() {
            return _javaName;
        }

    }

    public static class DataFieldModel {

        private final String _name;

        private final TextModel _javaExpression;

        private final TextModel _description;

        public DataFieldModel(String name, String javaExpression, String description) {
            _name = name;
            _javaExpression = new TextModel(javaExpression);
            _description = new TextModel(description);
        }

        public String getName() {
            return _name;
        }

        public TextModel getJavaExpression() {
            return _javaExpression;
        }

        public TextModel getDescription() {
            return _description;
        }

        @Override
        public String toString() {
            return _name;
        }

    }

    public static class ExpressionModel {

        private final String _name;

        private final TextModel _text;

        public ExpressionModel(String name, String text) {
            _name = name;
            _text = new TextModel(text, "@expression$" + name);
        }

        public String getName() {
            return _name;
        }

        public TextModel getText() {
            return _text;
        }

        @Override
        public String toString() {
            return _name;
        }

    }

}
