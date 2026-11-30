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
package meta.proyecto.comun.en;

import adalid.core.*;
import meta.entidad.comun.operacion.rutinas.EjecucionPasoRutina;
import meta.entidad.comun.operacion.rutinas.EjecucionRutinaUsuario;
import meta.entidad.comun.operacion.rutinas.EjecucionVariableRutina;
import meta.paquete.comun.PaqueteConsultaControlRutinas2;
import meta.paquete.comun.PaqueteProcesamientoControlRutinas2;
import meta.paquete.comun.PaqueteRegistroControlRutinas2;

/**
 * @author Jorge Campins
 */
public class RoutineExecution extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of RoutineExecution's attributes">
        setLocalizedLabel(ENGLISH, "User Routines");
        setLocalizedLabel(SPANISH, "Rutinas de Usuario");
        setLocalizedShortDescription(ENGLISH, "User Routines Execution Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Ejecución de Rutinas de Usuario");
        setLocalizedDescription(ENGLISH, "User Routines Execution Module");
        setLocalizedDescription(SPANISH, "Módulo de Ejecución de Rutinas de Usuario");
        // </editor-fold>
    }

    protected EjecucionRutinaUsuario x010;

    protected EjecucionPasoRutina x01010;

    protected EjecucionVariableRutina x01020;

    protected PaqueteConsultaControlRutinas2 consulta2;

    protected PaqueteProcesamientoControlRutinas2 procesamiento2;

    protected PaqueteRegistroControlRutinas2 registro2;

}
