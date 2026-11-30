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
package meta.proyecto.comun;

import adalid.core.*;
import meta.entidad.comun.operacion.importacion.*;

/**
 * @author Jorge Campins
 */
public class EntidadesImportacion extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of EntidadesImportacion's attributes">
        setLocalizedLabel(ENGLISH, "File Import");
        setLocalizedLabel(SPANISH, "Importación de Archivos");
        setLocalizedShortDescription(ENGLISH, "File Import Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Importación de Archivos");
        setLocalizedDescription(ENGLISH, "File Import Module");
        setLocalizedDescription(SPANISH, "Módulo de Importación de Archivos");
        // </editor-fold>
    }

    protected ArchivoImportado ArchivoImportado;

    protected CodigoCaracteres CodigoCaracteres;

    protected LineaArchivoImportado LineaArchivoImportado;

    protected TipoArchivoImportado TipoArchivoImportado;

    protected FormatoArchivoImportado FormatoArchivoImportado;

}
