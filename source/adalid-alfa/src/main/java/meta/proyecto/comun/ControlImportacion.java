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
import meta.entidad.comun.operacion.importacion.ArchivoImportado;
import meta.entidad.comun.operacion.importacion.CodigoCaracteres;
import meta.entidad.comun.operacion.importacion.FormatoArchivoImportado;
import meta.entidad.comun.operacion.importacion.LineaArchivoImportado;
import meta.entidad.comun.operacion.importacion.TipoArchivoImportado;
import meta.paquete.comun.PaqueteConsultaImportacion;

/**
 * @author Jorge Campins
 */
public class ControlImportacion extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of ControlImportacion's attributes">
        setLocalizedLabel(ENGLISH, "File Import");
        setLocalizedLabel(SPANISH, "Importación de Archivos");
        /* until 10/11/2026
        setLocalizedShortDescription(ENGLISH, "File Import Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Importación de Archivos");
        /**/
        setLocalizedShortDescription(ENGLISH, """
                                              The File Import module provides auditing, traceability, and statistical summaries for all bulk data \
                                              loading operations executed in the system (CSV, JSON, GeoJSON, and ZIP formats), allowing users to \
                                              monitor execution status and inspect line- or node-level errors and warnings. \
                                              """);
        setLocalizedShortDescription(SPANISH, """
                                              El módulo de Importación de Archivos proporciona auditoría, trazabilidad y balance estadístico de \
                                              todas las operaciones de carga masiva de datos ejecutadas en el sistema (formatos CSV, JSON, GeoJSON \
                                              y ZIP), permitiendo consultar la condición final de cada archivo e inspeccionar los errores o \
                                              advertencias de líneas y nodos individuales. \
                                              """);
        /* until 10/11/2026
        setLocalizedDescription(ENGLISH, "File Import Module");
        setLocalizedDescription(SPANISH, "Módulo de Importación de Archivos");
        /**/
        setLocalizedDescription(ENGLISH, ResourceReader.readHtml("meta/proyecto/comun/help/en/ControlImportacion", this));
        setLocalizedDescription(SPANISH, ResourceReader.readHtml("meta/proyecto/comun/help/es/ControlImportacion", this));
        /**/
        // </editor-fold>
    }

    protected ArchivoImportado ArchivoImportado;

    protected CodigoCaracteres CodigoCaracteres;

    protected LineaArchivoImportado LineaArchivoImportado;

    protected TipoArchivoImportado TipoArchivoImportado;

    protected FormatoArchivoImportado FormatoArchivoImportado;

    protected PaqueteConsultaImportacion consulta;

}
