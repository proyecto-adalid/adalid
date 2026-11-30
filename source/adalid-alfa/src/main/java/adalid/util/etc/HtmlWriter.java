/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package adalid.util.etc;

import adalid.commons.util.MarkupUtils;
import adalid.jee2.help.AbstractHelpProvider;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * HtmlWriter extrae y genera archivos de recursos HTML a partir de las clases de ayuda del framework (paquetes adalid.jee2.help.* y
 * meta.proyecto.comun.help.*), replicando la jerarquía de paquetes dentro del directorio de recursos html (src/main/resources/html).
 * <p>
 * Los archivos HTML generados contienen código HTML5 limpio y desacoplado, incorporando expresiones de variables de Velocity (como
 * <code>${project.webProjectName}</code>, <code>${project.alias}</code> y <code>${project.webPageFileExtension}</code>) para aquellos hipervínculos
 * dinámicos que son resueltos durante la generación de paquetes de recursos con la directiva <code>#evaluate</code>.
 *
 * @author Jorge Campins
 * @deprecated scheduled for removal in version 7.1.0; transitional extraction utility whose mission is complete.
 */
@Deprecated(since = "7.0", forRemoval = false)
public class HtmlWriter {

    private static boolean br_after_each_ol_ul = true;

    private static boolean br_after_each_paragraph = true;

    private static final Logger logger = LogManager.getLogger(HtmlWriter.class);

    private static final String DEFAULT_RESOURCES_HTML_PATH = "src/main/resources/html";

    private static final String TREE_BRANCH = "\u251C\u2500\u2500 ";

    private static final String TREE_LEAF = "\u2514\u2500\u2500 ";

    private final File outputDirectory;

    public static void main(String[] args) throws Exception {
        HtmlWriter writer = new HtmlWriter();
        if (args.length > 0 && !args[0].equalsIgnoreCase("ALL")) {
            String targetClassName = args[0];
            Class<?> targetClass = Class.forName(targetClassName);
            File generated = writer.write(targetClass);
            logger.info("SUCCESS: Generated single HTML file at: " + generated.getAbsolutePath());
            File baseFile = writer.getOutputDirectory();
            Path basePath = baseFile.toPath().toAbsolutePath().normalize();
            logger.info(basePath);
            Path path = generated.toPath().toAbsolutePath().normalize();
            logger.info(TREE_LEAF + basePath.relativize(path));
        } else {
            List<File> generated = writer.writeAll();
            logger.info("SUCCESS: Generated " + generated.size() + " HTML files at: " + writer.getOutputDirectory().getAbsolutePath());
            File baseFile = writer.getOutputDirectory();
            Path basePath = baseFile.toPath().toAbsolutePath().normalize();
            logger.info(basePath);
            int count = generated.size();
            for (int i = 0; i < count; i++) {
                File file = generated.get(i);
                Path path = file.toPath().toAbsolutePath().normalize();
                String prefix = (i == count - 1) ? TREE_LEAF : TREE_BRANCH;
                logger.info(prefix + basePath.relativize(path));
            }
        }
    }

    public HtmlWriter() {
        this(resolveDefaultOutputDirectory());
    }

    public HtmlWriter(File outputDirectory) {
        if (outputDirectory == null) {
            throw new IllegalArgumentException("outputDirectory cannot be null");
        }
        this.outputDirectory = outputDirectory;
    }

    private File getOutputDirectory() {
        return outputDirectory;
    }

    private static File resolveDefaultOutputDirectory() {
        File dir = new File(DEFAULT_RESOURCES_HTML_PATH);
        if (dir.exists() || new File("src/main/resources").exists()) {
            return dir;
        }
        File alt1 = new File("adalid/source/adalid-alfa", DEFAULT_RESOURCES_HTML_PATH);
        if (alt1.exists() || new File("adalid/source/adalid-alfa/src/main/resources").exists()) {
            return alt1;
        }
        File alt2 = new File("source/adalid-alfa", DEFAULT_RESOURCES_HTML_PATH);
        if (alt2.exists() || new File("source/adalid-alfa/src/main/resources").exists()) {
            return alt2;
        }
        return new File("C:/Users/jrcam/proyecto-adalid/adalid/adalid/source/adalid-alfa/src/main/resources/html");
    }

    /**
     * Extrae el texto y escribe todos los archivos HTML correspondientes a las 20 clases de ayuda de Adalid.
     *
     * @return lista de archivos HTML generados
     * @throws IOException si ocurre un error de entrada/salida
     */
    public List<File> writeAll() throws IOException {
        List<Class<? extends AbstractHelpProvider>> helpClasses = getHelpClasses();
        List<File> generated = new ArrayList<>(helpClasses.size());
        for (Class<? extends AbstractHelpProvider> clazz : helpClasses) {
            generated.add(write(clazz));
        }
        return generated;
    }

    /**
     * Extrae el texto y escribe el archivo HTML correspondiente a una clase de ayuda específica.
     *
     * @param helpClass clase de ayuda a procesar
     * @return archivo HTML generado
     * @throws IOException si ocurre un error de entrada/salida
     */
    public File write(Class<?> helpClass) throws IOException {
        if (helpClass == null) {
            throw new IllegalArgumentException("helpClass cannot be null");
        }
        String rawText = extractRawText(helpClass);
        if (rawText == null) {
            throw new IllegalStateException("No text could be extracted from class " + helpClass.getName());
        }
        String rawHtml = MarkupUtils.getHtmlFormattedString(rawText);
        String html = formatHtml(rawHtml);
        String relativePath = helpClass.getName().replace('.', '/') + ".html";
        File targetFile = new File(outputDirectory, relativePath);
        File parentDir = targetFile.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            Files.createDirectories(parentDir.toPath());
        }
        String content = html.endsWith("\n") ? html : html + "\n";
        Files.writeString(targetFile.toPath(), content, StandardCharsets.UTF_8);
        logger.info("Generated HTML file: {} ({} characters)", targetFile.getAbsolutePath(), html.length());
        return targetFile;
    }

    private static final Pattern BLOCK_START_PATTERN = Pattern.compile(
        "(?i)(?:<a\\s+id=\"[^\"]*\">\\s*</a>\\s*)?<h[1-6][^>]*>|<ul[^>]*>|<ol[^>]*>"
    );

    private static class HtmlElement {

        final boolean isBlock;

        final String content;

        HtmlElement(boolean isBlock, String content) {
            this.isBlock = isBlock;
            this.content = content;
        }

    }

    /**
     * Formatea el contenido HTML envolviendo los párrafos de texto libre en etiquetas &lt;p&gt;...&lt;/p&gt; y reemplazando los divisores
     * &lt;br&gt;&lt;br&gt; por cierres y aperturas de párrafo, manteniendo intactos los bloques &lt;ul&gt;, &lt;ol&gt;, &lt;h1..6&gt; y generando una
     * única línea continua.
     *
     * @param html contenido HTML a formatear
     * @return contenido HTML limpio y formateado en una sola línea
     */
    public static String formatHtml(String html) {
        if (html == null || html.isBlank()) {
            return html;
        }
        String text = html.trim();
        List<HtmlElement> elements = parseElements(text);
        StringBuilder sb = new StringBuilder();
        for (HtmlElement el : elements) {
            if (el.isBlock) {
                sb.append(el.content);
                if (br_after_each_ol_ul && isOlOrUl(el.content)) {
                    sb.append("<p><br></p>");
                }
            } else {
                sb.append(formatParagraphs(el.content));
            }
        }
        return sb.toString();
    }

    private static boolean isOlOrUl(String content) {
        if (content == null) {
            return false;
        }
        String s = content.trim().toLowerCase();
        return s.startsWith("<ul") || s.startsWith("<ol");
    }

    private static List<HtmlElement> parseElements(String html) {
        List<HtmlElement> list = new ArrayList<>();
        int curr = 0;
        int len = html.length();
        Matcher matcher = BLOCK_START_PATTERN.matcher(html);

        while (curr < len && matcher.find(curr)) {
            int start = matcher.start();
            if (start > curr) {
                String text = html.substring(curr, start);
                if (!text.isBlank()) {
                    list.add(new HtmlElement(false, text));
                }
            }
            int blockEnd = findBlockEnd(html, start, matcher.group());
            list.add(new HtmlElement(true, html.substring(start, blockEnd)));
            curr = blockEnd;
        }

        if (curr < len) {
            String text = html.substring(curr);
            if (!text.isBlank()) {
                list.add(new HtmlElement(false, text));
            }
        }
        return list;
    }

    private static int findBlockEnd(String html, int start, String matchedPrefix) {
        String lower = matchedPrefix.toLowerCase();
        if (lower.contains("<ul")) {
            return findBalancedEnd(html, start, "ul");
        }
        if (lower.contains("<ol")) {
            return findBalancedEnd(html, start, "ol");
        }
        Matcher hMatcher = Pattern.compile("(?i)<(h[1-6])").matcher(matchedPrefix);
        if (hMatcher.find()) {
            String tag = hMatcher.group(1).toLowerCase();
            String closeTag = "</" + tag + ">";
            int idx = html.toLowerCase().indexOf(closeTag, start);
            if (idx != -1) {
                return idx + closeTag.length();
            }
        }
        return start + matchedPrefix.length();
    }

    private static int findBalancedEnd(String html, int start, String tag) {
        String lower = html.toLowerCase();
        String openTag = "<" + tag;
        String closeTag = "</" + tag + ">";
        int depth = 0;
        int idx = start;
        int len = html.length();

        while (idx < len) {
            int nextOpen = lower.indexOf(openTag, idx);
            int nextClose = lower.indexOf(closeTag, idx);

            if (nextClose == -1) {
                return len;
            }

            if (nextOpen != -1 && nextOpen < nextClose) {
                char after = nextOpen + openTag.length() < len ? lower.charAt(nextOpen + openTag.length()) : '>';
                if (after == '>' || Character.isWhitespace(after)) {
                    depth++;
                }
                idx = nextOpen + openTag.length();
            } else {
                depth--;
                idx = nextClose + closeTag.length();
                if (depth == 0) {
                    return idx;
                }
            }
        }
        return len;
    }

    private static String formatParagraphs(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }
        String[] parts = text.split("(?i)(?:\\s*<br\\s*/?>\\s*){2,}");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            String p = trimBrAndWhitespace(part);
            if (!p.isEmpty()) {
                if (p.toLowerCase().startsWith("<p>") && p.toLowerCase().endsWith("</p>")) {
                    sb.append(p);
                } else {
                    sb.append("<p>").append(p).append("</p>");
                }
                if (br_after_each_paragraph) {
                    sb.append("<p><br></p>");
                }
            }
        }
        return sb.toString();
    }

    private static String trimBrAndWhitespace(String s) {
        String res = s.trim();
        boolean changed = true;
        while (changed) {
            changed = false;
            String lower = res.toLowerCase();
            if (lower.startsWith("<br>")) {
                res = res.substring(4).trim();
                changed = true;
            } else if (lower.startsWith("<br/>")) {
                res = res.substring(5).trim();
                changed = true;
            } else if (lower.startsWith("<br />")) {
                res = res.substring(6).trim();
                changed = true;
            }
            lower = res.toLowerCase();
            if (lower.endsWith("<br>")) {
                res = res.substring(0, res.length() - 4).trim();
                changed = true;
            } else if (lower.endsWith("<br/>")) {
                res = res.substring(0, res.length() - 5).trim();
                changed = true;
            } else if (lower.endsWith("<br />")) {
                res = res.substring(0, res.length() - 6).trim();
                changed = true;
            }
        }
        return res;
    }

    private String extractRawText(Class<?> helpClass) {
        if (!AbstractHelpProvider.class.isAssignableFrom(helpClass)) {
            throw new IllegalArgumentException("Class must extend AbstractHelpProvider: " + helpClass.getName());
        }
        try {
            Constructor<?> constructor = helpClass.getDeclaredConstructor();
            constructor.setAccessible(true);
            AbstractHelpProvider provider = (AbstractHelpProvider) constructor.newInstance();
            return provider.getLegacyText();
        } catch (ReflectiveOperationException ex) {
            throw new RuntimeException("Error extracting legacy text from " + helpClass.getName(), ex);
        }
    }

    /**
     * Lista completa de las 20 clases de ayuda de Adalid.
     *
     * @return list of help classes
     */
    private static List<Class<? extends AbstractHelpProvider>> getHelpClasses() {
        List<Class<? extends AbstractHelpProvider>> list = new ArrayList<>();
        // Special UI Components & Pages (es)
        list.add(adalid.jee2.help.es.BarraBotonesAccion1.class);
        list.add(adalid.jee2.help.es.BarraBotonesAccion2.class);
        list.add(adalid.jee2.help.es.DialogoFiltrarConsulta.class);
        list.add(adalid.jee2.help.es.DialogoGuardarConsulta.class);
        list.add(adalid.jee2.help.es.Favoritos.class);
        list.add(adalid.jee2.help.es.Menu.class);
        list.add(adalid.jee2.help.es.Personalizacion.class);
        // Special UI Components & Pages (en)
        list.add(adalid.jee2.help.en.BarraBotonesAccion1.class);
        list.add(adalid.jee2.help.en.BarraBotonesAccion2.class);
        list.add(adalid.jee2.help.en.DialogoFiltrarConsulta.class);
        list.add(adalid.jee2.help.en.DialogoGuardarConsulta.class);
        list.add(adalid.jee2.help.en.Favoritos.class);
        list.add(adalid.jee2.help.en.Menu.class);
        list.add(adalid.jee2.help.en.Personalizacion.class);
        // Common Modules (es)
        list.add(meta.proyecto.comun.help.es.Auditoria.class);
        list.add(meta.proyecto.comun.help.es.ControlAcceso.class);
        list.add(meta.proyecto.comun.help.es.ControlTareas.class);
        // Common Modules (en)
        list.add(meta.proyecto.comun.help.en.Auditoria.class);
        list.add(meta.proyecto.comun.help.en.ControlAcceso.class);
        list.add(meta.proyecto.comun.help.en.ControlTareas.class);
        return list;
    }

}
