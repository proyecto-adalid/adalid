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
import adalid.core.interfaces.CsvImportOperation;
import adalid.core.parameters.*;

/**
 * @author Jorge Campins
 */
@ProcessOperationClass(serviceable = Kleenean.FALSE)
@OperationClass(access = OperationAccess.PROTECTED, confirmation = Kleenean.TRUE, asynchronous = Kleenean.TRUE)
public class ImportarArchivoCSV extends ProcessOperation implements CsvImportOperation {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "import CSV");
        setLocalizedDescription(ENGLISH, ""
            + "import CSV file. "
            + "All fields may be quoted; "
            + "fields containing whitespace or special characters must be quoted. "
            + "Field names in the file are irrelevant; "
            + "the first line should be skipped if it contains field names. "
            + "");
        setLocalizedShortDescription(ENGLISH, "import CSV file");
        setLocalizedSuccessMessage(ENGLISH, "file imported successfully");
        /**/
        setLocalizedLabel(SPANISH, "importar CSV");
        setLocalizedDescription(SPANISH, ""
            + "importar archivo CSV. "
            + "Todos los campos pueden estar entre comillas; "
            + "los campos que contienen espacios en blanco o caracteres especiales deben estar entre comillas. "
            + "Los nombres de los campos en el archivo son irrelevantes; "
            + "se debe omitir la primera línea si ésta contiene los nombres de los campos. "
            + "");
        setLocalizedShortDescription(SPANISH, "importar archivo CSV");
        setLocalizedSuccessMessage(SPANISH, "archivo importado con éxito");
        /**/
    }

    @FileReference(max = Constants.FIT_UPLOAD_SIZE_LIMIT, regex = "^.*\\.csv$", storage = UploadStorageOption.FILE)
    @ParameterField(required = Kleenean.TRUE)
    public StringParameter archivo;

    @ParameterField(required = Kleenean.TRUE)
    public CodigoCaracteres codigoCaracteres;

    @ParameterField(required = Kleenean.TRUE)
    public CharacterParameter separador;

    @ParameterField(required = Kleenean.TRUE)
    public CharacterParameter comillas;

    @ParameterField(required = Kleenean.TRUE)
    public BooleanParameter omitirPrimeraLinea;

    @ParameterField(required = Kleenean.TRUE)
    public BooleanParameter actualizar;

    @ParameterField(required = Kleenean.TRUE)
    public BooleanParameter agregar;

    @ParameterField(required = Kleenean.TRUE)
    public IntegerParameter lineas;

    @ParameterField(required = Kleenean.TRUE)
    public IntegerParameter lineasLote;

    @Override
    protected void settleParameters() {
        super.settleParameters();
        /**/
        archivo.setLocalizedLabel(ENGLISH, "file");
        archivo.setLocalizedLabel(SPANISH, "archivo");
        /**/
        codigoCaracteres.setDefaultValue(codigoCaracteres.ISO_8859_1);
        codigoCaracteres.setInitialValue(codigoCaracteres.ISO_8859_1);
        /**/
        separador.setDefaultValue(";");
        separador.setInitialValue(";");
        /**/
        separador.setLocalizedLabel(ENGLISH, "separator");
        separador.setLocalizedLabel(SPANISH, "separador");
        /**/
        comillas.setDefaultValue("\"");
        comillas.setInitialValue("\"");
        /**/
        comillas.setLocalizedLabel(ENGLISH, "quotes");
        comillas.setLocalizedLabel(SPANISH, "comillas");
        /**/
        omitirPrimeraLinea.setDefaultValue(true);
        omitirPrimeraLinea.setInitialValue(true);
        /**/
        omitirPrimeraLinea.setLocalizedLabel(ENGLISH, "skip first line");
        omitirPrimeraLinea.setLocalizedDescription(ENGLISH, "skip the first line because it contains the field names for the rest of the lines");
        /**/
        omitirPrimeraLinea.setLocalizedLabel(SPANISH, "omitir primera línea");
        omitirPrimeraLinea.setLocalizedDescription(SPANISH, "omitir la primera línea porque contiene los nombres de los campos del resto de las líneas");
        /**/
        actualizar.setDefaultValue(true);
        actualizar.setInitialValue(true);
        /**/
        actualizar.setLocalizedLabel(ENGLISH, "update");
        actualizar.setLocalizedDescription(ENGLISH, "update the records that already exist");
        /**/
        actualizar.setLocalizedLabel(SPANISH, "actualizar");
        actualizar.setLocalizedDescription(SPANISH, "actualizar los registros que ya existen");
        /**/
        agregar.setDefaultValue(true);
        agregar.setInitialValue(true);
        /**/
        agregar.setLocalizedLabel(ENGLISH, "add");
        agregar.setLocalizedDescription(ENGLISH, "add the records that do not exist");
        /**/
        agregar.setLocalizedLabel(SPANISH, "agregar");
        agregar.setLocalizedDescription(SPANISH, "agregar los registros que no existen");
        /**/
        lineas.setDefaultValue(0);
        lineas.setInitialValue(0);
        /**/
        lineas.setLocalizedLabel(ENGLISH, "expected lines");
        lineas.setLocalizedDescription(ENGLISH, "number of lines the file should have, not counting the header line with the field names"
            + "; 0 to skip validation of the number of lines in the file");
        /**/
        lineas.setLocalizedLabel(SPANISH, "líneas esperadas");
        lineas.setLocalizedDescription(SPANISH, "cantidad de líneas que debería tener el archivo, sin contar la línea de encabezado con los nombres de los campos"
            + "; 0 para no validar la cantidad de líneas en el archivo");
        /**/
        lineasLote.setDefaultValue(1000);
        lineasLote.setInitialValue(1000);
        lineasLote.setMaxValue(10000);
        /**/
        lineasLote.setLocalizedLabel(ENGLISH, "lines per batch");
        lineasLote.setLocalizedDescription(ENGLISH, "number of lines grouped for batch commit"
            + "; the default value is 1000 (commit every 1000 lines)"
            + "; 0 to commit only after all lines in the file have been processed"
        );
        /**/
        lineasLote.setLocalizedLabel(SPANISH, "lineas por lote");
        lineasLote.setLocalizedDescription(SPANISH, "cantidad de líneas agrupadas para confirmar en lote"
            + "; su valor predeterminado es 1000 (confirmar cada 1000 líneas)"
            + "; 0 para confirmar solo al terminar de procesar todas las líneas del archivo"
        );
        /**/
    }

    public final CsvImportSettings settings = CsvImportSettings.of();

    @Override
    public CsvImportSettings getSettings() {
        return settings;
    }

}
