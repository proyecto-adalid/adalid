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
package adalid.jee2.meta.proyecto.base;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * @author Jorge Campins
 */
public class XlintSettings {

    boolean all, none, cast, classfile, deprecation, depAnn, divzero,
        empty, exports, fallthrough, finallyBlock, module, opens, options, overloads, overrides,
        path, preview, processing, rawtypes, removal, serial, staticAccess, tryResources, unchecked, varargs;

    // <editor-fold defaultstate="collapsed" desc="fluent setters">
    /**
     * Activa todas las advertencias disponibles del compilador.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings all(boolean enabled) {
        all = enabled;
        return this;
    }

    /**
     * Desactiva por completo todas las advertencias del compilador.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings none(boolean enabled) {
        none = enabled;
        return this;
    }

    /**
     * Alerta sobre conversiones de tipos (castings) que son innecesarias o redundantes.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings cast(boolean enabled) {
        cast = enabled;
        return this;
    }

    /**
     * Alerta sobre problemas o inconsistencias al leer archivos compilados .class.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings classfile(boolean enabled) {
        classfile = enabled;
        return this;
    }

    /**
     * Avisa cuando se utilizan clases, métodos o variables marcadas como obsoletas.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings deprecation(boolean enabled) {
        deprecation = enabled;
        return this;
    }

    /**
     * Avisa si un elemento está documentado como obsoleto en Javadoc pero carece de la anotación @Deprecated.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings depAnn(boolean enabled) {
        depAnn = enabled;
        return this;
    }

    /**
     * Detecta divisiones por cero codificadas como constantes fijas.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings divzero(boolean enabled) {
        divzero = enabled;
        return this;
    }

    /**
     * Avisa sobre declaraciones vacías sospechosas.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings empty(boolean enabled) {
        empty = enabled;
        return this;
    }

    /**
     * Alerta sobre problemas con declaraciones exports en el sistema de módulos.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings exports(boolean enabled) {
        exports = enabled;
        return this;
    }

    /**
     * Detecta bloques case en una estructura switch que continúan hacia el siguiente case por omisión de un break.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings fallthrough(boolean enabled) {
        fallthrough = enabled;
        return this;
    }

    /**
     * Avisa si un bloque finally interrumpe el flujo normal de ejecución.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings finallyBlock(boolean enabled) {
        finallyBlock = enabled;
        return this;
    }

    /**
     * Alerta sobre problemas estructurales generales en la definición de módulos.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings module(boolean enabled) {
        module = enabled;
        return this;
    }

    /**
     * Alerta sobre problemas relacionados con declaraciones opens en el sistema de módulos.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings opens(boolean enabled) {
        opens = enabled;
        return this;
    }

    /**
     * Avisa si las opciones de línea de comandos pasadas al compilador no son válidas o están obsoletas.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings options(boolean enabled) {
        options = enabled;
        return this;
    }

    /**
     * Alerta sobre la sobrecarga de métodos cuando puede resultar ambigua.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings overloads(boolean enabled) {
        overloads = enabled;
        return this;
    }

    /**
     * Avisa sobre problemas o inconsistencias al sobrescribir (override) métodos de una clase padre.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings overrides(boolean enabled) {
        overrides = enabled;
        return this;
    }

    /**
     * Alerta si hay rutas, directorios o archivos JAR especificados en el classpath que no existen en el disco.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings path(boolean enabled) {
        path = enabled;
        return this;
    }

    /**
     * Avisa cuando el código depende de características de Java que aún están en fase de prueba (Preview).
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings preview(boolean enabled) {
        preview = enabled;
        return this;
    }

    /**
     * Alerta sobre problemas detectados por procesadores de anotaciones durante la compilación.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings processing(boolean enabled) {
        processing = enabled;
        return this;
    }

    /**
     * Avisa cuando se utilizan colecciones genéricas sin especificar su tipo de dato.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings rawtypes(boolean enabled) {
        rawtypes = enabled;
        return this;
    }

    /**
     * Avisa sobre el uso de APIs que están marcadas para ser eliminadas permanentemente en versiones futuras de Java.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings removal(boolean enabled) {
        removal = enabled;
        return this;
    }

    /**
     * Alerta si una clase implementa Serializable pero no declara un campo serialVersionUID.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings serial(boolean enabled) {
        serial = enabled;
        return this;
    }

    /**
     * Avisa si se intenta acceder a un miembro estático a través de una instancia en lugar de la clase directamente.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings staticAccess(boolean enabled) {
        staticAccess = enabled;
        return this;
    }

    /**
     * Alerta sobre problemas con bloques try-with-resources.
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings tryResources(boolean enabled) {
        tryResources = enabled;
        return this;
    }

    /**
     * Avisa sobre operaciones cuyo tipo no puede ser verificado por el compilador (ej. interacción con código sin genéricos).
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings unchecked(boolean enabled) {
        unchecked = enabled;
        return this;
    }

    /**
     * Alerta sobre operaciones o declaraciones potencialmente inseguras al usar métodos con argumentos variables (varargs).
     *
     * @param enabled true para activar la opción, false para desactivarla.
     * @return la instancia actual para encadenar llamadas.
     */
    public XlintSettings varargs(boolean enabled) {
        varargs = enabled;
        return this;
    }
    // </editor-fold>

    /**
     * Construye el conjunto de argumentos para el compilador basándose en las banderas que han sido activadas mediante la API fluida.
     *
     * @return Conjunto de strings (Ej: ["-Xlint:deprecation", "-Xlint:unchecked"])
     */
    public Set<String> getArgs() {
        Set<String> args = new LinkedHashSet<>();
        if (all) {
            args.add("-Xlint:all");
            return args;
        }
        if (none) {
            args.add("-Xlint:none");
            return args;
        }
        if (cast) {
            args.add("-Xlint:cast");
        }
        if (classfile) {
            args.add("-Xlint:classfile");
        }
        if (deprecation) {
            args.add("-Xlint:deprecation");
        }
        if (depAnn) {
            args.add("-Xlint:dep-ann");
        }
        if (divzero) {
            args.add("-Xlint:divzero");
        }
        if (empty) {
            args.add("-Xlint:empty");
        }
        if (exports) {
            args.add("-Xlint:exports");
        }
        if (fallthrough) {
            args.add("-Xlint:fallthrough");
        }
        if (finallyBlock) {
            args.add("-Xlint:finally");
        }
        if (module) {
            args.add("-Xlint:module");
        }
        if (opens) {
            args.add("-Xlint:opens");
        }
        if (options) {
            args.add("-Xlint:options");
        }
        if (overloads) {
            args.add("-Xlint:overloads");
        }
        if (overrides) {
            args.add("-Xlint:overrides");
        }
        if (path) {
            args.add("-Xlint:path");
        }
        if (preview) {
            args.add("-Xlint:preview");
        }
        if (processing) {
            args.add("-Xlint:processing");
        }
        if (rawtypes) {
            args.add("-Xlint:rawtypes");
        }
        if (removal) {
            args.add("-Xlint:removal");
        }
        if (serial) {
            args.add("-Xlint:serial");
        }
        if (staticAccess) {
            args.add("-Xlint:static");
        }
        if (tryResources) {
            args.add("-Xlint:try");
        }
        if (unchecked) {
            args.add("-Xlint:unchecked");
        }
        if (varargs) {
            args.add("-Xlint:varargs");
        }
        return args;
    }

    /**
     * Evalúa revisa si el conjunto de argumentos de compilación para determinar si no existen reglas de advertencia en la configuración.
     *
     * @return true si el conjunto está vacío o contiene "-Xlint:none", false en caso contrario.
     */
    public boolean isEmpty() {
        Set<String> args = getArgs();
        return args.isEmpty() || args.contains("-Xlint:none");
    }

    /**
     * Evalúa revisa si el conjunto de argumentos de compilación para determinar si existe al menos una regla de advertencia en la configuración.
     *
     * @return true si el conjunto no está vacío y no contiene "-Xlint:none", false en caso contrario.
     */
    public boolean isNotEmpty() {
        return !isEmpty();
    }

}
