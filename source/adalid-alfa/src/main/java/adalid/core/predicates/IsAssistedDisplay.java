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
package adalid.core.predicates;

import adalid.core.*;
import adalid.core.enums.DisplayClass;
import adalid.core.interfaces.Entity;
import org.apache.commons.collections.Predicate;
import org.apache.commons.lang.ArrayUtils;

/**
 * @author Jorge Campins
 */
public class IsAssistedDisplay implements Predicate {

    @Override
    public boolean evaluate(Object object) {
        if (object instanceof Display display) {
            Entity entity = display.getEntity();
            if (entity != null) {
                DisplayClass[] assistants = entity.getDisplayAssistants();
                if (assistants != null) {
                    return ArrayUtils.contains(assistants, display.getDisplayClass())
                        || ArrayUtils.contains(assistants, DisplayClass.ALL);
                }
            }
        }
        return false;
    }

}
