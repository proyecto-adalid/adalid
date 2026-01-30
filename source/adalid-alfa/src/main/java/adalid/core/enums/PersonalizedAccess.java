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

/**
 * @author Jorge Campins
 */
public enum PersonalizedAccess {

    UNSPECIFIED,
    /**
     * El acceso personalizado es opcional, si la operación es personalizable.
     */
    ALLOWED,
    /**
     * El acceso personalizado está prohibido, incluso si la operación es personalizable.
     */
    DISALLOWED,
    /**
     * El acceso personalizado es obligatorio, si la operación es personalizable.
     */
    REQUIRED

}
