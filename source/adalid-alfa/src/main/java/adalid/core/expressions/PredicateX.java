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
package adalid.core.expressions;

import adalid.core.Primitive;
import adalid.core.enums.Checkpoint;
import adalid.core.enums.OrderedPairOp;
import adalid.core.interfaces.Entity;

/**
 * @author Jorge Campins
 */
public class PredicateX extends BooleanOrderedPairX {

    PredicateX(Entity x, String y) {
        super(x, OrderedPairOp.EVALUATE_PREDICATE, y);
    }

    PredicateX(Primitive x, String y) {
        super(x, OrderedPairOp.EVALUATE_PREDICATE, y);
    }

    @Override
    public Checkpoint getCheckpoint() {
        return Checkpoint.USER_INTERFACE;
    }

}
