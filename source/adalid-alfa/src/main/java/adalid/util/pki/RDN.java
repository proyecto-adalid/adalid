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

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/**
 * @author Jorge Campins
 */
public enum RDN {

    // RDNs estándar X.500/X.509
    COMMON_NAME("CN", "CN", "2.5.4.3"),
    ORGANIZATIONAL_UNIT("OU", "OU", "2.5.4.11"),
    ORGANIZATION("O", "O", "2.5.4.10"),
    LOCALITY("L", "L", "2.5.4.7"),
    STATE_OR_PROVINCE("ST", "ST", "2.5.4.8"),
    COUNTRY("C", "C", "2.5.4.6"),
    // RDNs adicionales reconocidos por Java
    DOMAIN_COMPONENT("DC", "DC", "0.9.2342.19200300.100.1.25"),
    STREET_ADDRESS("STREET", "STREET", "2.5.4.9"),
    USER_ID("UID", "UID", "0.9.2342.19200300.100.1.1"),
    // Otros RDNs no estándar
    EMAIL_ADDRESS("1.2.840.113549.1.9.1", "EMAILADDRESS", "1.2.840.113549.1.9.1"),
    SERIAL_NUMBER("2.5.4.5", "SERIALNUMBER", "2.5.4.5"),
    TITLE("2.5.4.12", "T", "2.5.4.12"),
    GIVEN_NAME("2.5.4.42", "GIVENNAME", "2.5.4.42"),
    SURNAME("2.5.4.4", "SURNAME", "2.5.4.4"),
    POSTAL_CODE("2.5.4.17", "OID.2.5.4.17", "2.5.4.17"),
    DN_QUALIFIER("2.5.4.46", "DNQ", "2.5.4.46");

    private static final Map<String, RDN> RDNMap = newMap();

    private static Map<String, RDN> newMap() {
        TreeMap<String, RDN> map = new TreeMap<>();
        for (RDN rdn : RDN.values()) {
            map.put(rdn.getType(), rdn);
            map.put(rdn.getKeyword(), rdn);
            map.put(rdn.getOid(), rdn);
        }
        return Collections.unmodifiableSortedMap(map);
    }

    public static RDN get(String type) {
        return type == null || type.isBlank() ? null : RDNMap.get(type.trim().toUpperCase());
    }

    private final String type, keyword, oid;

    private RDN(String type, String keyword, String oid) {
        this.type = type;
        this.keyword = keyword;
        this.oid = oid;
    }

    public String getType() {
        return type;
    }

    public String getKeyword() {
        return keyword;
    }

    public String getOid() {
        return oid;
    }

}
