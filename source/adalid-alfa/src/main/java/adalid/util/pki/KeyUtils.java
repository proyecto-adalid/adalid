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

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class KeyUtils {

    static final Gson GSON = new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create();

    private static long lastSerialNumber = 100_000L * System.currentTimeMillis();

    public static long getNextSerialNumber() {
        return lastSerialNumber++;
    }

    public static String pad(String label) {
        return StringUtils.rightPad(label, 30, '.') + ": ";
    }

    public static String getString(Throwable throwable) {
        return throwable == null ? "null throwable" : getString(throwable, throwable.toString());
    }

    public static String getString(Throwable throwable, String bestSoFar) {
        if (throwable == null) {
            return bestSoFar;
        }
        String string = StringUtils.defaultIfBlank(throwable.getLocalizedMessage(), throwable.getMessage());
        String strong = StringUtils.isBlank(string) ? bestSoFar : throwable.getClass().getSimpleName() + ": " + string;
        return getString(throwable.getCause(), strong);
    }

}
