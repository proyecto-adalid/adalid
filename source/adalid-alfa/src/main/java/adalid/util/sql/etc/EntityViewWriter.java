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
import adalid.util.*;
import adalid.util.sql.*;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * EntityViewWriter genera clases meta-java de vistas de consulta e informes (View) a partir de las definiciones almacenadas en las tablas de vistas
 * de una base de datos (vista_funcion, vista_funcion_col y sus tablas de catálogo asociadas).
 * <p>
 * EntityViewWriter utiliza la plataforma meta-java-view para generar extensiones de entidades con código meta-java de vistas. El constructor de
 * EntityViewWriter requiere los siguientes argumentos: manejador (dbms), servidor (host), puerto (port), usuario (user), contraseña (password), base
 * de datos (database) y esquema (schema). Al ejecutarse, presenta un diálogo interactivo para seleccionar una vista específica o "(all views)". Para
 * ejecutar EntityViewWriter, utilice el IDE para especificar los argumentos del programa o agregue una propiedad al archivo private.properties o al
 * archivo bootstrapping.properties. En el último caso, los argumentos deben escribirse como una lista de valores separada por comas en el valor de la
 * propiedad; por ejemplo:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>meta.util.EntityViewWriter.args=postgresql, localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>meta.util.EntityViewWriter.args=oracle, localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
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
 * <li>adalid.util.sql.etc.EntityViewWriter.postgresql.args=localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>adalid.util.sql.etc.EntityViewWriter.oracle.args=localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * En este caso, se le pedirá que elija el manejador en tiempo de ejecución para determinar la lista de argumentos a utilizar.
 * <p>
 * Las meta-clases se generan en el paquete meta.vista, el cual se almacena en el subdirectorio definido por la propiedad metajava.path del archivo
 * bootstrapping.properties, y cuyo valor predeterminado es src/test/java. Consulte el Manual de Referencia para obtener más información acerca del
 * archivo bootstrapping.properties.
 *
 * @author Jorge Campins
 */
public class EntityViewWriter extends SqlUtil {

    private static final Logger logger = LogManager.getLogger(EntityViewWriter.class);

    private static final String meta_java_package = "meta.vista";

    private static final Pattern TRAILING_INDICES_PATTERN = Pattern.compile("(?:_(\\d+))+$");

    // <editor-fold defaultstate="collapsed" desc="select statements">
    private static final String SELECT_ALL_VIEWS
        = "SELECT vf.id, vf.codigo, vf.nombre, vf.descripcion, vf.publica, vf.especial, "
        + "vf.formato, vf.ancho_pagina, vf.largo_pagina, "
        + "vf.margen_superior, vf.margen_inferior, vf.margen_izquierdo, vf.margen_derecho, "
        + "f.id AS id_funcion, d.id AS id_dominio, d.codigo_dominio, "
        + "cr.paquete_clase_recurso, cr.clase_java_clase_recurso "
        + "FROM vista_funcion vf "
        + "JOIN funcion f ON f.id = vf.funcion "
        + "JOIN dominio d ON d.id = f.dominio "
        + "JOIN clase_recurso cr ON cr.id = d.clase_recurso "
        + "ORDER BY vf.codigo";

    private static final String SELECT_COLUMNS_BY_VIEW
        = "SELECT vfc.id, vfc.nombre, vfc.alias, vfc.etiqueta, vfc.secuencia, "
        + "vfc.agregacion, vfc.grupo, vfc.orden, vfc.pixeles, "
        + "fp.clase_java, fp.es_parametro_vinculado, p.codigo_parametro "
        + "FROM vista_funcion_col vfc "
        + "JOIN funcion_parametro fp ON fp.id = vfc.columna "
        + "JOIN parametro p ON p.id = fp.parametro "
        + "WHERE vfc.vista = ? "
        + "ORDER BY vfc.secuencia, vfc.id";

    private static final String SELECT_ENTITY_REFERENCES
        = "SELECT p.codigo_parametro, fp.funcion_referencia, d.codigo_dominio AS dominio_referencia "
        + "FROM parametro p "
        + "LEFT JOIN funcion_parametro fp ON fp.parametro = p.id AND fp.funcion = ? AND fp.es_parametro_vinculado = FALSE "
        + "LEFT JOIN funcion fr ON fr.id = fp.funcion_referencia "
        + "LEFT JOIN dominio d ON d.id = fr.dominio "
        + "WHERE p.codigo_parametro LIKE ? "
        + "AND p.codigo_parametro NOT LIKE ? "
        + "AND p.clase_java = 16 "
        + "AND p.tipo_dato_par IN (4, 5) "
        + "ORDER BY p.secuencia";
    // </editor-fold>

    private final List<EntityModel> _entities = new ArrayList<>();

    public EntityViewWriter() {
        super();
    }

    public EntityViewWriter(String[] args) {
        super(args);
    }

    @Override
    public String getTargetMetajavaPackage() {
        return meta_java_package;
    }

    public Collection<EntityModel> getEntities() {
        return Collections.unmodifiableList(_entities);
    }

    public boolean write() {
        logger.info("write views");
        if (read()) {
            Writer writer = new Writer(this, "reader");
            writer.write(Platform.META_JAVA_VIEW);
            return true;
        }
        return false;
    }

    private boolean read() {
        if (!connect()) {
            return false;
        }
        _entities.clear();
        List<ViewModel> views = new ArrayList<>();
        try {
            PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_ALL_VIEWS);
            try (ResultSet rs = psw.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String code = rs.getString("codigo");
                    String name = rs.getString("nombre");
                    String description = rs.getString("descripcion");
                    boolean publica = rs.getBoolean("publica");
                    boolean especial = rs.getBoolean("especial");
                    int formato = rs.getInt("formato");
                    int anchoPagina = rs.getInt("ancho_pagina");
                    int largoPagina = rs.getInt("largo_pagina");
                    int margenSuperior = rs.getInt("margen_superior");
                    int margenInferior = rs.getInt("margen_inferior");
                    int margenIzquierdo = rs.getInt("margen_izquierdo");
                    int margenDerecho = rs.getInt("margen_derecho");
                    long funcionId = rs.getLong("id_funcion");
                    long dominioId = rs.getLong("id_dominio");
                    String codigoDominio = rs.getString("codigo_dominio");
                    String pkg = rs.getString("paquete_clase_recurso");
                    String javaClass = rs.getString("clase_java_clase_recurso");
                    ViewModel view = new ViewModel(id, code, name, description, publica, especial,
                        formato, anchoPagina, largoPagina,
                        margenSuperior, margenInferior, margenIzquierdo, margenDerecho,
                        funcionId, dominioId, codigoDominio, pkg, javaClass);
                    views.add(view);
                }
            }
            if (views.isEmpty()) {
                logger.warn("no views found");
                return false;
            }
            if (!GraphicsEnvironment.isHeadless()) {
                List<ViewModel> chosen = chooseView(views);
                if (chosen == null) {
                    logger.info("cancelled");
                    return false;
                }
                views = chosen;
            }
            Map<String, EntityModel> entityMap = new LinkedHashMap<>();
            for (ViewModel view : views) {
                String parentClass = view.getParentClass();
                EntityModel entity = entityMap.computeIfAbsent(parentClass,
                    k -> new EntityModel(view.getDomainId(), view.getDomainCode(), view.getEntityPackage(), view.getEntitySimpleName()));
                entity.addView(view);
            }
            _entities.addAll(entityMap.values());
            Map<String, List<EntityReferenceRow>> refCache = new HashMap<>();
            for (EntityModel entity : _entities) {
                for (ViewModel view : entity.getViews()) {
                    readColumns(entity, view, refCache);
                }
            }
            logger.info("loaded entities with views: " + _entities.size());
            return !_entities.isEmpty();
        } catch (SQLException ex) {
            logger.error("failed to read views", ex);
            return false;
        } finally {
            close();
        }
    }

    private List<ViewModel> chooseView(List<ViewModel> views) {
        final String title = "Choose View";
        final int type = JOptionPane.QUESTION_MESSAGE;
        final int optionType = JOptionPane.OK_CANCEL_OPTION;
        views.sort(Comparator.comparing(ViewModel::getDisplayEntity, String.CASE_INSENSITIVE_ORDER)
            .thenComparing(ViewModel::getDisplayName, String.CASE_INSENSITIVE_ORDER)
            .thenComparing(ViewModel::getId));
        String[] columnNames = {"Entity", "Name"};
        Object[][] data = new Object[views.size()][2];
        for (int i = 0; i < views.size(); i++) {
            ViewModel v = views.get(i);
            data[i][0] = v.getDisplayEntity();
            data[i][1] = v.getDisplayName();
        }
        DefaultTableModel model = new DefaultTableModel(data, columnNames) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        table.getColumnModel().getColumn(0).setPreferredWidth(160);
        table.getColumnModel().getColumn(1).setPreferredWidth(360);
        table.selectAll();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(540, Math.min(360, Math.max(120, (views.size() + 2) * table.getRowHeight()))));
        int result = JOptionPane.showConfirmDialog(null, scrollPane, title, optionType, type);
        if (result != JOptionPane.OK_OPTION) {
            return null;
        }
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length == 0) {
            return null;
        }
        List<ViewModel> selected = new ArrayList<>(selectedRows.length);
        for (int row : selectedRows) {
            selected.add(views.get(table.convertRowIndexToModel(row)));
        }
        return selected;
    }

    private void readColumns(EntityModel entity, ViewModel view, Map<String, List<EntityReferenceRow>> refCache) throws SQLException {
        PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_COLUMNS_BY_VIEW);
        Map<Long, String> columnPathsById = new LinkedHashMap<>();
        List<RawColumnRow> rows = new ArrayList<>();
        try (ResultSet rs = psw.executeQuery(new Object[]{view.getId()})) {
            while (rs.next()) {
                long id = rs.getLong("id");
                String nombre = rs.getString("nombre");
                String alias = rs.getString("alias");
                String etiqueta = rs.getString("etiqueta");
                int secuencia = rs.getInt("secuencia");
                int agregacionVal = rs.getInt("agregacion");
                Integer agregacion = rs.wasNull() ? null : agregacionVal;
                long grupoVal = rs.getLong("grupo");
                Long grupo = rs.wasNull() ? null : grupoVal;
                boolean orden = rs.getBoolean("orden");
                int pixelesVal = rs.getInt("pixeles");
                Integer pixeles = rs.wasNull() ? null : pixelesVal;
                int claseJava = rs.getInt("clase_java");
                boolean vinculado = rs.getBoolean("es_parametro_vinculado");
                String codigoParametro = rs.getString("codigo_parametro");

                String columnPath = resolvePropertyPath(view.getFunctionId(), view.getDomainCode(),
                    alias, vinculado, codigoParametro, refCache);
                columnPathsById.put(id, columnPath);
                String entityChain = claseJava == 16
                    ? columnPath
                    : StringUtils.substringBeforeLast(columnPath, ".");
                if (StringUtils.contains(entityChain, ".")) {
                    entity.addAllocationString(entityChain);
                }
                rows.add(new RawColumnRow(id, nombre, alias, etiqueta, secuencia, agregacion, grupo, orden, pixeles, columnPath));
            }
        }
        for (RawColumnRow row : rows) {
            String groupColumnPath = row.grupo != null ? columnPathsById.get(row.grupo) : null;
            FieldModel field = new FieldModel(row.id, row.nombre, row.alias, row.etiqueta, row.secuencia,
                row.agregacion, groupColumnPath, row.orden, row.pixeles, row.columnPath);
            view.addField(field);
        }
    }

    private String resolvePropertyPath(long rootFuncionId, String rootDomainCode,
        String alias, boolean vinculado, String codigoParametro,
        Map<String, List<EntityReferenceRow>> refCache) throws SQLException {
        String leafSql = StringUtils.contains(codigoParametro, ".")
            ? StringUtils.substringAfterLast(codigoParametro, ".")
            : codigoParametro;
        String leafJava = StrUtils.getCamelCase(leafSql);
        if (!vinculado) {
            return leafJava;
        }
        List<Integer> indices = extractJoinIndices(alias, leafSql);
        if (indices.isEmpty()) {
            return leafJava;
        }
        List<String> segments = new ArrayList<>();
        long currentFuncionId = rootFuncionId;
        String currentDomainCode = rootDomainCode;
        for (int refIndex : indices) {
            if (currentDomainCode == null) {
                break;
            }
            List<EntityReferenceRow> refs = getEntityReferences(currentFuncionId, currentDomainCode, refCache);
            if (refIndex < 1 || refIndex > refs.size()) {
                logger.warn("reference index " + refIndex + " out of range for domain " + currentDomainCode + " (alias=" + alias + ")");
                break;
            }
            EntityReferenceRow ref = refs.get(refIndex - 1);
            segments.add(ref.javaName);
            currentFuncionId = ref.funcionReferencia;
            currentDomainCode = ref.dominioReferencia;
        }
        segments.add(leafJava);
        return StringUtils.join(segments, ".");
    }

    private List<Integer> extractJoinIndices(String alias, String leafSql) {
        List<Integer> indices = new ArrayList<>();
        if (StringUtils.isBlank(alias)) {
            return indices;
        }
        String suffix = null;
        if (StringUtils.isNotBlank(leafSql) && alias.startsWith(leafSql + "_")) {
            suffix = alias.substring(leafSql.length());
        } else {
            Matcher matcher = TRAILING_INDICES_PATTERN.matcher(alias);
            if (matcher.find()) {
                suffix = matcher.group();
            }
        }
        if (StringUtils.isNotBlank(suffix)) {
            String[] parts = StringUtils.split(suffix, '_');
            for (String part : parts) {
                if (StringUtils.isNumeric(part)) {
                    indices.add(Integer.valueOf(part));
                }
            }
        }
        return indices;
    }

    private List<EntityReferenceRow> getEntityReferences(long funcionId, String domainCode,
        Map<String, List<EntityReferenceRow>> refCache) throws SQLException {
        String key = funcionId + ":" + domainCode;
        List<EntityReferenceRow> cached = refCache.get(key);
        if (cached != null) {
            return cached;
        }
        List<EntityReferenceRow> list = new ArrayList<>();
        PreparedStatementWrapper psw = new PreparedStatementWrapper(SELECT_ENTITY_REFERENCES);
        Object[] params = new Object[]{funcionId, domainCode + ".%", domainCode + ".%.%"};
        try (ResultSet rs = psw.executeQuery(params)) {
            while (rs.next()) {
                String codigoParametro = rs.getString("codigo_parametro");
                long funcionReferencia = rs.getLong("funcion_referencia");
                String dominioReferencia = rs.getString("dominio_referencia");
                String propSql = StringUtils.substringAfter(codigoParametro, ".");
                String javaName = StrUtils.getCamelCase(propSql);
                list.add(new EntityReferenceRow(javaName, funcionReferencia, dominioReferencia));
            }
        }
        refCache.put(key, list);
        return list;
    }

    private record EntityReferenceRow(String javaName, long funcionReferencia, String dominioReferencia) {

    }

    private record RawColumnRow(long id, String nombre, String alias, String etiqueta, int secuencia,
        Integer agregacion, Long grupo, boolean orden, Integer pixeles, String columnPath) {

    }

    public static class TextModel {

        private static final int MAX_LINE_LENGTH = 120;

        private final String _text;

        private final List<String> _lines = new ArrayList<>();

        public TextModel(String string) {
            String trimmed = StringUtils.trimToNull(string);
            if (trimmed != null) {
                _text = escapeJava(StringEscapeUtils.unescapeHtml(trimmed).trim());
                if (_text.length() > MAX_LINE_LENGTH) {
                    splitText();
                }
            } else {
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
                            sb.append(c);
                        }
                    }
                }
            }
            return sb.toString();
        }

        public boolean isNull() {
            return _text == null;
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

    public static class EntityModel {

        private final long _domainId;

        private final String _domainCode;

        private final String _entityPackage;

        private final String _entitySimpleName;

        private final String _parentClass;

        private final String _javaName;

        private final List<ViewModel> _views = new ArrayList<>();

        private final Set<String> _allocationStrings = new LinkedHashSet<>();

        public EntityModel(long domainId, String domainCode, String entityPackage, String entitySimpleName) {
            _domainId = domainId;
            _domainCode = domainCode;
            _entityPackage = entityPackage;
            _entitySimpleName = entitySimpleName;
            _parentClass = StringUtils.isNotBlank(entityPackage) ? entityPackage + "." + entitySimpleName : entitySimpleName;
            _javaName = entitySimpleName;
        }

        public long getDomainId() {
            return _domainId;
        }

        public String getDomainCode() {
            return _domainCode;
        }

        public String getEntityPackage() {
            return _entityPackage;
        }

        public String getEntitySimpleName() {
            return _entitySimpleName;
        }

        public String getParentClass() {
            return _parentClass;
        }

        public String getJavaName() {
            return _javaName;
        }

        public void addView(ViewModel view) {
            if (view != null) {
                _views.add(view);
            }
        }

        public boolean hasViews() {
            return !_views.isEmpty();
        }

        public List<ViewModel> getViews() {
            return Collections.unmodifiableList(_views);
        }

        public void addAllocationString(String path) {
            if (StringUtils.isBlank(path)) {
                return;
            }
            for (String existing : _allocationStrings) {
                if (existing.equals(path) || existing.startsWith(path + ".")) {
                    return;
                }
            }
            _allocationStrings.removeIf(existing -> path.startsWith(existing + "."));
            _allocationStrings.add(path);
        }

        public boolean hasAllocationStrings() {
            return !_allocationStrings.isEmpty();
        }

        public Set<String> getAllocationStrings() {
            return Collections.unmodifiableSet(_allocationStrings);
        }

        @Override
        public String toString() {
            return _javaName;
        }

    }

    public static class ViewModel {

        private final Long _id;

        private final String _code;

        private final String _name;

        private final TextModel _label;

        private final TextModel _description;

        private final String _javaName;

        private final boolean _publica;

        private final boolean _especial;

        private final int _formato;

        private final int _anchoPagina;

        private final int _largoPagina;

        private final int _margenSuperior;

        private final int _margenInferior;

        private final int _margenIzquierdo;

        private final int _margenDerecho;

        private final boolean _customPageFormat;

        private final String _pageFormatClass;

        private final long _functionId;

        private final long _domainId;

        private final String _domainCode;

        private final String _entityPackage;

        private final String _entitySimpleName;

        private final String _parentClass;

        private final List<FieldModel> _fields = new ArrayList<>();

        public ViewModel(Long id, String code, String name, String description, boolean publica, boolean especial,
            int formato, int anchoPagina, int largoPagina,
            int margenSuperior, int margenInferior, int margenIzquierdo, int margenDerecho,
            long functionId, long domainId, String domainCode, String entityPackage, String entityJavaClass) {
            _id = id;
            _code = code;
            _name = name;
            _label = new TextModel(name);
            String descTrimmed = StringUtils.trimToNull(description);
            String nameTrimmed = StringUtils.trimToNull(name);
            _description = descTrimmed != null && !descTrimmed.equals(nameTrimmed) ? new TextModel(descTrimmed) : new TextModel(null);
            String idSuffix = String.valueOf(id).replace('-', '_');
            _javaName = "view" + idSuffix;
            _publica = publica;
            _especial = especial;
            _formato = formato;
            _anchoPagina = anchoPagina;
            _largoPagina = largoPagina;
            _margenSuperior = margenSuperior;
            _margenInferior = margenInferior;
            _margenIzquierdo = margenIzquierdo;
            _margenDerecho = margenDerecho;
            _customPageFormat = formato == 0 && !isDefaultPageFormatDimensions(anchoPagina, largoPagina,
                margenSuperior, margenInferior, margenIzquierdo, margenDerecho);
            _pageFormatClass = _customPageFormat ? null : resolveStandardPageFormatClassName(formato) + ".class";
            _functionId = functionId;
            _domainId = domainId;
            _domainCode = domainCode;
            _entityPackage = entityPackage;
            _entitySimpleName = StringUtils.contains(entityJavaClass, ".")
                ? StringUtils.substringAfterLast(entityJavaClass, ".")
                : entityJavaClass;
            _parentClass = StringUtils.isNotBlank(_entityPackage) ? _entityPackage + "." + _entitySimpleName : _entitySimpleName;
        }

        private static boolean isDefaultPageFormatDimensions(int ancho, int largo, int top, int bottom, int left, int right) {
            return ancho == 1008 && largo == 774 && top == 24 && bottom == 24 && left == 24 && right == 24;
        }

        private static String resolveStandardPageFormatClassName(int formato) {
            return switch (formato) {
                case 1 ->
                    "LandscapeA4";
                case 2 ->
                    "PortraitA4";
                case 3 ->
                    "LandscapeB5";
                case 4 ->
                    "PortraitB5";
                case 5 ->
                    "LandscapeLegal";
                case 6 ->
                    "PortraitLegal";
                case 7 ->
                    "LandscapeLetter";
                case 8 ->
                    "PortraitLetter";
                case 9 ->
                    "Ledger";
                case 10 ->
                    "Tabloid";
                default ->
                    "DefaultPageFormat";
            };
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

        public String getDisplayEntity() {
            return _especial && StringUtils.contains(_code, ".") ? StringUtils.substringBefore(_code, ".") : _entitySimpleName;
        }

        public String getDisplayName() {
            return _especial && StringUtils.contains(_code, ".") ? StringUtils.substringAfter(_code, ".") : _name;
        }

        public TextModel getLabel() {
            return _label;
        }

        public TextModel getDescription() {
            return _description;
        }

        public String getJavaName() {
            return _javaName;
        }

        public boolean isPublica() {
            return _publica;
        }

        public boolean isEspecial() {
            return _especial;
        }

        public int getFormato() {
            return _formato;
        }

        public int getAnchoPagina() {
            return _anchoPagina;
        }

        public int getLargoPagina() {
            return _largoPagina;
        }

        public int getMargenSuperior() {
            return _margenSuperior;
        }

        public int getMargenInferior() {
            return _margenInferior;
        }

        public int getMargenIzquierdo() {
            return _margenIzquierdo;
        }

        public int getMargenDerecho() {
            return _margenDerecho;
        }

        public boolean isCustomPageFormat() {
            return _customPageFormat;
        }

        public String getPageFormatClass() {
            return _pageFormatClass;
        }

        public long getFunctionId() {
            return _functionId;
        }

        public long getDomainId() {
            return _domainId;
        }

        public String getDomainCode() {
            return _domainCode;
        }

        public String getEntityPackage() {
            return _entityPackage;
        }

        public String getEntitySimpleName() {
            return _entitySimpleName;
        }

        public String getParentClass() {
            return _parentClass;
        }

        public void addField(FieldModel field) {
            if (field != null) {
                _fields.add(field);
            }
        }

        public boolean hasFields() {
            return !_fields.isEmpty();
        }

        public List<FieldModel> getFields() {
            return Collections.unmodifiableList(_fields);
        }

        @Override
        public String toString() {
            return _javaName;
        }

    }

    public static class FieldModel {

        private final long _id;

        private final String _name;

        private final String _alias;

        private final TextModel _label;

        private final int _sequence;

        private final boolean _controlField;

        private final boolean _headingField;

        private final boolean _detailField;

        private final ViewFieldAggregation _aggregation;

        private final String _groupColumnPath;

        private final boolean _orden;

        private final Integer _pixels;

        private final String _columnPath;

        public FieldModel(long id, String name, String alias, String etiqueta, int sequence,
            Integer agregacion, String groupColumnPath, boolean orden, Integer pixels, String columnPath) {
            _id = id;
            _name = name;
            _alias = alias;
            _label = new TextModel(etiqueta);
            _sequence = sequence;
            if (agregacion != null && agregacion == 0) {
                _controlField = true;
                _headingField = false;
                _detailField = false;
                _aggregation = null;
                _groupColumnPath = columnPath;
            } else if (agregacion == null && StringUtils.isNotBlank(groupColumnPath)) {
                _controlField = false;
                _headingField = true;
                _detailField = false;
                _aggregation = null;
                _groupColumnPath = groupColumnPath;
            } else {
                _controlField = false;
                _headingField = false;
                _detailField = true;
                _aggregation = resolveAggregation(agregacion);
                _groupColumnPath = null;
            }
            _orden = orden;
            _pixels = pixels;
            _columnPath = columnPath;
        }

        private static ViewFieldAggregation resolveAggregation(Integer agregacion) {
            if (agregacion == null || agregacion <= 0) {
                return null;
            }
            for (ViewFieldAggregation vfa : ViewFieldAggregation.values()) {
                if (vfa.getNumber() == agregacion) {
                    return vfa;
                }
            }
            return null;
        }

        public long getId() {
            return _id;
        }

        public String getName() {
            return _name;
        }

        public String getAlias() {
            return _alias;
        }

        public TextModel getLabel() {
            return _label;
        }

        public int getSequence() {
            return _sequence;
        }

        public boolean isControlField() {
            return _controlField;
        }

        public boolean isHeadingField() {
            return _headingField;
        }

        public boolean isDetailField() {
            return _detailField;
        }

        public boolean hasAggregation() {
            return _aggregation != null;
        }

        public ViewFieldAggregation getAggregation() {
            return _aggregation;
        }

        public String getGroupColumnPath() {
            return _groupColumnPath;
        }

        public boolean isOrden() {
            return _orden;
        }

        public boolean hasPixels() {
            return _pixels != null;
        }

        public Integer getPixels() {
            return _pixels;
        }

        public String getColumnPath() {
            return _columnPath;
        }

        @Override
        public String toString() {
            return _sequence + " " + _columnPath;
        }

    }

}
