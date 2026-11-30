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
import adalid.core.enums.*;
import adalid.core.routines.*;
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
import java.util.LinkedHashSet;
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

import static adalid.core.enums.BasicDatabaseOperationType.*;
import static adalid.core.enums.StepDisplayType.*;

/**
 * RoutineWriter genera clases meta-java de rutinas de usuario (UserRoutine) a partir de las definiciones almacenadas en las tablas de configuración
 * de una base de datos (rutina_usuario, paso_rutina, variable_rutina y sus tablas de catálogo asociadas).
 * <p>
 * RoutineWriter utiliza la plataforma meta-java-routine para generar código meta-java de rutinas de usuario. El constructor de RoutineWriter requiere
 * los siguientes argumentos: manejador (dbms), servidor (host), puerto (port), usuario (user), contraseña (password), base de datos (database) y
 * esquema (schema). Al ejecutarse, si existen múltiples rutinas en la base de datos, presenta un diálogo interactivo para seleccionar una rutina
 * específica o "(all routines)". Para ejecutar RoutineWriter, utilice el IDE para especificar los argumentos del programa o agregue una propiedad al
 * archivo private.properties o al archivo bootstrapping.properties. En el último caso, los argumentos deben escribirse como una lista de valores
 * separada por comas en el valor de la propiedad; por ejemplo:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>meta.util.RoutineWriter.args=postgresql, localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>meta.util.RoutineWriter.args=oracle, localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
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
 * <li>adalid.util.sql.etc.RoutineWriter.postgresql.args=localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>adalid.util.sql.etc.RoutineWriter.oracle.args=localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * En este caso, se le pedirá que elija el manejador en tiempo de ejecución para determinar la lista de argumentos a utilizar.
 * <p>
 * Las meta-clases se generan en el paquete meta.rutina, el cual se almacena en el subdirectorio definido por la propiedad metajava.path del archivo
 * bootstrapping.properties, y cuyo valor predeterminado es src/test/java. Consulte el Manual de Referencia para obtener más información acerca del
 * archivo bootstrapping.properties.
 * <p>
 * Los fragmentos HTML se generan en el subdirectorio html/meta/rutina/NombreClaseRutina, donde NombreClaseRutina corresponde al nombre simple de la
 * meta-clase generada, en el subdirectorio resources que corresponde al subdirectorio java definido por la propiedad metajava.path del archivo
 * bootstrapping.properties; por lo tanto, su valor predeterminado es src/test/resources/html/meta/rutina/NombreClaseRutina.
 *
 * @author Jorge Campins
 */
public class RoutineWriter extends SqlUtil {

    private static final Logger logger = LogManager.getLogger(RoutineWriter.class);

    private static final String html_root = UserRoutine.HTML_ROOT;

    private static final String html_type = UserRoutine.HTML_TYPE;

    private static final String meta_java_package = "meta.rutina";

    // <editor-fold defaultstate="collapsed" desc="select statements">
    private static final String SELECT_ALL_ROUTINES
        = "SELECT id, codigo, nombre, descripcion, especial, inactiva FROM rutina_usuario ORDER BY codigo";

    private static final String SELECT_VARIABLES_BY_ROUTINE
        = "SELECT v.nombre, v.descripcion, cr.paquete_clase_recurso, cr.clase_java_clase_recurso "
        + "FROM variable_rutina v "
        + "JOIN clase_recurso cr ON cr.id = v.clase_recurso "
        + "WHERE v.rutina = ? "
        + "ORDER BY v.id";

    private static final String SELECT_STEPS_BY_ROUTINE
        = "SELECT "
        + "p.numero, p.nombre, p.descripcion, p.sin_restricciones, p.retornar_al_confirmar, p.obligatorio, "
        + "cr.paquete_clase_recurso AS paquete_entidad, cr.clase_java_clase_recurso AS clase_entidad, "
        + "pg.tipo_pagina, "
        + "f.tipo_funcion, f.clase_java AS clase_java_funcion, "
        + "crm.paquete_clase_recurso AS paquete_maestro, crm.clase_java_clase_recurso AS clase_maestro, "
        + "par.nombre_parametro AS referencia_maestro, "
        + "ve.nombre AS nombre_variable_entrada, "
        + "vs.nombre AS nombre_variable_salida "
        + "FROM paso_rutina p "
        + "JOIN pagina pg ON pg.id = p.pagina "
        + "JOIN dominio d ON d.id = pg.dominio "
        + "JOIN clase_recurso cr ON cr.id = d.clase_recurso "
        + "JOIN funcion f ON f.id = p.funcion "
        + "LEFT JOIN dominio dm ON dm.id = pg.dominio_maestro "
        + "LEFT JOIN clase_recurso crm ON crm.id = dm.clase_recurso "
        + "LEFT JOIN parametro par ON par.id = pg.parametro "
        + "LEFT JOIN variable_rutina ve ON ve.id = p.entrada "
        + "LEFT JOIN variable_rutina vs ON vs.id = p.salida "
        + "WHERE p.rutina = ? "
        + "ORDER BY p.numero";
    // </editor-fold>

    private final List<RoutineModel> _routines = new ArrayList<>();

    public RoutineWriter() {
        super();
    }

    public RoutineWriter(String[] args) {
        super(args);
    }

    @Override
    public String getTargetMetajavaPackage() {
        return meta_java_package;
    }

    public Collection<RoutineModel> getRoutines() {
        return Collections.unmodifiableList(_routines);
    }

    public boolean write() {
        logger.info("write routines");
        if (read()) {
            Writer writer = new Writer(this, "reader");
            writer.write(Platform.META_JAVA_ROUTINE);
            writeDescriptionFiles();
            return true;
        }
        return false;
    }

    private void writeDescriptionFiles() {
        for (RoutineModel routine : _routines) {
            File folder = new File(getResourcesPath(), html_root + routine.getJavaName());
            FileUtils.deleteQuietly(folder);
            if (routine.getDescription().hasName()) {
                DescriptionModel description = routine.getDescription();
                writeDescriptionFile(folder, description);
            }
            for (VariableModel var : routine.getVariables()) {
                if (var.getDescription().hasName()) {
                    DescriptionModel description = var.getDescription();
                    writeDescriptionFile(folder, description);
                }
            }
            for (StepModel step : routine.getSteps()) {
                if (step.getDescription().hasName()) {
                    DescriptionModel description = step.getDescription();
                    writeDescriptionFile(folder, description);
                }
            }
        }
    }

    private void writeDescriptionFile(File folder, DescriptionModel description) {
        File file = new File(folder, description.getName() + html_type);
        try {
            FileUtils.writeStringToFile(file, description.getHtml(), StandardCharsets.UTF_8);
            logger.info("wrote description file: " + file.getPath());
        } catch (IOException ex) {
            logger.error("failed to write description file " + file.getPath(), ex);
        }
    }

    private boolean read() {
        if (!connect()) {
            return false;
        }
        _routines.clear();
        try {
            PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_ALL_ROUTINES);
            try (ResultSet rs = psw.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String code = rs.getString("codigo");
                    String name = rs.getString("nombre");
                    String description = rs.getString("descripcion");
                    boolean especial = rs.getBoolean("especial");
                    boolean inactiva = rs.getBoolean("inactiva");
                    RoutineModel routine = new RoutineModel(id, code, name, description, especial, inactiva);
                    _routines.add(routine);
                }
            }
            if (_routines.isEmpty()) {
                logger.warn("no routines found");
                return false;
            }
            resolveClassNameCollisions(_routines);
            if (!GraphicsEnvironment.isHeadless()) {
                List<RoutineModel> chosen = chooseRoutine(_routines);
                if (chosen == null) {
                    _routines.clear();
                    logger.info("generation cancelled");
                    return false;
                }
                _routines.clear();
                _routines.addAll(chosen);
            }
            for (RoutineModel routine : _routines) {
                readVariables(routine);
                readSteps(routine);
            }
            logger.info("loaded routines: " + _routines.size());
            return !_routines.isEmpty();
        } catch (SQLException ex) {
            logger.error("failed to read routines", ex);
            return false;
        } finally {
            close();
        }
    }

    private void resolveClassNameCollisions(List<RoutineModel> routines) {
        Map<String, Integer> counts = new HashMap<>();
        for (RoutineModel r : routines) {
            counts.merge(r.getJavaName(), 1, Integer::sum);
        }
        for (RoutineModel r : routines) {
            if (counts.get(r.getJavaName()) > 1) {
                r.setJavaName(r.getJavaName() + r.getId());
            }
        }
    }

    private List<RoutineModel> chooseRoutine(List<RoutineModel> routines) {
        final String title = "Choose Routine";
        final int type = JOptionPane.QUESTION_MESSAGE;
        final int optionType = JOptionPane.OK_CANCEL_OPTION;
        String[] columnNames = {"Code", "Name"};
        Object[][] data = new Object[routines.size()][2];
        for (int i = 0; i < routines.size(); i++) {
            RoutineModel r = routines.get(i);
            data[i][0] = r.getCode();
            data[i][1] = r.getName();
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
        scrollPane.setPreferredSize(new Dimension(540, Math.min(360, Math.max(120, (routines.size() + 2) * table.getRowHeight()))));
        int result = JOptionPane.showConfirmDialog(null, scrollPane, title, optionType, type);
        if (result != JOptionPane.OK_OPTION) {
            return null;
        }
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length == 0) {
            return null;
        }
        List<RoutineModel> selected = new ArrayList<>(selectedRows.length);
        for (int row : selectedRows) {
            selected.add(routines.get(table.convertRowIndexToModel(row)));
        }
        return selected;
    }

    private void readVariables(RoutineModel routine) throws SQLException {
        PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_VARIABLES_BY_ROUTINE);
        try (ResultSet rs = psw.executeQuery(new Object[]{routine.getId()})) {
            Map<String, Integer> counts = new HashMap<>();
            while (rs.next()) {
                String name = rs.getString("nombre");
                String description = rs.getString("descripcion");
                String pkg = rs.getString("paquete_clase_recurso");
                String javaClass = rs.getString("clase_java_clase_recurso");
                String base = getFieldName(name);
                int counter = counts.getOrDefault(base, 0);
                counts.put(base, counter + 1);
                String javaName = counter == 0 ? base : base + counter;
                VariableModel var = new VariableModel(name, description, pkg, javaClass, javaName);
                routine.addVariable(var);
            }
        }
    }

    private String getFieldName(String string) {
        String str1 = StrUtils.getIdentifier(string);
        String str2 = StringUtils.strip(str1, "_");
        if (StringUtils.isBlank(str2)) {
            return "variable";
        }
        String str3 = str2.replaceAll("_+", "_");
        String str4 = Character.isLetter(str2.charAt(0)) ? str3 : "v" + str3;
        String str5 = StrUtils.getCamelCase(str4);
        return SourceVersion.isKeyword(str5) ? "_" + str5 : str5;
    }

    private void readSteps(RoutineModel routine) throws SQLException {
        PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_STEPS_BY_ROUTINE);
        try (ResultSet rs = psw.executeQuery(new Object[]{routine.getId()})) {
            while (rs.next()) {
                int number = rs.getInt("numero");
                String name = rs.getString("nombre");
                String description = rs.getString("descripcion");
                boolean unrestricted = rs.getBoolean("sin_restricciones");
                boolean returnUponCommit = rs.getBoolean("retornar_al_confirmar");
                boolean mandatory = rs.getBoolean("obligatorio");
                String entPkg = rs.getString("paquete_entidad");
                String entClass = rs.getString("clase_entidad");
                int tipoPagina = rs.getInt("tipo_pagina");
                int tipoFuncion = rs.getInt("tipo_funcion");
                String claseJavaFuncion = rs.getString("clase_java_funcion");
                String masterPkg = rs.getString("paquete_maestro");
                String masterClass = rs.getString("clase_maestro");
                String reference = rs.getString("referencia_maestro");
                String inVarName = rs.getString("nombre_variable_entrada");
                String outVarName = rs.getString("nombre_variable_salida");
                String inputVar = inVarName != null && routine.getVariableByName(inVarName) != null
                    ? routine.getVariableByName(inVarName).getJavaName() : null;
                String outputVar = outVarName != null && routine.getVariableByName(outVarName) != null
                    ? routine.getVariableByName(outVarName).getJavaName() : null;
                StepModel step = new StepModel(number, name, description,
                    entPkg, entClass,
                    tipoPagina, tipoFuncion, claseJavaFuncion,
                    masterPkg, masterClass, reference,
                    unrestricted, returnUponCommit, mandatory,
                    inputVar, outputVar);
                routine.addStep(step);
            }
        }
    }

    public static class DescriptionModel {

        private static final int MAX_LINE_LENGTH = 120;

        private static final int MAX_TEXT_LENGTH = MAX_LINE_LENGTH * 5;

        private static final Pattern HTML_TAG_PATTERN = Pattern.compile("<[a-zA-Z/][^>]*>");

        private static final String BOP = "<p>", EOP = "</p>";

        private final String _html, _name, _text;

        private final List<String> _lines = new ArrayList<>();

        public DescriptionModel(String description, String fileName) {
            String trimmed = StringUtils.trimToNull(description);
            if (trimmed != null) {
                String inner = trimmed;
                String lower = inner.toLowerCase();
                if (lower.startsWith(BOP) && lower.endsWith(EOP)) {
                    inner = StringUtils.removeEndIgnoreCase(StringUtils.removeStartIgnoreCase(inner, BOP), EOP).trim();
                }
                boolean hasTags = HTML_TAG_PATTERN.matcher(inner).find();
                if (hasTags) {
                    _html = trimmed;
                    _name = fileName;
                    _text = null;
                } else if (inner.length() > MAX_TEXT_LENGTH) {
                    _html = BOP + inner + EOP;
                    _name = fileName;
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

    public static class RoutineModel {

        private final Long _id;

        private final String _code;

        private final String _name;

        private final DescriptionModel _description;

        private String _javaName;

        private final boolean _especial;

        private final boolean _inactiva;

        private final List<VariableModel> _variables = new ArrayList<>();

        private final List<StepModel> _steps = new ArrayList<>();

        public RoutineModel(Long id, String code, String name, String description, boolean especial, boolean inactiva) {
            _id = id;
            _code = code;
            _name = name;
            _description = new DescriptionModel(description, "@routine");
            _javaName = getClassName(code);
            _especial = especial;
            _inactiva = inactiva;
        }

        private String getClassName(String string) {
            String str1 = StrUtils.getIdentifier(string);
            String str2 = StringUtils.strip(str1, "_");
            if (StringUtils.isBlank(str2)) {
                return "AnonymousRoutine" + _id;
            }
            String str3 = str2.replaceAll("_+", "_");
            String str4 = Character.isLetter(str2.charAt(0)) ? str3 : "R" + str3;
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

        public DescriptionModel getDescription() {
            return _description;
        }

        public boolean isEspecial() {
            return _especial;
        }

        public boolean isInactiva() {
            return _inactiva;
        }

        public void addVariable(VariableModel variable) {
            if (variable != null) {
                _variables.add(variable);
            }
        }

        public boolean hasVariables() {
            return !_variables.isEmpty();
        }

        public List<VariableModel> getVariables() {
            return Collections.unmodifiableList(_variables);
        }

        public VariableModel getVariableByName(String name) {
            if (name == null) {
                return null;
            }
            for (VariableModel var : _variables) {
                if (name.equalsIgnoreCase(var.getName())) {
                    return var;
                }
            }
            return null;
        }

        public String getVariablesDeclaration() {
            List<String> names = new ArrayList<>();
            for (VariableModel var : _variables) {
                names.add(var.getJavaName());
            }
            return StringUtils.join(names, ", ");
        }

        public void addStep(StepModel step) {
            if (step != null) {
                _steps.add(step);
            }
        }

        public boolean hasSteps() {
            return !_steps.isEmpty();
        }

        public List<StepModel> getSteps() {
            return Collections.unmodifiableList(_steps);
        }

        public Set<String> getImports() {
            Set<String> set = new LinkedHashSet<>();
            for (VariableModel var : _variables) {
                if (StringUtils.isNotBlank(var.getEntityImport())) {
                    set.add(var.getEntityImport());
                }
            }
            for (StepModel step : _steps) {
                if (StringUtils.isNotBlank(step.getEntityImport())) {
                    set.add(step.getEntityImport());
                }
                if (StringUtils.isNotBlank(step.getOperationImport())) {
                    set.add(step.getOperationImport());
                }
                if (StringUtils.isNotBlank(step.getMasterImport())) {
                    set.add(step.getMasterImport());
                }
            }
            return set;
        }

        public String getJavaName() {
            return _javaName;
        }

        void setJavaName(String javaName) {
            _javaName = javaName;
        }

        @Override
        public String toString() {
            return _javaName;
        }

    }

    public static class VariableModel {

        private final String _name;

        private final DescriptionModel _description;

        private final String _package;

        private final String _javaClass;

        private final String _javaName;

        private final String _entityClass;

        private final String _entityImport;

        public VariableModel(String name, String description, String pkg, String javaClass, String javaName) {
            _name = name;
            _description = new DescriptionModel(description, "@variable$" + javaName);
            _package = pkg;
            _javaClass = javaClass;
            _javaName = javaName;
            String simpleName = StringUtils.substringAfterLast(javaClass, ".");
            _entityClass = simpleName + ".class";
            _entityImport = StringUtils.isNotBlank(pkg) ? pkg + "." + simpleName : simpleName;
        }

        public String getName() {
            return _name;
        }

        public DescriptionModel getDescription() {
            return _description;
        }

        public String getPackage() {
            return _package;
        }

        public String getJavaClass() {
            return _javaClass;
        }

        public String getJavaName() {
            return _javaName;
        }

        public String getEntityClass() {
            return _entityClass;
        }

        public String getEntityImport() {
            return _entityImport;
        }

        @Override
        public String toString() {
            return _javaName;
        }

    }

    public static class StepModel {

        private final int _number;

        private final String _name;

        private final DescriptionModel _description;

        private final String _entityClass;

        private final String _entityImport;

        private final StepDisplayType _displayType;

        private BasicDatabaseOperationType _operationType;

        private String _operationClass, _operationImport, _operationSetter;

        private final boolean _hasMaster;

        private final String _masterClass;

        private final String _masterImport;

        private final String _reference;

        private final boolean _unrestricted;

        private final boolean _returnUponCommit;

        private final boolean _mandatory;

        private final String _inputVariable;

        private final String _outputVariable;

        public StepModel(int number, String name, String description,
            String entPkg, String entClass,
            int tipoPagina, int tipoFuncion, String claseJavaFuncion,
            String masterPkg, String masterClass, String reference,
            boolean unrestricted, boolean returnUponCommit, boolean mandatory,
            String inputVar, String outputVar) {
            _number = number;
            _name = name;
            _description = new DescriptionModel(description, "@step#" + number);
            String entSimple = StringUtils.substringAfterLast(entClass, ".");
            _entityClass = entSimple + ".class";
            _entityImport = StringUtils.isNotBlank(entPkg) ? entPkg + "." + entSimple : entSimple;
            _displayType = switch (tipoPagina) {
                case 1 ->
                    WRITING_TABLE;
                case 2 ->
                    WRITING_DETAIL;
                case 4 ->
                    PROCESSING_CONSOLE;
                case 5 ->
                    READING_TABLE;
                default ->
                    WRITING_DETAIL;
            };
            switch (tipoFuncion) {
                case 21 -> {
                    _operationType = SELECT;
                }
                case 22 -> {
                    _operationClass = resolveOperationClass(claseJavaFuncion);
                    _operationImport = resolveOperationImport(entPkg, entClass, claseJavaFuncion);
                    _operationSetter = "setReportOperationClass";
                }
                case 23 -> {
                    _operationClass = resolveOperationClass(claseJavaFuncion);
                    _operationImport = resolveOperationImport(entPkg, entClass, claseJavaFuncion);
                    _operationSetter = "setExportOperationClass";
                }
                case 31 -> {
                    _operationType = INSERT;
                }
                case 32 -> {
                    _operationType = UPDATE;
                }
                case 33 -> {
                    _operationType = DELETE;
                }
                case 41 -> {
                    _operationClass = resolveOperationClass(claseJavaFuncion);
                    _operationImport = resolveOperationImport(entPkg, entClass, claseJavaFuncion);
                    _operationSetter = "setProcessOperationClass";
                }
                default -> {
                    _operationType = SELECT;
                }

            }
            if (StringUtils.isNotBlank(masterClass)) {
                _hasMaster = true;
                String masterSimple = StringUtils.substringAfterLast(masterClass, ".");
                _masterClass = masterSimple + ".class";
                _masterImport = StringUtils.isNotBlank(masterPkg) ? masterPkg + "." + masterSimple : masterSimple;
                _reference = reference;
            } else {
                _hasMaster = false;
                _masterClass = null;
                _masterImport = null;
                _reference = null;
            }
            _unrestricted = unrestricted;
            _returnUponCommit = returnUponCommit;
            _mandatory = mandatory;
            _inputVariable = inputVar;
            _outputVariable = outputVar;
        }

        private static String resolveOperationClass(String claseJavaFuncion) {
            if (StringUtils.isBlank(claseJavaFuncion)) {
                return "null";
            }
            String clean = claseJavaFuncion.replace('$', '.');
            return clean + ".class";
        }

        private static String resolveOperationImport(String entPkg, String entClass, String claseJavaFuncion) {
            if (StringUtils.isBlank(claseJavaFuncion) || claseJavaFuncion.contains("$")) {
                return null;
            }
            Class<?> opClass = OperationClassResolver.resolveOperationClass(entPkg, entClass, claseJavaFuncion);
            return opClass == null ? null : opClass.getCanonicalName();
        }

        public int getNumber() {
            return _number;
        }

        public String getName() {
            return _name;
        }

        public DescriptionModel getDescription() {
            return _description;
        }

        public String getEntityClass() {
            return _entityClass;
        }

        public String getEntityImport() {
            return _entityImport;
        }

        public StepDisplayType getDisplayType() {
            return _displayType;
        }

        public String getOperationClass() {
            return _operationClass;
        }

        public String getOperationImport() {
            return _operationImport;
        }

        public String getOperationSetter() {
            return _operationSetter;
        }

        public BasicDatabaseOperationType getOperationType() {
            return _operationType;
        }

        public boolean hasMaster() {
            return _hasMaster;
        }

        public String getMasterClass() {
            return _masterClass;
        }

        public String getMasterImport() {
            return _masterImport;
        }

        public String getReference() {
            return _reference;
        }

        public boolean isUnrestricted() {
            return _unrestricted;
        }

        public boolean isReturnUponCommit() {
            return _returnUponCommit;
        }

        public boolean isMandatory() {
            return _mandatory;
        }

        public boolean hasInput() {
            return StringUtils.isNotBlank(_inputVariable);
        }

        public String getInputVariable() {
            return _inputVariable;
        }

        public boolean hasOutput() {
            return StringUtils.isNotBlank(_outputVariable);
        }

        public String getOutputVariable() {
            return _outputVariable;
        }

        @Override
        public String toString() {
            return _number + " " + _name;
        }

    }

}
