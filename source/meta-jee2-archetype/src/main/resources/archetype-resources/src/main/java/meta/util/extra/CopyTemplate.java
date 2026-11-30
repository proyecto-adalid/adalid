#set($dollar = '$')
#set($pound = '#')
#set($backslash = '\')
/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package ${package}.meta.util.extra;

import adalid.util.velocity.CopyVelocityTemplate;

/**
 * CopyTemplate copia plantillas Velocity de Adalid al directorio de plantillas personalizadas de este proyecto meta.
 * <p>
 * A diferencia de la mayoría de los generadores de código actualmente disponibles en el mercado, Adalid ha sido diseñado para permitirle construir
 * sus propios generadores, dándole total control sobre el proceso de generación y los documentos producidos. Además, también es posible personalizar
 * las plantillas utilizadas para generar la aplicación de manera individual para cada proyecto.
 * <p>
 * Adalid primero busca las plantillas en el subdirectorio {@code resources${backslash}velocity} del proyecto meta y luego en el subdirectorio
 * {@code source${backslash}development${backslash}resources${backslash}velocity} de Adalid. Por lo tanto, para personalizar una plantilla se debe copiar la plantilla que se desea
 * personalizar al proyecto meta para luego ajustarla según sea necesario.
 * <p>
 * Al copiar la plantilla, se debe conservar la estructura de directorios a partir de {@code source${backslash}development${backslash}resources${backslash}velocity}. Por ejemplo, para
 * personalizar una plantilla que se encuentra en {@code source${backslash}development${backslash}resources${backslash}velocity${backslash}templates${backslash}database${backslash}postgresql}, esta utilidad la
 * copiará al subdirectorio correspondiente en {@code resources${backslash}velocity${backslash}templates${backslash}database${backslash}postgresql} del proyecto meta.
 *
 * @author ADALID meta-jee2-archetype, version 7.0.0
 */
public class CopyTemplate extends CopyVelocityTemplate {

    public static void main(String[] args) {
        copy();
    }

}
