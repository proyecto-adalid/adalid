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

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class to compare text files for the auto-preserve feature.
 *
 * @author Jorge Campins
 */
public class TextFileComparator {

    private static final Logger logger = LogManager.getLogger(TextFileComparator.class);

    public static boolean equivalent(String filename, String newText, Charset charset, AutoPreserve autoPreserve) {
        if (StringUtils.isBlank(filename) || newText == null || charset == null || autoPreserve == null || !autoPreserve.enabled) {
            return false;
        }
        String extension = StringUtils.substringAfterLast(filename, ".");
        AutoPreserve.Options options = autoPreserve.getOptions(extension);
        if (options == null) {
            return false;
        }
        String oldText = read(filename, charset);
        if (oldText == null) {
            return false;
        }
        if (options.normalizeLineEndings) {
            oldText = oldText.replace("\r\n", "\n").replace("\r", "\n");
            newText = newText.replace("\r\n", "\n").replace("\r", "\n");
        }
        if (options.ignoreCase) {
            oldText = oldText.toLowerCase();
            newText = newText.toLowerCase();
        }
        if (options.ignoreLeadingAndTrailingWhitespace || options.ignoreInnerWhitespace || options.ignoreBlankLines) {
            oldText = normalizeWhitespace(oldText, options);
            newText = normalizeWhitespace(newText, options);
        }
        return oldText.equals(newText);
    }

    private static String read(String filename, Charset charset) {
        File file = new File(filename);
        if (file.isFile()) {
            try {
                return FileUtils.readFileToString(file, charset);
            } catch (IOException e) {
                logger.warn(filename + " could not be read using charset " + charset);
            }
        }
        return null;
    }

    private static String normalizeWhitespace(String text, AutoPreserve.Options options) {
        String[] lines = StringUtils.splitPreserveAllTokens(text, "\n");
        List<String> list = new ArrayList<>();
        for (String line : lines) {
            if (options.ignoreLeadingAndTrailingWhitespace) {
                line = line.trim();
            }
            if (options.ignoreBlankLines && StringUtils.isBlank(line)) {
                continue;
            }
            if (options.ignoreInnerWhitespace) {
                int first = -1;
                for (int i = 0; i < line.length(); i++) {
                    if (!Character.isWhitespace(line.charAt(i))) {
                        first = i;
                        break;
                    }
                }
                if (first != -1) {
                    int last = -1;
                    for (int i = line.length() - 1; i >= 0; i--) {
                        if (!Character.isWhitespace(line.charAt(i))) {
                            last = i;
                            break;
                        }
                    }
                    String leading = line.substring(0, first);
                    String trailing = line.substring(last + 1);
                    String inner = line.substring(first, last + 1);
                    inner = StringUtils.replace(inner, " ", "");
                    inner = StringUtils.replace(inner, "\t", "");
                    line = leading + inner + trailing;
                }
            }
            list.add(line);
        }
        return StringUtils.join(list, "\n");
    }

}
