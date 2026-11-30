/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package adalid.core;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * ResourceReader carga recursos desde el classpath a partir de una ruta o una clase de ayuda o módulo, resolviendo la ruta relativa según la
 * jerarquía de paquetes dentro de la carpeta {@code src/main/resources/} del proyecto.
 *
 * @author Jorge Campins
 */
public class ResourceReader {

    private static final Logger logger = LogManager.getLogger(ResourceReader.class);

    public static final String HTML = "html";

    public static final String HTML_ROOT = HTML + "/";

    public static final String HTML_TYPE = ".html";

    /**
     * Lee y retorna el contenido HTML correspondiente a la clase especificada.
     *
     * @param clazz la clase de ayuda o módulo cuyo archivo HTML se desea leer
     * @return el contenido HTML limpio y recortado, o {@code null} si el recurso no existe o no pudo ser leído
     */
    public static String readHtml(Class<?> clazz) {
        if (clazz == null) {
            return null;
        }
        String resourcePath = getResourcePath(clazz);
        InputStream stream = getResourceAsStream(resourcePath, clazz);
        return readHtml(resourcePath, stream);
    }

    /**
     * Lee y retorna el contenido HTML correspondiente a la ruta especificada.
     *
     * @param path la ruta del archivo HTML que se desea leer
     * @param anchor el objeto o clase cuyo class loader se debe utilizar en primera instancia para leer el archivo
     * @return el contenido HTML limpio y recortado, o {@code null} si el recurso no existe o no pudo ser leído
     */
    public static String readHtml(String path, Object anchor) {
        path = StringUtils.trimToNull(path);
        if (path == null) {
            return null;
        }
        if (anchor == null) {
            return null;
        }
        String resourcePath = getResourcePath(path);
        Class<?> clazz = anchor instanceof Class<?> c ? c : anchor.getClass();
        InputStream stream = getResourceAsStream(resourcePath, clazz);
        return readHtml(resourcePath, stream);
    }

    private static String readHtml(String resourcePath, InputStream stream) {
        if (stream == null) {
            logger.warn("Missing HTML resource: " + resourcePath);
            return null;
        }
        try (InputStream is = stream) {
            byte[] bytes = is.readAllBytes();
            String s = new String(bytes, StandardCharsets.UTF_8).strip();
            return s.isEmpty() ? null : s;
        } catch (IOException e) {
            logger.error("Error reading HTML resource: " + resourcePath + " - " + e.getMessage(), e);
            return null;
        }
    }

    private static String getResourcePath(Class<?> clazz) {
        return HTML_ROOT + clazz.getName().replace('.', '/') + HTML_TYPE;
    }

    private static String getResourcePath(String path) {
        if (path.startsWith(HTML_ROOT)) {
        } else if (path.startsWith("/")) {
            path = HTML + path;
        } else {
            path = HTML_ROOT + path;
        }
        if (path.endsWith(HTML_TYPE)) {
        } else {
            path = path + HTML_TYPE;
        }
        return path;
    }

    private static InputStream getResourceAsStream(String name, Class<?> clazz) {
        InputStream stream = XS2.getResourceAsStream(name, clazz.getClassLoader());
        return stream != null ? stream : XS2.getResourceAsStream(name, Thread.currentThread().getContextClassLoader());
    }

}
