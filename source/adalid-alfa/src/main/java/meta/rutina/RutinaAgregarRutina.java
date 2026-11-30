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
package meta.rutina;

import adalid.core.enums.*;
import adalid.core.routines.*;
import meta.entidad.comun.configuracion.rutinas.PasoRutina;
import meta.entidad.comun.configuracion.rutinas.RutinaUsuario;

/**
 * @author Jorge Campins
 */
public class RutinaAgregarRutina extends UserRoutine {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setName("agregar rutina");
        setDescriptionName("@routine");
    }

    UserRoutineVariable rutina, primerPaso, segundoPaso, pasoAdicional;

    @Override
    protected void settleVariables() {
        super.settleVariables();
        rutina = addVariable(RutinaUsuario.class, "rutina");
        primerPaso = addVariable(PasoRutina.class, "primer paso");
        segundoPaso = addVariable(PasoRutina.class, "segundo paso");
        pasoAdicional = addVariable(PasoRutina.class, "paso adicional");
    }

    @Override
    protected void settleSteps() {
        super.settleSteps();
        addStep(RutinaUsuario.class)
            .setName("agregar rutina")
            .setDescription("""
                            registrar los datos básicos de la nueva rutina de usuario (código, nombre, descripción y grupo); \
                            la rutina se crea en condición inactiva para permitir la configuración de sus pasos y variables \
                            """)
            .setOperationType(BasicDatabaseOperationType.INSERT)
            .setOutput(rutina)
            .setReturnUponCommit(true)
            .setMandatory(true);
        addStep(RutinaUsuario.class)
            .setName("corregir rutina")
            .setDescription("revisar la rutina previamente registrada y corregirla, en caso de que sea necesario")
            .setOperationType(BasicDatabaseOperationType.UPDATE)
            .setInput(rutina)
            .setReturnUponCommit(true)
            .setMandatory(false);
        addStep(PasoRutina.class)
            .setName("agregar el primer paso")
            .setDescription("""
                            definir el paso inicial de la rutina, asociando la página y la función de inicio; \
                            el primer paso no debe tener variable de entrada, pero puede definir una variable de salida para los pasos siguientes \
                            """)
            .setOperationType(BasicDatabaseOperationType.INSERT)
            .setMasterClass(RutinaUsuario.class)
            .setInput(rutina)
            .setOutput(primerPaso)
            .setReturnUponCommit(true)
            .setMandatory(true);
        addStep(PasoRutina.class)
            .setName("agregar el segundo paso")
            .setDescription("definir el segundo paso; dos pasos es la cantidad mínima requerida para poder activar la rutina")
            .setOperationType(BasicDatabaseOperationType.INSERT)
            .setMasterClass(RutinaUsuario.class)
            .setInput(rutina)
            .setOutput(segundoPaso)
            .setReturnUponCommit(true)
            .setMandatory(true);
        addStep(PasoRutina.class)
            .setName("corregir y/o agregar mas pasos")
            .setDescription("""
                            revisar los pasos previamente registrados y corregirlos, en caso de que sea necesario; \
                            también se pueden agregar pasos adicionales \
                            """)
            .setOperationType(BasicDatabaseOperationType.SELECT)
            .setDisplayType(StepDisplayType.WRITING_TABLE)
            .setMasterClass(RutinaUsuario.class)
            .setInput(rutina)
            .setOutput(pasoAdicional)
            .setMandatory(false);
        addStep(RutinaUsuario.class)
            .setName("activar la rutina")
            .setProcessOperationClass(RutinaUsuario.Activar.class)
            .setInput(rutina)
            .setMandatory(false);
    }

}
