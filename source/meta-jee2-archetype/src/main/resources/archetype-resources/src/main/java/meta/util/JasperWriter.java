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
 * JasperWriter genera clases meta-java de clases de informe Jasper (JasperReportClass) a partir de las definiciones almacenadas en una base de datos.
 * <p>
 * JasperWriter es una helper class que utiliza la clase {@link adalid.util.sql.etc.JasperWriter}, la cual a su vez utiliza la plataforma meta-java-jasper para
 * generar código meta-java de clases de informe Jasper a partir de las tablas de configuración de informes Jasper de la base de datos
 * (clase_informe_jasper, dato_informe_jasper, expresion_informe_jasper y funcion).
 * <p>
 * El constructor requiere los siguientes argumentos: manejador (dbms), servidor (host), puerto (port), usuario (user), contraseña (password), base de
 * datos (database) y esquema (schema). Al ejecutarse, presenta un diálogo interactivo para seleccionar una o más clases de informe Jasper. Para
 * ejecutar JasperWriter, utilice el IDE para especificar los argumentos del programa o agregue una propiedad al archivo private.properties o al
 * archivo bootstrapping.properties. En el último caso, los argumentos deben escribirse como una lista de valores separada por comas en el valor de la
 * propiedad; por ejemplo:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>${package}.meta.util.JasperWriter.args=postgresql, localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>${package}.meta.util.JasperWriter.args=oracle, localhost, 1521, ${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '').toUpperCase()}AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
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
 * <li>adalid.util.sql.etc.JasperWriter.postgresql.args=localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>adalid.util.sql.etc.JasperWriter.oracle.args=localhost, 1521, ${artifactId.toLowerCase().replaceAll('^\Qmeta\E[\_\-\.]+', '').replaceAll('[\_\-\.]+\Qmeta\E$', '').replaceAll('[^a-z0-9]', '').toUpperCase()}AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * En este caso, se le pedirá que elija el manejador en tiempo de ejecución para determinar la lista de argumentos a utilizar.
 * <p>
 * Las meta-clases se generan en el paquete meta.jasper, el cual se almacena en el subdirectorio definido por la propiedad metajava.path del archivo
 * bootstrapping.properties, y cuyo valor predeterminado es src/test/java. Consulte el Manual de Referencia para obtener más información acerca del
 * archivo bootstrapping.properties.
 * <p>
 * Los fragmentos HTML de las expresiones se generan en el subdirectorio html/meta/jasper/NombreClaseInforme, donde NombreClaseInforme corresponde al
 * nombre simple de la meta-clase generada, en el subdirectorio resources que corresponde al subdirectorio java definido por la propiedad
 * metajava.path del archivo bootstrapping.properties; por lo tanto, su valor predeterminado es
 * src/test/resources/html/meta/jasper/NombreClaseInforme.
 *
 * @author ADALID meta-jee2-archetype, version 7.0.0
 */
@RunnableClass
public class JasperWriter extends adalid.util.sql.jee2.JasperWriter {

    public static void main(String[] args) {
        String[] arguments = args != null && args.length > 0 ? args : getArguments(JasperWriter.class);
        write(arguments);
    }

}
