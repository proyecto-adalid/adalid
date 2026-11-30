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

import meta.entidad.comun.operacion.importacion.ArchivoImportado;
import meta.entidad.comun.operacion.importacion.CodigoCaracteres;
import meta.entidad.comun.operacion.importacion.FormatoArchivoImportado;
import meta.entidad.comun.operacion.importacion.LineaArchivoImportado;
import meta.entidad.comun.operacion.importacion.TipoArchivoImportado;
import meta.paquete.comun.PaqueteConsultaImportacion;

/**
 * @author Jorge Campins
 */
public class AuditoriaImportacion extends Auditoria {

    protected ArchivoImportado ArchivoImportado;

    protected CodigoCaracteres CodigoCaracteres;

    protected LineaArchivoImportado LineaArchivoImportado;

    protected TipoArchivoImportado TipoArchivoImportado;

    protected FormatoArchivoImportado FormatoArchivoImportado;

    protected PaqueteConsultaImportacion consultaImportacion;

}
