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
package adalid.core.interfaces;

import adalid.commons.interfaces.*;

/**
 * @author Jorge Campins
 */
public interface BundleProgrammer extends Programmer {

    String getKeyString(Artifact artifact);

    String getKeyString(String string);

    String getValueString(String string);

    String getValueString(String string, boolean accentuate, boolean ion);

    String getSqlSchemaQualifiedKey(PersistentEntity entity);

    String getSqlSchemaQualifiedShortKey(PersistentEntity entity);

    String getSqlSchemaUnqualifiedShortKey(PersistentEntity entity);

}
