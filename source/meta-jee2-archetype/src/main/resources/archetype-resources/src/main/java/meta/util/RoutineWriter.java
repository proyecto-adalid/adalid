#set($dollar = '$')
#set($pound = '#')
#set($backslash = '\')
/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package ${package}.meta.util;

import adalid.util.*;

/**
 * RoutineWriter genera clases meta-java de rutinas de usuario (UserRoutine) a partir de las definiciones almacenadas en una base de datos.
 * <p>
 * RoutineWriter es una helper class que utiliza la clase {@link adalid.util.sql.etc.RoutineWriter}, la cual a su vez utiliza la plataforma meta-java-routine para
 * generar código meta-java de rutinas de usuario a partir de las tablas de configuración de rutinas de la base de datos (rutina_usuario, paso_rutina,
 * variable_rutina y sus tablas de catálogo asociadas).
 * <p>
 * El constructor requiere los siguientes argumentos: manejador (dbms), servidor (host), puerto (port), usuario (user), contraseña (password), base de
 * datos (database) y esquema (schema). Al ejecutarse, si existen múltiples rutinas en la base de datos, presenta un diálogo interactivo para
 * seleccionar una rutina específica o "(all routines)". Para ejecutar RoutineWriter, utilice el IDE para especificar los argumentos del programa o
 * agregue una propiedad al archivo private.properties o al archivo bootstrapping.properties. En el último caso, los argumentos deben escribirse como
 * una lista de valores separada por comas en el valor de la propiedad; por ejemplo:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>${package}.meta.util.RoutineWriter.args=postgresql, localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>${package}.meta.util.RoutineWriter.args=oracle, localhost, 1521, ${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '').toUpperCase()}AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * ADVERTENCIA: para conectarse a una base de datos Oracle es necesario agregar el correspondiente driver a las dependencias del proyecto. Revise los
 * comentarios generados en el archivo pom.xml.
 * <p>
 * Alternativamente, si se utiliza más de un manejador de base de datos con frecuencia, podría escribir una propiedad para cada manejador, de la
 * siguiente manera:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>adalid.util.sql.etc.RoutineWriter.postgresql.args=localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>adalid.util.sql.etc.RoutineWriter.oracle.args=localhost, 1521, ${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '').toUpperCase()}AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * En este caso, se le pedirá que elija el manejador en tiempo de ejecución para determinar la lista de argumentos a utilizar.
 * <p>
 * Las meta-clases se generan en el paquete meta.rutina, el cual se almacena en el subdirectorio definido por la propiedad metajava.path del archivo
 * bootstrapping.properties, y cuyo valor predeterminado es src/test/java. Consulte el Manual de Referencia para obtener más información acerca del
 * archivo bootstrapping.properties.
 * <p>
 * Los fragmentos HTML se generan en el subdirectorio html/meta/rutina/NombreClaseRutina, donde NombreClaseRutina corresponde al nombre simple de la
 * meta-clase generada, en el subdirectorio resources que corresponde al subdirectorio java definido por la propiedad metajava.path del archivo
 * bootstrapping.properties; por lo tanto, su valor predeterminado es src/test/resources/html/meta/rutina/NombreClaseRutina.
 *
 * @author ADALID meta-jee2-archetype, version 7.0.0
 */
@RunnableClass
public class RoutineWriter extends adalid.util.sql.jee2.RoutineWriter {

    public static void main(String[] args) {
        String[] arguments = args != null && args.length > 0 ? args : getArguments(RoutineWriter.class);
        write(arguments);
    }

}
