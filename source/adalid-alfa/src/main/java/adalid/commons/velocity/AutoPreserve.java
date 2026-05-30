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
package adalid.commons.velocity;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Configuration class for the auto-preserve feature.
 *
 * @author Jorge Campins
 */
public class AutoPreserve {

    boolean enabled = false;

    /**
     * @param enabled true para habilitar el feature AutoPreserve, de lo contrario false.
     */
    public void enabled(boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * Options related to formatting, whitespaces, etc.
     */
    public static class Options {

        private Options() {
        }

        boolean normalizeLineEndings = true;

        /**
         * @param normalize true si se deben normalizar los saltos de línea al comparar el contenido, de lo contrario false.
         * @return esta instancia de Options
         */
        public Options normalizeLineEndings(boolean normalize) {
            normalizeLineEndings = normalize;
            return this;
        }

        boolean ignoreCase = false;

        /**
         * @param ignore true si se deben ignorar las diferencias entre mayúsculas y minúsculas, de lo contrario false.
         * @return esta instancia de Options
         */
        public Options ignoreCase(boolean ignore) {
            ignoreCase = ignore;
            return this;
        }

        boolean ignoreLeadingAndTrailingWhitespace = false;

        /**
         * @param ignore true si se deben ignorar los espacios en blanco al principio y al final de las líneas, de lo contrario false.
         * @return esta instancia de Options
         */
        public Options ignoreLeadingAndTrailingWhitespace(boolean ignore) {
            ignoreLeadingAndTrailingWhitespace = ignore;
            return this;
        }

        boolean ignoreInnerWhitespace = false;

        /**
         * @param ignore true si se deben ignorar los espacios en blanco internos (entre palabras o caracteres), de lo contrario false.
         * @return esta instancia de Options
         */
        public Options ignoreInnerWhitespace(boolean ignore) {
            ignoreInnerWhitespace = ignore;
            return this;
        }

        boolean ignoreBlankLines = false;

        /**
         * @param ignore true si se deben ignorar las líneas en blanco durante la comparación, de lo contrario false.
         * @return esta instancia de Options
         */
        public Options ignoreBlankLines(boolean ignore) {
            ignoreBlankLines = ignore;
            return this;
        }

    }

    public final Options globalOptions = new Options();

    private final Map<String, Options> fileTypeOptions = new HashMap<>();

    Options getOptions(String fileType) {
        String key = mapKey(fileType);
        return key == null ? globalOptions : fileTypeOptions.getOrDefault(key, globalOptions);
    }

    public Options addFileTypeOptions(String fileType) {
        String key = mapKey(fileType);
        if (key == null) {
            throw new IllegalArgumentException("file type is missing or invalid");
        }
        Options options = new Options();
        fileTypeOptions.put(key, options);
        return options;
    }

    private String mapKey(String fileType) {
        return missingOrInvalid(fileType) ? null : fileType.toLowerCase();
    }

    private static final Pattern file_type_pattern = Pattern.compile("^[a-zA-Z0-9]+$");

    private boolean missingOrInvalid(String fileType) {
        return fileType == null || !file_type_pattern.matcher(fileType).matches();
    }

}
