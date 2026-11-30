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

import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class LoremIpsum {

    /**
     * The standard Lorem Ipsum passage, used since the 1500s
     */
    private static final String S1 = ""
        + "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. "
        + "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. "
        + "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. "
        + "Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum."
        + "";

    /**
     * Section 1.10.32 of "de Finibus Bonorum et Malorum", written by Cicero in 45 BC
     */
    private static final String S2 = ""
        + "Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, "
        + "eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. "
        + "Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, "
        + "sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt. "
        + "Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet, consectetur, adipisci velit, "
        + "sed quia non numquam eius modi tempora incidunt ut labore et dolore magnam aliquam quaerat voluptatem. "
        + "Ut enim ad minima veniam, quis nostrum exercitationem ullam corporis suscipit laboriosam, nisi ut aliquid ex ea commodi consequatur? "
        + "Quis autem vel eum iure reprehenderit qui in ea voluptate velit esse quam nihil molestiae consequatur, "
        + "vel illum qui dolorem eum fugiat quo voluptas nulla pariatur?"
        + "";

    /**
     * Section 1.10.33 of "de Finibus Bonorum et Malorum", written by Cicero in 45 BC
     */
    private static final String S3 = ""
        + "At vero eos et accusamus et iusto odio dignissimos ducimus qui blanditiis praesentium voluptatum deleniti atque corrupti quos dolores et "
        + "quas molestias excepturi sint occaecati cupiditate non provident, similique sunt in culpa qui officia deserunt mollitia animi, "
        + "id est laborum et dolorum fuga. "
        + "Et harum quidem rerum facilis est et expedita distinctio. "
        + "Nam libero tempore, cum soluta nobis est eligendi optio cumque nihil impedit quo minus id quod maxime placeat facere possimus, "
        + "omnis voluptas assumenda est, omnis dolor repellendus. "
        + "Temporibus autem quibusdam et aut officiis debitis aut rerum necessitatibus saepe eveniet ut et voluptates repudiandae sint et molestiae "
        + "non recusandae. "
        + "Itaque earum rerum hic tenetur a sapiente delectus, "
        + "ut aut reiciendis voluptatibus maiores alias consequatur aut perferendis doloribus asperiores repellat."
        + "";

    private static final String[] SX = sx();

    private static final int[] LX = lx();

    private static String[] sx() {
        String[] split = StringUtils.split(S1, ".,");
        String[] array = new String[split.length + 4];
        String string = "";
        String substring, separator;
        int i;
        for (i = 0; i < split.length; i++) {
            substring = split[i].trim();
            separator = i == 0 ? "" : Character.isUpperCase(substring.charAt(0)) ? ". " : ", ";
            string += separator + substring;
            array[i] = string + ".";
        }
        array[i++] = S2;
        array[i++] = S1 + " " + S2;
        array[i++] = S2 + " " + S3;
        array[i++] = S1 + " " + S2 + " " + S3;
        return array;
    }

    private static int[] lx() {
        int[] array = new int[SX.length];
        for (int i = 0; i < array.length; i++) {
            array[i] = SX[i].length();
        }
        return array;
    }

    /**
     * Returns the full Lorem Ipsum text comprising the standard passage along with sections 1.10.32 and 1.10.33 of Cicero's "de Finibus Bonorum et
     * Malorum".
     *
     * @return the complete Lorem Ipsum text
     */
    public static String getString() {
        return SX[LX.length - 1];
    }

    /**
     * Returns a Lorem Ipsum text segment whose character length does not exceed n.
     * <p>
     * The resulting text is selected based on n:
     * <ul>
     * <li>If n is less or equal to 0, returns null.</li>
     * <li>If n is less than the length of the first clause ("Lorem ipsum dolor sit amet.", 27 characters), returns the beginning of that clause
     * truncated at the last full word boundary that fits within n characters.</li>
     * <li>If n is greater than or equal to the first clause, searches the precomputed blocks (incremental clauses of the standard passage, followed
     * by sections 1.10.32 and 1.10.33 combinations) and returns the longest block whose length is less than or equal to n. If n equals or exceeds the
     * total length of all combined sections, the full text is returned.</li>
     * </ul>
     *
     * @param n the maximum character length threshold
     * @return a Lorem Ipsum string fitting within n characters, or null if n &lt;= 0
     */
    public static String getString(int n) {
        if (n > 0) {
            int m = LX[0];
            if (n > m) {
                for (int i = LX.length - 1; i >= 0; i--) {
                    if (n >= LX[i]) {
                        return SX[i];
                    }
                }
            } else if (n < m) {
                String s = SX[0].substring(0, n + 1);
                return s.endsWith(" ") ? s.trim() : StringUtils.substringBeforeLast(SX[0].substring(0, n), " ");
            } else {
                return SX[0];
            }
        }
        return null;
    }

}
