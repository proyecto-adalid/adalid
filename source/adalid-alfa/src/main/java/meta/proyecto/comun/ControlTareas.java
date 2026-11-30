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
import meta.entidad.comun.operacion.basica.TareaUsuario;
import meta.entidad.comun.operacion.basica.TareaUsuarioCorreo;
import meta.entidad.comun.operacion.basica.TransicionTareaUsuario;

/**
 * @author Jorge Campins
 */
public class ControlTareas extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of ControlTareas's attributes">
        setLocalizedLabel(ENGLISH, "Task Control");
        setLocalizedLabel(SPANISH, "Control de Tareas");
        /* until 10/11/2026
        setLocalizedShortDescription(ENGLISH, "Task Control Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Control de Tareas");
        /**/
        setLocalizedShortDescription(ENGLISH, """
                                              The Task Control module manages pending activities that each user must perform, evaluating \
                                              constraints, states, and triggers to automatically notify responsible users when entities reach \
                                              specific states in their workflows. \
                                              """);
        setLocalizedShortDescription(SPANISH, """
                                              El módulo de Control de Tareas gestiona las actividades pendientes que cada usuario debe realizar, \
                                              evaluando restricciones, estados y disparadores para notificar automáticamente a los usuarios \
                                              responsables cuando las entidades alcanzan estados específicos en sus flujos de trabajo. \
                                              """);
        /* until 10/11/2026
        setLocalizedDescription(ENGLISH, meta.proyecto.comun.help.en.ControlTareas.getHelpText());
        setLocalizedDescription(SPANISH, meta.proyecto.comun.help.es.ControlTareas.getHelpText());
        /**/
        setLocalizedDescription(ENGLISH, ResourceReader.readHtml("meta/proyecto/comun/help/en/ControlTareas", this));
        setLocalizedDescription(SPANISH, ResourceReader.readHtml("meta/proyecto/comun/help/es/ControlTareas", this));
        /**/
        // </editor-fold>
    }

    protected TareaUsuario x010;

    protected TareaUsuarioCorreo x01010;

    protected TransicionTareaUsuario x01020;

}
