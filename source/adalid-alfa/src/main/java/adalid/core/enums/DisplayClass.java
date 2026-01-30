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
 *
 * @author Jorge Campins
 */
package adalid.core.enums;

import adalid.core.interfaces.Entity;

import static adalid.core.enums.DisplayFormat.CONSOLE;
import static adalid.core.enums.DisplayFormat.DETAIL;
import static adalid.core.enums.DisplayFormat.TABLE;
import static adalid.core.enums.DisplayFormat.TREE;
import static adalid.core.enums.DisplayMode.PROCESSING;
import static adalid.core.enums.DisplayMode.READING;
import static adalid.core.enums.DisplayMode.WRITING;

/**
 * El enum DisplayClass define las clases de página generables para cada entidad del proyecto. Los nombres de los elementos del enum son
 * intencionalmente crípticos para evitar identificadores muy largos. Cada valor codifica el formato, la modalidad y la presentación de la página:
 * <ul>
 * <li><b>Prefijo</b>: (formato)
 * <ul>
 * <li>{@code MDP} – Maestro/Detalle</li>
 * <li>{@code SEP} – Independiente</li>
 * </ul>
 * </li>
 * <li><b>Primer dígito</b> (modalidad):
 * <ul>
 * <li>{@code 1} – Consulta</li>
 * <li>{@code 2} – Registro</li>
 * <li>{@code 3} – Procesamiento</li>
 * </ul>
 * </li>
 * <li><b>Segundo dígito</b> (presentación):
 * <ul>
 * <li>{@code 1} – Tabular</li>
 * <li>{@code 2} – Forma</li>
 * <li>{@code 3} – Árbol</li>
 * <li>{@code 4} – Consola</li>
 * </ul>
 * </li>
 * </ul>
 */
public enum DisplayClass {

    UNSPECIFIED,
    /**
     * Asistente para la página de Consulta Maestro/Detalle con presentación Tabular
     */
    MDP11,
    /**
     * Asistente para la página de Consulta Maestro/Detalle con presentación Forma
     */
    MDP12,
    /**
     * Asistente para la página de Registro Maestro/Detalle con presentación Tabular
     */
    MDP21,
    /**
     * Asistente para la página de Registro Maestro/Detalle con presentación Forma
     */
    MDP22,
    /**
     * Asistente para la página de Consulta con presentación Tabular
     */
    SEP11,
    /**
     * Asistente para la página de Consulta con presentación Forma
     */
    SEP12,
    /**
     * Asistente para la página de Consulta con presentación Árbol
     */
    SEP13,
    /**
     * Asistente para la página de Registro con presentación Tabular
     */
    SEP21,
    /**
     * Asistente para la página de Registro con presentación Forma
     */
    SEP22,
    /**
     * Asistente para la página de Registro con presentación Árbol
     */
    SEP23,
    /**
     * Asistente para la Consola de Procesamiento
     */
    SEP34,
    /**
     * Todos
     */
    ALL;

    public static final DisplayClass[] FULL = {ALL};

    public static final DisplayClass[] NONE = {UNSPECIFIED};

    public static DisplayClass valueOf(Entity entity, Entity master, DisplayMode mode, DisplayFormat format) {
        return entity == null || mode == null || format == null ? UNSPECIFIED : master == null ? SEP(mode, format) : MDP(mode, format);
    }

    private static DisplayClass SEP(DisplayMode mode, DisplayFormat format) {
        return switch (mode) {
            case READING ->
                switch (format) {
                    case TABLE ->
                        SEP11;
                    case DETAIL ->
                        SEP12;
                    case TREE ->
                        SEP13;
                    default ->
                        UNSPECIFIED;
                };
            case WRITING ->
                switch (format) {
                    case TABLE ->
                        SEP21;
                    case DETAIL ->
                        SEP22;
                    case TREE ->
                        SEP23;
                    default ->
                        UNSPECIFIED;
                };
            case PROCESSING ->
                switch (format) {
                    case CONSOLE ->
                        SEP34;
                    default ->
                        UNSPECIFIED;
                };
            default ->
                UNSPECIFIED;
        };
    }

    private static DisplayClass MDP(DisplayMode mode, DisplayFormat format) {
        return switch (mode) {
            case READING ->
                switch (format) {
                    case TABLE ->
                        MDP11;
                    case DETAIL ->
                        MDP12;
                    default ->
                        UNSPECIFIED;
                };
            case WRITING ->
                switch (format) {
                    case TABLE ->
                        MDP21;
                    case DETAIL ->
                        MDP22;
                    default ->
                        UNSPECIFIED;
                };
            default ->
                UNSPECIFIED;
        };
    }

}
