#set($dollar = '$')
#set($pound = '#')
#set($backslash = '\')
/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package ${package}.meta.util.config;

import adalid.util.*;

/**
 * UpdateNetbeansConfig sirve para actualizar la versión de la plataforma Java (JDK) en los archivos nb-configuration.xml de NetBeans. Modifica la
 * propiedad netbeans.hint.jdkPlatform en el meta-proyecto actual y en los módulos de los proyectos generados según los alias especificados. Solicita
 * la versión del JDK al usuario mediante un input dialog y pide confirmación mediante un confirm dialog antes de aplicar los cambios.
 *
 * @author ADALID meta-jee2-archetype, version 7.0.0
 */
@RunnableClass(false)
public class UpdateNetbeansConfig extends adalid.util.meta.config.UpdateNetbeansConfig {

    /**
     * Punto de entrada de la utilidad para este meta-proyecto. Delega la ejecución a la clase base suministrando uno o mas alias (varargs),
     * permitiendo procesar y actualizar múltiples proyectos generados; si no se suministra ningún alias se utiliza el del último proyecto generado.
     *
     * @param args argumentos de línea de comandos (ignorados)
     */
    public static void main(String[] args) {
        updateJDKPlatform(/*"${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '')}ap101", "${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '')}ap102", "${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '')}ap111", "${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '')}ap112"*/);
    }

}
