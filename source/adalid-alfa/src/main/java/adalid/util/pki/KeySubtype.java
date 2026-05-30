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

/**
 * @author Jorge Campins
 */
public enum KeySubtype {

    APPLICATION("Application Certificate", "Certificado de Aplicaciones"),
    DEVICE("Device Certificate", "Certificado de Dispositivo"),
    PERSONAL("Personal Certificate", "Certificado Personal"),
    SERVER("Server Certificate", "Certificado de Servidor");

    private KeySubtype(String description, String descripcion) {
        this.description = description;
        this.descripcion = descripcion;
    }

    private final String description;

    public String getDescription() {
        return description;
    }

    private final String descripcion;

    public String getDescripcion() {
        return descripcion;
    }

}
