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
public enum AutoComplete {

    UNSPECIFIED(true, true), OFF(true, true), ON(true, true),
    // Passwords & Security
    CURRENT_PASSWORD(true, false), NEW_PASSWORD(true, false), ONE_TIME_CODE(true, true),
    // Identity & Contact
    NAME(false, true), GIVEN_NAME(false, true), FAMILY_NAME(false, true), USERNAME(false, true), EMAIL(false, true), TEL(false, true),
    // Address
    ORGANIZATION(false, true), STREET_ADDRESS(false, true), POSTAL_CODE(false, true), COUNTRY(false, true);

    private final boolean forPassword;

    private final boolean forString;

    private AutoComplete(boolean forPassword, boolean forString) {
        this.forPassword = forPassword;
        this.forString = forString;
    }

    public boolean isForPassword() {
        return forPassword;
    }

    public boolean isForString() {
        return forString;
    }

    public String getAttributeValue() {
        String name = name();
        return this == UNSPECIFIED ? name : name.toLowerCase().replace('_', '-');
    }

}
