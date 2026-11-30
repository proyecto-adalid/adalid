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
package adalid.commons.util;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.tika.Tika;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * @author Jorge Campins
 */
public class KonTiki {

    private static final Logger logger = LogManager.getLogger(KonTiki.class);

    private static final Map<String, Set<String>> mimeTypeExtensions = new LinkedHashMap<>();

    private static final Map<String, Set<String>> extensionMimeTypes = new LinkedHashMap<>();

    private static final Map<String, Set<String>> tikaTypeExtensions = new LinkedHashMap<>();

    public static final Tika Tika = new Tika();

    static {
        loadMimeTypes();
    }

    public static void main(String[] args) {
        listMimeTypes(false, true);
    }

    private static void loadMimeTypes() {
        final String resource = "/org/apache/tika/mime/tika-mimetypes.xml";
        try (InputStream inputStream = KonTiki.class.getResourceAsStream(resource)) {
            if (inputStream == null) {
                logger.fatal("resource " + resource + " not found");
                return;
            }
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream);
            NodeList mimeTypeNodes = document.getElementsByTagName("mime-type");
            for (int i = 0; i < mimeTypeNodes.getLength(); i++) {
                Node mimeTypeNode = mimeTypeNodes.item(i);
//              String typeName = mimeTypeNode.getAttributes().getNamedItem("type").getNodeValue();
                NamedNodeMap attributes = mimeTypeNode.getAttributes();
                if (attributes == null) {
                    logger.debug("mime-type node has no attributes");
                    continue;
                }
                Node typeNode = attributes.getNamedItem("type");
                if (typeNode == null) {
                    logger.debug("mime-type node has no type attribute");
                    continue;
                }
                String typeName = typeNode.getNodeValue();
                if (StringUtils.isBlank(typeName)) {
                    logger.debug("mime-type type attribute is blank");
                    continue;
                }
                NodeList children = mimeTypeNode.getChildNodes();
                Set<String> extensions = new LinkedHashSet<>();
                for (int j = 0; j < children.getLength(); j++) {
                    Node child = children.item(j);
                    if ("glob".equals(child.getNodeName())) {
//                      String pattern = child.getAttributes().getNamedItem("pattern").getNodeValue();
                        NamedNodeMap childAttributes = child.getAttributes();
                        if (childAttributes == null) {
                            logger.debug("mime-type " + typeName + " glob node has no attributes");
                            continue;
                        }
                        Node patternNode = childAttributes.getNamedItem("pattern");
                        if (patternNode == null) {
                            logger.debug("mime-type " + typeName + " glob node has no pattern attribute");
                            continue;
                        }
                        String pattern = patternNode.getNodeValue();
                        if (StringUtils.isBlank(pattern)) {
                            logger.debug("mime-type " + typeName + " glob node pattern attribute is blank");
                            continue;
                        }
                        if (pattern != null && pattern.contains(".")) {
                            String extension = pattern.substring(pattern.lastIndexOf('.') + 1).toLowerCase();
                            extensions.add(extension);
                        }
                    }
                }
                if (extensions.isEmpty()) {
                    logger.debug("mime-type " + typeName + " has no extensions");
                    continue;
                }
                mimeTypeExtensions.put(typeName, extensions);
                for (String extension : extensions) {
                    extensionMimeTypes.computeIfAbsent(extension, k -> new LinkedHashSet<>()).add(typeName);
                }
            }
            for (Map.Entry<String, Set<String>> entry : mimeTypeExtensions.entrySet()) {
                String mimeType = entry.getKey();
                String type = StringUtils.substringBefore(mimeType, "/");
                tikaTypeExtensions.computeIfAbsent(type, k -> new LinkedHashSet<>()).addAll(entry.getValue());
            }
        } catch (Exception e) {
            logger.fatal(e);
        }
    }

    private static final String defaultExtension = "bin";

    public static String getDefaultExtension() {
        return defaultExtension;
    }

    public static String getExtension(String mimeType) {
        if (StringUtils.isBlank(mimeType)) {
            return null;
        }
        Set<String> set = mimeTypeExtensions.get(mimeType);
        return set == null || set.isEmpty() ? null : getExtension(mimeType, set);
    }

    private static String getExtension(String mimeType, Set<String> set) {
        for (String extension : set) {
            if (mimeType.endsWith("/" + extension)) {
                return extension;
            }
        }
        return set.iterator().next();
    }

    private static final Set<String> defaultExtensions = Collections.singleton(defaultExtension);

    public static Set<String> getDefaultExtensions() {
        return defaultExtensions;
    }

    public static Set<String> getExtensions(String mimeType) {
        if (StringUtils.isBlank(mimeType)) {
            return Collections.emptySet();
        }
        Set<String> set = mimeTypeExtensions.get(mimeType);
        return set == null || set.isEmpty() ? Collections.emptySet() : set;
    }

    private static final String defaultMimeType = "application/octet-stream";

    public static String getDefaultMimeType() {
        return defaultMimeType;
    }

    private static final String defaultTextType = "text/plain";

    public static String getDefaultTextType() {
        return defaultTextType;
    }

    public static String getMimeType(String path) {
        if (StringUtils.isBlank(path)) {
            return null;
        }
        String extension = extension(path);
        if (extension.equals("txt")) {
            return defaultTextType;
        }
        Set<String> set = extensionMimeTypes.get(extension);
        return set == null || set.isEmpty() ? null : getMimeType(extension, set);
    }

    private static String getMimeType(String extension, Set<String> set) {
        for (String mimeType : set) {
            if (mimeType.endsWith("/" + extension)) {
                return mimeType;
            }
        }
        return set.iterator().next();
    }

    private static final Set<String> defaultMimeTypes = Collections.singleton(defaultMimeType);

    public static Set<String> getDefaultMimeTypes() {
        return defaultMimeTypes;
    }

    public static Set<String> getMimeTypes(String path) {
        if (StringUtils.isBlank(path)) {
            return Collections.emptySet();
        }
        String extension = extension(path);
        Set<String> set = extensionMimeTypes.get(extension);
        return set == null || set.isEmpty() ? Collections.emptySet() : set;
    }

    public static void listMimeTypes() {
        listMimeTypes(false, false);
    }

    public static void listMimeTypes(boolean oneToMany, boolean typeOnly) {
        int m = 0;
        int p = 0;
        for (Map.Entry<String, Set<String>> entry : mimeTypeExtensions.entrySet()) {
            Set<String> set = entry.getValue();
            int size = set.size();
            if (size > 1) {
                if (oneToMany) {
                    logger.info(entry.getKey() + " -> " + String.join(", ", set));
                }
                p++;
            }
            m += size;
        }
        int n = 0;
        int q = 0;
        for (Map.Entry<String, Set<String>> entry : extensionMimeTypes.entrySet()) {
            Set<String> set = entry.getValue();
            int size = set.size();
            if (size > 1) {
                if (oneToMany) {
                    logger.info(entry.getKey() + " -> " + String.join(", ", set));
                }
                q++;
            }
            n += set.size();
        }
        if (typeOnly) {
            tikaTypeExtensions.entrySet().stream()
                .sorted(Map.Entry.comparingByKey()) // ordena por clave (alfabéticamente)
                .forEach(entry -> {
                    List<String> sortedExtensions = new ArrayList<>(entry.getValue());
                    Collections.sort(sortedExtensions); // ordena las extensiones
                    logger.info(entry.getKey() + " -> " + sortedExtensions.size() + ", " + String.join(", ", sortedExtensions));
                });
        }
        logger.info("mime-types=" + mimeTypeExtensions.size() + "\textensions=" + m + "\tone-to-many=" + p);
        logger.info("extensions=" + extensionMimeTypes.size() + "\tmime-types=" + n + "\tone-to-many=" + q);
        logger.info("tika-types=" + tikaTypeExtensions.size());
    }

    public static String getProperPath(String path, byte[] blob) {
        if (blob != null && path != null && !path.contains(".")) {
            try {
                String mediaType = Tika.detect(blob);
                String extension = getExtension(mediaType);
                if (StringUtils.isNotBlank(extension)) {
                    return path + "." + extension;
                }
            } catch (Exception ex) {
                logger.error(ex);
            }
        }
        return path;
    }

    //<editor-fold defaultstate="collapsed" desc="extensiones comunmente utilizadas">
    /*
    private static final String[] images = {"bmp", "gif", "jpe", "jpeg", "jpg", "pbm", "pcx", "pgm", "png", "ppm", "psd", "ras", "webp"};

    /**/
    public static boolean isValidGraphicImageFileFormat(String path) {
        /*
        return endsWithExtension(path, images);
        /**/
        return pathWithExtension(path, TikaType.IMAGE);
    }

    /*
    private static final String[] audios = {"mp3", "oga", "wav", "weba"};

    /**/
    public static boolean isValidAudioFileFormat(String path) {
        /*
        return endsWithExtension(path, audios);
        /**/
        return pathWithExtension(path, TikaType.AUDIO);
    }

    /*
    private static final String[] videos = {"mp4", "ogv", "webm"};

    /**/
    public static boolean isValidVideoFileFormat(String path) {
        /*
        return endsWithExtension(path, videos);
        /**/
        return pathWithExtension(path, TikaType.VIDEO);
    }

    /*
    private static final String[] textos = {"csv", "log", "properties", "tsv", "txt"};

    /**/
    public static boolean isValidTextFileFormat(String path) {
        /*
        return endsWithExtension(path, textos);
        /**/
        return pathWithExtension(path, TikaType.TEXT);
    }

    private static final String[] hipertextos = {"htm", "html"};

    public static boolean isValidHypertextFileFormat(String path) {
        return endsWithExtension(path, hipertextos);
    }

    private static final String[] sourceCodes = {"bat", "css", "java", "jrtx", "jrxml", "js", "psql", "sh", "sql", "vm", "xhtml", "xml"};

    public static boolean isValidSourceCodeFileFormat(String path) {
        return endsWithExtension(path, sourceCodes);
    }

    private static final String[] pdf = {"pdf"};

    public static boolean isValidPDFFileFormat(String path) {
        return endsWithExtension(path, pdf);
    }

    private static final String[] word = {"doc", "docx", "odt", "rtf"};

    public static boolean isValidWordFileFormat(String path) {
        return endsWithExtension(path, word);
    }

    private static final String[] excel = {"xls", "xlsx", "ods", "csv"};

    public static boolean isValidExcelFileFormat(String path) {
        return endsWithExtension(path, excel);
    }

    private static final String[] powerpoint = {"ppt", "pptx", "odp"};

    public static boolean isValidPowerpointFileFormat(String path) {
        return endsWithExtension(path, powerpoint);
    }

    private static final String[] markup = {"htm", "html", "xhtml", "jrxml", "xml"};

    public static boolean isValidMarkupLanguageFileFormat(String path) {
        return endsWithExtension(path, markup);
    }

    private static final String[] zip = {"zip"};

    public static boolean isValidZipFileFormat(String path) {
        return endsWithExtension(path, zip);
    }

    /*
    private static final String[] flash = {"flv", "mp3", "swf"};

    public static boolean isValidFlashPlayerFileFormat(String path) {
        return endsWithExtension(path, flash);
    }

    private static final String[] quicktime = {"aif", "aiff", "aac", "au", "bmp", "gsm", "mov", "mid", "midi", "mpg", "mpeg", "mp4", "m4a",
        "psd", "qt", "qtif", "qif", "qti", "snd", "tif", "tiff", "wav", "3g2", "3gp"};

    public static boolean isValidQuicktimePlayerFileFormat(String path) {
        return endsWithExtension(path, quicktime);
    }

    private static final String[] real = {"ra", "ram", "rm", "rpm", "rv", "smi", "smil"};

    public static boolean isValidRealPlayerFileFormat(String path) {
        return endsWithExtension(path, real);
    }

    private static final String[] windows = {"asx", "asf", "avi", "wma", "wmv"};

    public static boolean isValidWindowsPlayerFileFormat(String path) {
        return endsWithExtension(path, windows);
    }

    /**/
    public enum TikaType {

        APPLICATION, AUDIO, CHEMICAL, IMAGE, MESSAGE, MODEL, MULTIPART, TEXT, VIDEO, X_CONFERENCE; // TODO: mantener sincronizado con Apache Tike Core

        public String getTypeName() {
            return name().toLowerCase().replace('_', '-');
        }

        public String[] getExtensionsArray() {
            return getExtensions().stream().sorted(String.CASE_INSENSITIVE_ORDER).toArray(String[]::new);
        }

        public Set<String> getExtensions() {
            Set<String> set = tikaTypeExtensions.get(getTypeName());
            return set == null || set.isEmpty() ? Collections.emptySet() : set;
        }

    }

    private static boolean pathWithExtension(String path, TikaType type) {
        return StringUtils.isNotBlank(path) && type != null && type.getExtensions().contains(extension(path));
    }

    private static String extension(String path) {
        return StringUtils.substringAfterLast("." + path, ".").toLowerCase();
    }

    private static boolean endsWithExtension(String path, String[] extensions) {
        if (StringUtils.isNotBlank(path) && extensions != null) {
            for (String extension : extensions) {
                if (StringUtils.endsWithIgnoreCase(path, "." + extension)) {
                    return true;
                }
            }
        }
        return false;
    }
    // </editor-fold>

    public static boolean isStreamedContentPlayerAvailable(String path) {
        return getStreamedContentPlayer(path) != null;
    }

    public static String getStreamedContentPlayer(String path) {
        return isValidPDFFileFormat(path) ? "pdf" : null;
    }

    public static String getStreamedContentType(String path) {
        return getMimeType(path);
    }

}
