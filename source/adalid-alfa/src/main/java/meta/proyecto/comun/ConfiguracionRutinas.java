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
import meta.entidad.comun.configuracion.rutinas.PasoRutina;
import meta.entidad.comun.configuracion.rutinas.RutinaAplicacion;
import meta.entidad.comun.configuracion.rutinas.RutinaUsuario;
import meta.entidad.comun.configuracion.rutinas.VariableRutina;
import meta.paquete.comun.PaqueteConsultaControlRutinas1;
import meta.paquete.comun.PaqueteProcesamientoControlRutinas1;
import meta.paquete.comun.PaqueteRegistroControlRutinas1;
import meta.rutina.RutinaAgregarRutina;

/**
 * @author Jorge Campins
 */
public class ConfiguracionRutinas extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of ControlRutinas's attributes">
        setLocalizedLabel(ENGLISH, "User Routines");
        setLocalizedLabel(SPANISH, "Rutinas de Usuario");
        setLocalizedShortDescription(ENGLISH, "User Routines Configuration Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Configuración de Rutinas de Usuario");
        setLocalizedDescription(ENGLISH, "User Routines Configuration Module");
        setLocalizedDescription(SPANISH, "Módulo de Configuración de Rutinas de Usuario");
        // </editor-fold>
    }

    protected RutinaUsuario y010;

    protected PasoRutina y01010;

    protected VariableRutina y01020;

    protected RutinaAplicacion y01030;

    protected PaqueteConsultaControlRutinas1 consulta1;

    protected PaqueteProcesamientoControlRutinas1 procesamiento1;

    protected PaqueteRegistroControlRutinas1 registro1;

    protected RutinaAgregarRutina RutinaAgregarRutina;

}
