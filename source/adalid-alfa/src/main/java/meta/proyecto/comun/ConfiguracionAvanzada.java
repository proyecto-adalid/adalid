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
import meta.entidad.comun.configuracion.jasper.ClaseInformeJasper;
import meta.entidad.comun.configuracion.jasper.DatoInformeJasper;
import meta.entidad.comun.configuracion.jasper.ExpresionInformeJasper;
import meta.entidad.comun.configuracion.rutinas.PasoRutina;
import meta.entidad.comun.configuracion.rutinas.RutinaAplicacion;
import meta.entidad.comun.configuracion.rutinas.RutinaUsuario;
import meta.entidad.comun.configuracion.rutinas.VariableRutina;
import meta.paquete.comun.PaqueteConsultaControlRutinas1;
import meta.paquete.comun.PaqueteConsultaJasper;
import meta.paquete.comun.PaqueteProcesamientoControlRutinas1;
import meta.paquete.comun.PaqueteRegistroControlRutinas1;
import meta.paquete.comun.PaqueteRegistroJasper;
import meta.rutina.RutinaAgregarRutina;

/**
 * @author Jorge Campins
 */
public class ConfiguracionAvanzada extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of ConfiguracionAvanzada's attributes">
        setLocalizedLabel(ENGLISH, "Advanced Settings");
        setLocalizedLabel(SPANISH, "Configuración Avanzada");
        /* until 10/11/2026
        setLocalizedShortDescription(ENGLISH, "Advanced Settings Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Configuración Avanzada");
        /**/
        setLocalizedShortDescription(ENGLISH, """
                                              The Advanced Settings module allows customizing system behavior by defining calculated data fields \
                                              and dynamic texts for JasperReports, and configuring guided workflows composed of sequences of \
                                              operational steps and exchange variables. \
                                              """);
        setLocalizedShortDescription(SPANISH, """
                                              El módulo de Configuración Avanzada permite personalizar el comportamiento del sistema mediante la \
                                              definición de datos calculados y textos dinámicos para los informes JasperReports, y la \
                                              configuración de flujos guiados de trabajo compuestos por secuencias de pasos operativos y variables \
                                              de intercambio. \
                                              """);
        /* until 10/11/2026
        setLocalizedDescription(ENGLISH, "Advanced Settings Module");
        setLocalizedDescription(SPANISH, "Módulo de Configuración Avanzada");
        /**/
        setLocalizedDescription(ENGLISH, ResourceReader.readHtml("meta/proyecto/comun/help/en/ConfiguracionAvanzada", this));
        setLocalizedDescription(SPANISH, ResourceReader.readHtml("meta/proyecto/comun/help/es/ConfiguracionAvanzada", this));
        /**/
        // </editor-fold>
    }

    protected ClaseInformeJasper y01;

    protected DatoInformeJasper y0101;

    protected ExpresionInformeJasper y0102;

    protected RutinaUsuario y02;

    protected PasoRutina y0201;

    protected VariableRutina y0202;

    protected RutinaAplicacion y0203;

    protected PaqueteConsultaJasper consultaJasper;

    protected PaqueteRegistroJasper registroJasper;

    protected PaqueteConsultaControlRutinas1 consultaRutinas;

    protected PaqueteProcesamientoControlRutinas1 procesamientoRutinas;

    protected PaqueteRegistroControlRutinas1 registroRutinas;

    protected RutinaAgregarRutina RutinaAgregarRutina;

}
