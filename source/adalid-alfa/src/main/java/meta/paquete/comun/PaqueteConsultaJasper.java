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
package meta.paquete.comun;

import meta.entidad.comun.configuracion.jasper.ClaseInformeJasper;
import meta.entidad.comun.configuracion.jasper.DatoInformeJasper;
import meta.entidad.comun.configuracion.jasper.ExpresionInformeJasper;
import meta.paquete.base.PaqueteConsultaBase;

/**
 * @author Jorge Campins
 */
public class PaqueteConsultaJasper extends PaqueteConsultaBase {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setAlias("RecursosJasperReports");
        // <editor-fold defaultstate="collapsed" desc="localization of PaqueteConsultaJasper's attributes">
        setLocalizedLabel(ENGLISH, "Jasper Resources Inquiry");
        setLocalizedLabel(SPANISH, "Consulta de Recursos Jasper");
        setLocalizedDescription(ENGLISH, "Jasper Resources Inquiry");
        setLocalizedDescription(SPANISH, "Consulta de Recursos Jasper");
        setLocalizedShortLabel(ENGLISH, "Jasper Resources");
        setLocalizedShortLabel(SPANISH, "Recursos Jasper");
        // </editor-fold>
    }

    protected ClaseInformeJasper ClaseInformeJasper;

    protected DatoInformeJasper DatoInformeJasper;

    protected ExpresionInformeJasper ExpresionInformeJasper;

}
