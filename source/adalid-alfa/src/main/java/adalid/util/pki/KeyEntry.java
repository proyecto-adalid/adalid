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

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Jorge Campins
 */
public abstract class KeyEntry {

    private static final Logger logger = LogManager.getLogger(KeyEntry.class);

    private static final Map<Class<? extends KeyEntry>, KeyEntry> INSTANCES = new ConcurrentHashMap<>();

    private static KeyEntry RCA;

    public static <T extends KeyEntry> T getInstance(Class<T> clazz) {
        return clazz == null ? null : clazz.cast(INSTANCES.computeIfAbsent(clazz, KeyEntry::createInstance));
    }

    private static <T extends KeyEntry> T createInstance(Class<T> clazz) {
        try {
            Constructor<T> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            return constructor.newInstance();
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
            String message = KeyUtils.getString(e);
            logger.fatal(message);
            throw new RuntimeException("Error construyendo la instancia de " + clazz.getCanonicalName());
        }
    }

    public static void generate(Class<? extends KeyEntry> clazz) {
        generate(clazz, true);
    }

    public static void generate(Class<? extends KeyEntry> clazz, boolean recursively) {
        if (clazz == null) {
            return;
        }
        try {
//          logger.info(KeyUtils.pad("build") + clazz.getCanonicalName());
            Set<KeyEntry> set = new LinkedHashSet<>();
            KeyEntry instance = getInstance(clazz);
            KeyData root = instance.build();
            KeyType type = root.getType();
            if (recursively && type != KeyType.EEC) {
                /*
                String matchingPackageName = getMatchingPackageName(clazz, type);
                String matchingPackagePrefix = matchingPackageName == null ? null : matchingPackageName + '.';
                /**/
                Set<Class<? extends KeyEntry>> classes = KeyTreeScanner.scan(clazz);
                for (Class<? extends KeyEntry> c : classes) {
                    /*
                    String classPackagePrefix = c.getPackageName() + '.';
                    if (matchingPackagePrefix == null || classPackagePrefix.startsWith(matchingPackagePrefix)) {
                        add(set, root, c);
                    }
                    /**/
                    add(set, root, c);
                }
            }
            instance.generate();
            if (root.getDisposition() == KeyData.Disposition.GENERATE) {
                for (KeyEntry key : set) {
                    key.generate();
                }
                success(clazz, set);
            }
        } catch (Exception e) {
            String message = KeyUtils.getString(e);
            logger.fatal(message);
        }
    }

    private static void add(Set<KeyEntry> set, KeyData root, Class<? extends KeyEntry> c) throws Exception {
//      logger.info(KeyUtils.pad("build") + c.getCanonicalName());
        KeyEntry key = getInstance(c);
        KeyData node = key.build();
        if (node.isIssuedBy(root)) {
            set.add(key);
        }
    }

    private static void success(Class<? extends KeyEntry> clazz, Set<KeyEntry> set) {
        String message = KeyUtils.pad("success");
        if (set.isEmpty()) {
            message += clazz.getCanonicalName() + " generado exitosamente";
        } else {
            List<String> names = set.stream().map(e -> e.getClass().getCanonicalName()).toList();
            String pack = clazz.getPackageName();
            String joined = clazz.getSimpleName() + ", " + StringUtils.join(names, ", ").replace(pack + ".", "");
            /*
            int lastComma = joined.lastIndexOf(", ");
            if (lastComma >= 0) {
                joined = joined.substring(0, lastComma) + " y " + joined.substring(lastComma + 2);
            }
            /**/
            message += pack + ".[" + joined + "] generados exitosamente";
        }
        logger.info(message);
    }

    /*
    private static String getMatchingPackageName(Class<? extends KeyEntry> clazz, KeyType type) {
        return type != KeyType.ICA ? null : clazz.getPackageName() + '.' + getMatchingPackageName(clazz.getSimpleName());
    }

    private static String getMatchingPackageName(String simpleName) {
        if (StringUtils.isAllLowerCase(simpleName) || StringUtils.isAllUpperCase(simpleName)) {
            return simpleName.toLowerCase();
        }
        String x = simpleName.trim();
        String y = "";
        boolean b = false;
        char c;
        for (int i = 0; i < x.length(); i++) {
            c = x.charAt(i);
            if (Character.isUpperCase(c)) {
                if (b) {
                    y += '.';
                }
                y += Character.toLowerCase(c);
            } else {
                y += c;
            }
            b = ((c >= 'A') && (c <= 'Z')) || ((c >= 'a') && (c <= 'z')) || ((c >= '0') && (c <= '9'));
        }
        return y;
    }

    /**/
    public static KeyData build(Class<? extends KeyEntry> clazz) throws Exception {
        return clazz == null ? null : getInstance(clazz).build();
    }

    public void generate() throws Exception {
        logger.info(KeyUtils.pad("generate") + getClass().getCanonicalName());
        KeyData data = build();
        if (data.getType() == KeyType.RCA) {
            KeyTools.buildApplicationTrustStore(data);
        } else {
            KeyTools.buildSubordinateCertificate(data);
        }
    }

    private KeyData keyData;

    KeyData getKeyData() {
        return keyData;
    }

    private boolean building;

    public KeyData build() throws Exception {
        if (keyData == null) {
            if (building) {
                throw new RuntimeException("Referencia circular detectada en " + getClass().getCanonicalName());
            }
            logger.info(KeyUtils.pad("build") + getClass().getCanonicalName());
            building = true;
            keyData = getBuilder().withEntry(this).build();
            if (keyData.getType() == KeyType.RCA) {
                if (RCA == null) {
                    RCA = this;
                    logger.trace(KeyUtils.pad("RCA") + getClass().getCanonicalName());
                } else {
                    throw new RuntimeException("RCA detectada en " + getClass().getCanonicalName());
                }
            }
        }
        return keyData;
    }

    public abstract KeyDataBuilder getBuilder() throws Exception;

    public static String createDirectories(String first, String... more) throws IOException {
        return Files.createDirectories(Path.of(first, more)).normalize().toString();
    }

}
