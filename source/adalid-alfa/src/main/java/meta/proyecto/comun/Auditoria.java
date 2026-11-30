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
import meta.entidad.comun.auditoria.ArchivoAdjunto;
import meta.entidad.comun.auditoria.RastroFuncion;
import meta.entidad.comun.auditoria.RastroFuncionPar;
import meta.entidad.comun.auditoria.RastroInforme;
import meta.entidad.comun.auditoria.RastroProceso;
import meta.entidad.comun.auditoria.RastroProcesoNativo;
import meta.entidad.comun.auditoria.TipoRastroAuditoria;
import meta.entidad.comun.configuracion.basica.GrupoProceso;
import meta.paquete.comun.PaqueteConsultaAuditoria;
import meta.paquete.comun.PaqueteProcesamientoAuditoria;

/**
 * @author Jorge Campins
 */
public class Auditoria extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of Auditoria's attributes">
        setLocalizedLabel(ENGLISH, "Audit");
        setLocalizedLabel(SPANISH, "Auditoría");
        /* until 10/11/2026
        setLocalizedShortDescription(ENGLISH, "Audit Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Auditoría");
        /**/
        setLocalizedShortDescription(ENGLISH, """
                                              The Audit module maintains a centralized historical record of the execution of all application \
                                              functions, processes, and reports, as well as uploaded files, with access personalized and \
                                              segmented by performing user and supervision. \
                                              """);
        setLocalizedShortDescription(SPANISH, """
                                              El módulo de Auditoría mantiene un registro histórico centralizado de la ejecución de todas las \
                                              funciones, procesos e informes de la aplicación y de los archivos cargados al servidor, con acceso \
                                              personalizado y segmentado por ejecutante y supervisión. \
                                              """);
        /* until 10/11/2026
        setLocalizedDescription(ENGLISH, meta.proyecto.comun.help.en.Auditoria.getHelpText());
        setLocalizedDescription(SPANISH, meta.proyecto.comun.help.es.Auditoria.getHelpText());
        /**/
        setLocalizedDescription(ENGLISH, ResourceReader.readHtml("meta/proyecto/comun/help/en/Auditoria", this));
        setLocalizedDescription(SPANISH, ResourceReader.readHtml("meta/proyecto/comun/help/es/Auditoria", this));
        /**/
        // </editor-fold>
    }

    protected ArchivoAdjunto ArchivoAdjunto;

    protected RastroFuncion RastroFuncion;

    protected RastroFuncionPar RastroFuncionPar;

    protected RastroInforme RastroInforme;

    protected RastroProceso RastroProceso;

    protected RastroProcesoNativo RastroProcesoNativo;

    protected TipoRastroAuditoria TipoRastroAuditoria;

    protected GrupoProceso GrupoProceso;

    protected PaqueteConsultaAuditoria consulta;

    protected PaqueteProcesamientoAuditoria procesamiento;

}
