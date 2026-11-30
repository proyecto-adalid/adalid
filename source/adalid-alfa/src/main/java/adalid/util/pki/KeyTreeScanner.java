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
package adalid.util.pki;

import java.io.File;
import java.net.URL;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Jorge Campins
 */
public class KeyTreeScanner {

    private static final Logger logger = LogManager.getLogger(KeyTreeScanner.class);

    public static Set<Class<? extends KeyEntry>> scan(Class<? extends KeyEntry> baseClass) {
        Set<Class<? extends KeyEntry>> classes = new LinkedHashSet<>();
        String packageName = baseClass.getPackageName();
        String path = packageName.replace('.', '/');
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        try {
            URL resource = classLoader.getResource(path);
            if (resource == null) {
                logger.error("No se pudo encontrar el recurso para el paquete: " + packageName);
                return classes;
            }
            File directory = new File(resource.getFile());
            scanPackage(packageName, directory, 0, classes);
        } catch (Exception e) {
            logger.error("Error al escanear paquetes", e);
        }
        return classes;
    }

    private static void scanPackage(String packageName, File directory, int depth, Set<Class<? extends KeyEntry>> classes) {
//      logger.info(packageName + " " + directory + " " + depth);
        if (!directory.exists()) {
            return;
        }
        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }
        Arrays.sort(files);
        if (depth > 0) {
            for (File file : files) {
                if (file.isDirectory()) {
                    continue;
                }
                if (file.getName().endsWith(".class")) {
                    String className = packageName + '.' + file.getName().substring(0, file.getName().length() - 6);
                    try {
                        Class<?> clazz = Class.forName(className);
                        // Verifica que sea una subclase de KeyEntry concreta
                        if (KeyEntry.class.isAssignableFrom(clazz) && !clazz.isInterface() && !java.lang.reflect.Modifier.isAbstract(clazz.getModifiers())) {
                            @SuppressWarnings("unchecked")
                            Class<? extends KeyEntry> keyEntryClass = (Class<? extends KeyEntry>) clazz;
                            classes.add(keyEntryClass);
                        }
                    } catch (ClassNotFoundException e) {
                        logger.error("Clase no encontrada: " + className, e);
                    }
                }
            }
        }
        for (File file : files) {
            if (file.isDirectory()) {
                scanPackage(packageName + "." + file.getName(), file, depth + 1, classes);
            }
        }
    }

}
