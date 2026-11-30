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

import adalid.core.Operation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Resolves standalone {@link Operation} classes declared in their own source files by inspecting the owning meta-entity class via reflection.
 *
 * @author Jorge Campins
 */
public final class OperationClassResolver {

    private static final Logger logger = LogManager.getLogger(OperationClassResolver.class);

    private OperationClassResolver() {
    }

    /**
     * Resolves the {@link Class} of a standalone {@link Operation} declared or inherited as a non-private field on the specified meta-entity.
     *
     * @param entityPackage the meta-entity package name ({@code paquete_clase_recurso})
     * @param entityClass the entity class name ({@code clase_java_clase_recurso})
     * @param operationClassName the unqualified simple class name of the standalone operation
     * @return the {@link Class} of the first matching non-private {@link Operation} field found, or {@code null} if not resolved
     */
    public static Class<?> resolveOperationClass(String entityPackage, String entityClass, String operationClassName) {
        if (StringUtils.isBlank(operationClassName)) {
            logger.error("Operation class name is blank");
            return null;
        }
        String cleanOp = operationClassName.trim();
        if (StringUtils.isBlank(entityPackage)) {
            logger.error("Entity package is missing; cannot resolve operation " + cleanOp);
            return null;
        }
        if (StringUtils.isBlank(entityClass)) {
            logger.error("Entity class is missing; cannot resolve operation " + cleanOp);
            return null;
        }
        String trimmedEntityClass = entityClass.trim();
        String entSimple = trimmedEntityClass.contains(".")
            ? StringUtils.substringAfterLast(trimmedEntityClass, ".")
            : trimmedEntityClass;
        String metaEntityClassName = entityPackage.trim() + "." + entSimple;
        Class<?> metaEntityClass = loadClass(metaEntityClassName);
        if (metaEntityClass == null) {
            return null;
        }
        for (Class<?> current = metaEntityClass; current != null && current != Object.class; current = current.getSuperclass()) {
            for (Field field : current.getDeclaredFields()) {
                if (Modifier.isPrivate(field.getModifiers())) {
                    continue;
                }
                Class<?> fieldType = field.getType();
                if (Operation.class.isAssignableFrom(fieldType) && cleanOp.equals(fieldType.getSimpleName())) {
                    return fieldType;
                }
            }
        }
        logger.error("Meta-entity " + metaEntityClassName + " has no non-private declared or inherited Operation field of type " + cleanOp);
        return null;
    }

    private static Class<?> loadClass(String fqn) {
        ClassLoader contextLoader = Thread.currentThread().getContextClassLoader();
        ClassLoader ownLoader = OperationClassResolver.class.getClassLoader();
        ClassLoader[] loaders = contextLoader != null && contextLoader != ownLoader
            ? new ClassLoader[]{contextLoader, ownLoader}
            : new ClassLoader[]{ownLoader};
        for (ClassLoader loader : loaders) {
            try {
                return Class.forName(fqn, false, loader);
            } catch (ClassNotFoundException | LinkageError ignored) {
                // Try next classloader.
            }
        }
        logger.error("Meta-entity class not found on classpath: " + fqn);
        return null;
    }

}
