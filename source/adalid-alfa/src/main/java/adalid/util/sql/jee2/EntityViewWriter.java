/*
 * Copyright 2017-2026 Jorge Campins y David Uzcategui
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
package adalid.util.sql.jee2;

import adalid.util.*;

/**
 * EntityViewWriter genera clases meta-java de vistas de consulta e informes (View) a partir de las definiciones almacenadas en una base de datos.
 * <p>
 * EntityViewWriter es una helper class que utiliza la clase {@link adalid.util.sql.etc.EntityViewWriter}, la cual a su vez utiliza la plataforma
 * meta-java-view para generar extensiones de entidades con código meta-java de vistas a partir de las tablas de vistas de la base de datos
 * (vista_funcion, vista_funcion_col y sus tablas de catálogo asociadas).
 * <p>
 * El constructor de {@link adalid.util.sql.etc.EntityViewWriter} requiere los siguientes argumentos: manejador (dbms), servidor (host), puerto (port),
 * usuario (user), contraseña (password), base de datos (database) y esquema (schema). Al ejecutarse, presenta un diálogo interactivo para seleccionar
 * una o más vistas. Para ejecutar EntityViewWriter, utilice el IDE para especificar los argumentos del programa o agregue una propiedad al archivo
 * private.properties o al archivo bootstrapping.properties. En el último caso, los argumentos deben escribirse como una lista de valores separada por
 * comas en el valor de la propiedad; por ejemplo:
 * <ul>
 * <li>Para conectarse a PostgreSQL y generar a partir del esquema public de la base de datos zxcvbnm:
 * <ul>
 * <li>meta.util.EntityViewWriter.args=postgresql, localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>meta.util.EntityViewWriter.args=oracle, localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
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
 * <li>adalid.util.sql.etc.EntityViewWriter.postgresql.args=localhost, 5432, postgres, postgres, zxcvbnm, public
 * </ul>
 * <li>Para conectarse a Oracle XE o FREE y generar a partir del esquema zxcvbnm de la base de datos XEPDB1 o FREEPDB1:
 * <ul>
 * <li>adalid.util.sql.etc.EntityViewWriter.oracle.args=localhost, 1521, JEE2AP112, oracle, XEPDB1 o FREEPDB1, zxcvbnm
 * </ul>
 * </ul>
 * En este caso, se le pedirá que elija el manejador en tiempo de ejecución para determinar la lista de argumentos a utilizar.
 * <p>
 * Las meta-clases se generan en el paquete meta.vista, el cual se almacena en el subdirectorio definido por la propiedad metajava.path del archivo
 * bootstrapping.properties, y cuyo valor predeterminado es src/test/java. Consulte el Manual de Referencia para obtener más información acerca del
 * archivo bootstrapping.properties.
 *
 * @author Jorge Campins
 */
public class EntityViewWriter extends Utility {

    public static void write(String[] args) {
        adalid.util.sql.etc.EntityViewWriter writer = new adalid.util.sql.etc.EntityViewWriter(args);
        if (writer.isInitialised()) {
            writer.write();
            updateProjectBuilderDictionary(EntityViewWriter.class);
        }
    }

}
