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
package adalid.util.geo;

/**
 * Clase utilitaria para cálculos relacionados con distancias geográficas entre puntos en la superficie terrestre.
 * <p>
 * Implementa métodos que permiten obtener distancias y otras métricas relacionadas con ubicaciones geográficas dadas por latitud y longitud.</p>
 * <p>
 * Actualmente ofrece cálculo de distancia en kilómetros usando la fórmula del haversine, pero puede ampliarse para incluir otras unidades o
 * estimaciones de tiempo.
 * </p>
 *
 * @author Jorge Campins
 */
public class Haversine {

    public static void main(String[] args) {
        double lat1 = 10.498430406747026;
        double lon1 = -66.85653398765206;
        double lat2 = 10.495566019487216;
        double lon2 = -66.83288361112481;
        double distancia = getKilometros(lat1, lon1, lat2, lon2);
        System.out.printf("Distancia: %.3f km%n", distancia);
    }

    /**
     * Radio medio de la Tierra en kilómetros.
     */
    private static final double R = 6371.0;

    /**
     * Calcula la distancia en kilómetros entre dos puntos geográficos especificados por su latitud y longitud en grados decimales usando la fórmula
     * del haversine.
     *
     * @param lat1 latitud del primer punto, en grados decimales
     * @param lon1 longitud del primer punto, en grados decimales
     * @param lat2 latitud del segundo punto, en grados decimales
     * @param lon2 longitud del segundo punto, en grados decimales
     * @return distancia aproximada entre los dos puntos, en kilómetros
     */
    public static double getKilometros(double lat1, double lon1, double lat2, double lon2) {
        double lat1R = Math.toRadians(lat1);
        double lat2R = Math.toRadians(lat2);
        double dLatR = Math.toRadians(lat2 - lat1);
        double dLonR = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLatR / 2) * Math.sin(dLatR / 2) + Math.cos(lat1R) * Math.cos(lat2R) * Math.sin(dLonR / 2) * Math.sin(dLonR / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

}
