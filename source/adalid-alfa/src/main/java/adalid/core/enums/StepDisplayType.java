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
package adalid.core.enums;

import static adalid.core.enums.DisplayFormat.*;
import static adalid.core.enums.DisplayMode.*;

/**
 * @author Jorge Campins
 */
public enum StepDisplayType {

    READING_TABLE(READING, TABLE), WRITING_TABLE(WRITING, TABLE), WRITING_DETAIL(WRITING, DETAIL), PROCESSING_CONSOLE(PROCESSING, CONSOLE);

    private final DisplayMode mode;

    private final DisplayFormat format;

    private StepDisplayType(DisplayMode mode, DisplayFormat format) {
        this.mode = mode;
        this.format = format;
    }

    public DisplayMode getDisplayMode() {
        return mode;
    }

    public DisplayFormat getDisplayFormat() {
        return format;
    }

}
