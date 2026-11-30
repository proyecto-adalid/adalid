/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package meta.entidad.comun.operacion.importacion;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.parameters.*;

/**
 * @author Jorge Campins
 */
@ProcessOperationClass(serviceable = Kleenean.FALSE)
@OperationClass(access = OperationAccess.PROTECTED, confirmation = Kleenean.TRUE, asynchronous = Kleenean.TRUE)
public class ReanudarImportacionArchivoCSV extends ProcessOperation {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "resume");
        setLocalizedDescription(ENGLISH, "resume the file import; previously processed lines will be skipped");
        setLocalizedShortDescription(ENGLISH, "resume import");
        setLocalizedSuccessMessage(ENGLISH, "file imported successfully");
        /**/
        setLocalizedLabel(SPANISH, "reanudar");
        setLocalizedDescription(SPANISH, "reanudar la importación del archivo; las líneas ya procesadas serán omitidas");
        setLocalizedShortDescription(SPANISH, "reanudar importación");
        setLocalizedSuccessMessage(SPANISH, "archivo importado con éxito");
        /**/
    }

    @InstanceReference
    protected ArchivoImportado archivo;

    @ParameterField(required = Kleenean.TRUE)
    public IntegerParameter lineasLote;

    @Override
    protected void settleParameters() {
        super.settleParameters();
        /**/
        lineasLote.setDefaultValue(1000);
        lineasLote.setInitialValue(1000);
        lineasLote.setMaxValue(10000);
        /**/
        lineasLote.setLocalizedLabel(ENGLISH, "lines per batch");
        lineasLote.setLocalizedDescription(ENGLISH, "number of processed lines before permanently saving changes"
            + "; the default value is 1000 to save changes every 1000 processed lines"
            + "; 0 to save changes only after all lines in the file have been processed"
        );
        /**/
        lineasLote.setLocalizedLabel(SPANISH, "líneas para guardar");
        lineasLote.setLocalizedDescription(SPANISH, "cantidad de líneas procesadas para guardar los cambios de forma definitiva"
            + "; su valor predeterminado es 1000 para guardar los cambios cada 1000 líneas procesadas"
            + "; 0 para guardar los cambios solo al terminar de procesar todas las líneas del archivo"
        );
        /**/
    }

    Check check101;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        check101 = archivo.condicion.isIn(archivo.condicion.EJECUTADO_CON_ERRORES, archivo.condicion.EJECUCION_CANCELADA);
        check101.setLocalizedErrorMessage(ENGLISH, "file condition is neither \"Finished with errors\" nor \"Execution cancelled\"");
        check101.setLocalizedErrorMessage(SPANISH, "la condición del archivo no es \"Ejecutado con errores\" ni \"Ejecución cancelada\"");
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        archivo.setSearchQueryFilter(check101);
        /**/
    }

}
