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
import adalid.core.importers.*;
import adalid.core.interfaces.*;
import adalid.core.parameters.*;

/**
 * @author Jorge Campins
 */
@ProcessOperationClass(serviceable = Kleenean.FALSE)
@OperationClass(access = OperationAccess.PROTECTED, confirmation = Kleenean.TRUE, asynchronous = Kleenean.TRUE)
public class ImportarArchivoCSV extends ProcessOperation implements CsvImportOperation {

    public final CsvImportSettings settings = CsvImportSettings.of(this);

    @Override
    public CsvImportSettings getSettings() {
        return settings;
    }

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

    @ParameterField(required = Kleenean.FALSE)
    @StringField(maxLength = 15, validator = FileImportOperation.DATE_PATTERN_VALIDATOR)
    protected StringParameter patronFecha;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "patronFecha")
    @StringField(maxLength = 15, validator = FileImportOperation.TIME_PATTERN_VALIDATOR)
    protected StringParameter patronHora;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "patronFecha")
    @StringField(maxLength = 30, validator = FileImportOperation.TIMESTAMP_PATTERN_VALIDATOR, displayLength = 25)
    protected StringParameter patronFechaHora;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "patronFecha")
    public BooleanParameter validacionFlexible;

    @ParameterField(required = Kleenean.FALSE)
    @StringField(maxLength = 5, validator = FileImportOperation.LANGUAGE_TAG_VALIDATOR)
    protected StringParameter etiquetaIdioma;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "etiquetaIdioma")
    @StringField(maxLength = 5, regex = AM_REGEX)
    public StringParameter marcadorAM;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "etiquetaIdioma")
    @StringField(maxLength = 5, regex = PM_REGEX)
    public StringParameter marcadorPM;

    @ParameterField(required = Kleenean.FALSE)
    public CodigoCaracteres codigoCaracteres;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    @StringField(maxLength = 1, regex = "^\\p{Punct}$")
    public StringParameter separador;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    @StringField(maxLength = 1, regex = "^\\p{Punct}$")
    public StringParameter comillas;

    @ParameterField(required = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    public BooleanParameter omitirPrimeraLinea;

    @ParameterField(required = Kleenean.FALSE)
    public BooleanParameter actualizar;

    @ParameterField(required = Kleenean.FALSE)
    public BooleanParameter agregar;

    @ParameterField(required = Kleenean.FALSE)
    public IntegerParameter lineas;

    @ParameterField(required = Kleenean.FALSE)
    public IntegerParameter lineasLote;

    @Override
    protected void settleParameters() {
        super.settleParameters();
        /**/
        archivo.setLocalizedLabel(ENGLISH, "file");
        archivo.setLocalizedLabel(SPANISH, "archivo");
        /**/
        patronFecha.setLocalizedAnchorLabel(ENGLISH, "patterns");
        patronFecha.setLocalizedAnchorLabel(SPANISH, "patrones");
        patronFecha.setLocalizedAnchoredLabel(ENGLISH, "date");
        patronFecha.setLocalizedAnchoredLabel(SPANISH, "fecha");
        patronFecha.setLocalizedLabel(ENGLISH, "date pattern");
        patronFecha.setLocalizedLabel(SPANISH, "patrón de fecha");
        patronFecha.setLocalizedDescription(ENGLISH, "pattern used to parse date values");
        patronFecha.setLocalizedDescription(SPANISH, "patrón utilizado para analizar los valores de fecha");
        /**/
        patronHora.setLocalizedAnchoredLabel(ENGLISH, "time");
        patronHora.setLocalizedAnchoredLabel(SPANISH, "hora");
        patronHora.setLocalizedLabel(ENGLISH, "time pattern");
        patronHora.setLocalizedLabel(SPANISH, "patrón de hora");
        patronHora.setLocalizedDescription(ENGLISH, "pattern used to parse time values");
        patronHora.setLocalizedDescription(SPANISH, "patrón utilizado para analizar los valores de hora");
        /**/
        patronFechaHora.setLocalizedAnchoredLabel(ENGLISH, "timestamp");
        patronFechaHora.setLocalizedAnchoredLabel(SPANISH, "fecha y hora");
        patronFechaHora.setLocalizedLabel(ENGLISH, "timestamp pattern");
        patronFechaHora.setLocalizedLabel(SPANISH, "patrón de fecha y hora");
        patronFechaHora.setLocalizedDescription(ENGLISH, "pattern used to parse timestamp values");
        patronFechaHora.setLocalizedDescription(SPANISH, "patrón utilizado para analizar los valores de fecha y hora");
        /**/
        validacionFlexible.setLocalizedAnchoredLabel(ENGLISH, "lenient");
        validacionFlexible.setLocalizedAnchoredLabel(SPANISH, "flexible");
        validacionFlexible.setLocalizedLabel(ENGLISH, "lenient parsing");
        validacionFlexible.setLocalizedLabel(SPANISH, "validación flexible");
        validacionFlexible.setLocalizedDescription(ENGLISH, "Determines whether out-of-range dates and times are automatically adjusted to "
            + "valid calendar values or strictly rejected");
        validacionFlexible.setLocalizedDescription(SPANISH, "Determina si las fechas y horas fuera de rango se ajustan automáticamente a "
            + "valores válidos de calendario o son rechazadas");
        /**/
        etiquetaIdioma.setLocalizedAnchorLabel(ENGLISH, "symbols");
        etiquetaIdioma.setLocalizedAnchorLabel(SPANISH, "símbolos");
        etiquetaIdioma.setLocalizedAnchoredLabel(ENGLISH, "language");
        etiquetaIdioma.setLocalizedAnchoredLabel(SPANISH, "idioma");
        etiquetaIdioma.setLocalizedLabel(ENGLISH, "language");
        etiquetaIdioma.setLocalizedLabel(SPANISH, "idioma");
        etiquetaIdioma.setLocalizedDescription(ENGLISH, "language tag that defines the valid symbols in date, time, and number formats; "
            + "e.g., en-US, es-VE");
        etiquetaIdioma.setLocalizedDescription(SPANISH, "etiqueta de idioma que define los símbolos válidos en formatos de fecha, hora y números; "
            + "por ejemplo, en-US, es-VE");
        /*
        marcadorAM.setLocalizedAnchorLabel(ENGLISH, "markers");
        marcadorAM.setLocalizedAnchorLabel(SPANISH, "marcadores");
        /**/
        marcadorAM.setLocalizedAnchoredLabel(ENGLISH, "AM");
        marcadorAM.setLocalizedAnchoredLabel(SPANISH, "AM");
        marcadorAM.setLocalizedLabel(ENGLISH, "AM marker");
        marcadorAM.setLocalizedLabel(SPANISH, "marcador AM");
        marcadorAM.setLocalizedDescription(ENGLISH, "AM time marker for 12-hour clock formats");
        marcadorAM.setLocalizedDescription(SPANISH, "Marcador de tiempo AM para formatos de 12 horas");
        marcadorAM.setLocalizedRegexErrorMessage(ENGLISH, "the AM marker must begin with 'a' or 'A', optionally followed by: a period, a space, "
            + "'m' or 'M' and another period, in that order");
        marcadorAM.setLocalizedRegexErrorMessage(SPANISH, "el marcador AM debe comenzar por 'a' o 'A', opcionalmente seguida de: un punto, un espacio, "
            + "'m' o 'M' y otro punto, en ese orden");
        /**/
        marcadorPM.setLocalizedAnchoredLabel(ENGLISH, "PM");
        marcadorPM.setLocalizedAnchoredLabel(SPANISH, "PM");
        marcadorPM.setLocalizedLabel(ENGLISH, "PM marker");
        marcadorPM.setLocalizedLabel(SPANISH, "marcador PM");
        marcadorPM.setLocalizedDescription(ENGLISH, "PM time marker for 12-hour clock formats");
        marcadorPM.setLocalizedDescription(SPANISH, "Marcador de tiempo PM para formatos de 12 horas");
        marcadorPM.setLocalizedRegexErrorMessage(ENGLISH, "the PM marker must begin with 'p' or 'P', optionally followed by: a period, a space, "
            + "'m' or 'M' and another period, in that order");
        marcadorPM.setLocalizedRegexErrorMessage(SPANISH, "el marcador PM debe comenzar por 'p' o 'P', opcionalmente seguida de: un punto, un espacio, "
            + "'m' o 'M' y otro punto, en ese orden");
        /**/
        codigoCaracteres.setLocalizedAnchorLabel(ENGLISH, "file attributes");
        codigoCaracteres.setLocalizedAnchorLabel(SPANISH, "atributos de archivo");
        codigoCaracteres.setLocalizedAnchoredLabel(ENGLISH, "encoding");
        codigoCaracteres.setLocalizedAnchoredLabel(SPANISH, "codificación");
        /**/
        separador.setLocalizedAnchoredLabel(ENGLISH, "separator");
        separador.setLocalizedAnchoredLabel(SPANISH, "separador");
        separador.setLocalizedLabel(ENGLISH, "separator");
        separador.setLocalizedLabel(SPANISH, "separador");
        separador.setLocalizedDescription(ENGLISH, "character used to separate fields in the CSV file");
        separador.setLocalizedDescription(SPANISH, "carácter utilizado para separar los campos en el archivo CSV");
        separador.setLocalizedRegexErrorMessage(ENGLISH, "separator is not an ASCII punctuation mark");
        separador.setLocalizedRegexErrorMessage(SPANISH, "separador no es un signo de puntuación ASCII");
        /**/
        comillas.setLocalizedAnchoredLabel(ENGLISH, "quotes");
        comillas.setLocalizedAnchoredLabel(SPANISH, "comillas");
        comillas.setLocalizedLabel(ENGLISH, "quotes");
        comillas.setLocalizedLabel(SPANISH, "comillas");
        comillas.setLocalizedDescription(ENGLISH, "character used to enclose field values in the CSV file");
        comillas.setLocalizedDescription(SPANISH, "carácter utilizado para encerrar los valores de los campos en el archivo CSV");
        comillas.setLocalizedRegexErrorMessage(ENGLISH, "quotes is not an ASCII punctuation mark");
        comillas.setLocalizedRegexErrorMessage(SPANISH, "comillas no es un signo de puntuación ASCII");
        /**/
        omitirPrimeraLinea.setLocalizedAnchoredLabel(ENGLISH, "skip first line");
        omitirPrimeraLinea.setLocalizedAnchoredLabel(SPANISH, "omitir primera línea");
        omitirPrimeraLinea.setLocalizedLabel(ENGLISH, "skip first line");
        omitirPrimeraLinea.setLocalizedLabel(SPANISH, "omitir primera línea");
        omitirPrimeraLinea.setLocalizedDescription(ENGLISH, "skip the first line because it contains the field names of the remaining lines");
        omitirPrimeraLinea.setLocalizedDescription(SPANISH, "omitir la primera línea porque contiene los nombres de los campos del resto de las líneas");
        /**/
        actualizar.setLocalizedAnchorLabel(ENGLISH, "actions");
        actualizar.setLocalizedAnchorLabel(SPANISH, "acciones");
        actualizar.setLocalizedAnchoredLabel(ENGLISH, "update rows");
        actualizar.setLocalizedAnchoredLabel(SPANISH, "actualizar filas");
        actualizar.setLocalizedLabel(ENGLISH, "update rows");
        actualizar.setLocalizedLabel(SPANISH, "actualizar filas");
        actualizar.setLocalizedDescription(ENGLISH, "update rows that already exist");
        actualizar.setLocalizedDescription(SPANISH, "actualizar las filas que ya existen");
        actualizar.setDefaultValue(true);
        actualizar.setInitialValue(true);
        /**/
        agregar.setLocalizedAnchoredLabel(ENGLISH, "insert rows");
        agregar.setLocalizedAnchoredLabel(SPANISH, "agregar filas");
        agregar.setLocalizedLabel(ENGLISH, "insert rows");
        agregar.setLocalizedLabel(SPANISH, "agregar filas");
        agregar.setLocalizedDescription(ENGLISH, "insert rows that do not exist");
        agregar.setLocalizedDescription(SPANISH, "agregar las filas que no existen");
        agregar.setDefaultValue(true);
        agregar.setInitialValue(true);
        /**/
        lineas.setLocalizedAnchorLabel(ENGLISH, "lines");
        lineas.setLocalizedAnchorLabel(SPANISH, "líneas");
        lineas.setLocalizedAnchoredLabel(ENGLISH, "expected");
        lineas.setLocalizedAnchoredLabel(SPANISH, "esperadas");
        lineas.setLocalizedLabel(ENGLISH, "expected lines");
        lineas.setLocalizedLabel(SPANISH, "líneas esperadas");
        lineas.setLocalizedDescription(ENGLISH, "number of lines the file should have, not counting the header line with the field names"
            + "; 0 to skip validation of the number of lines in the file");
        lineas.setLocalizedDescription(SPANISH, "cantidad de líneas que debería tener el archivo, sin contar la línea de encabezado con los nombres de los campos"
            + "; 0 para no validar la cantidad de líneas en el archivo");
        /**/
        lineas.setDefaultValue(0);
        lineas.setInitialValue(0);
        /**/
        lineasLote.setLocalizedAnchoredLabel(ENGLISH, "per batch");
        lineasLote.setLocalizedAnchoredLabel(SPANISH, "por lote");
        lineasLote.setLocalizedLabel(ENGLISH, "lines per batch");
        lineasLote.setLocalizedLabel(SPANISH, "lineas por lote");
        lineasLote.setLocalizedDescription(ENGLISH, "number of lines grouped for batch commit"
            + "; the default value is 1000 (commit every 1000 lines)"
            + "; 0 to commit only after all lines in the file have been processed"
        );
        lineasLote.setLocalizedDescription(SPANISH, "cantidad de líneas agrupadas para confirmar en lote"
            + "; su valor predeterminado es 1000 (confirmar cada 1000 líneas)"
            + "; 0 para confirmar solo al terminar de procesar todas las líneas del archivo"
        );
        lineasLote.setDefaultValue(1000);
        lineasLote.setInitialValue(1000);
        lineasLote.setMaxValue(10000);
        /**/
    }

    Check check101, check102, check103;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        check101 = xnor(marcadorAM.isNull(), marcadorPM.isNull());
        check101.setLocalizedDescription(ENGLISH, "both AM and PM markers are either defined together or left completely blank");
        check101.setLocalizedDescription(SPANISH, "los marcadores AM y PM se definen juntos o se dejan completamente en blanco");
        check101.setLocalizedErrorMessage(ENGLISH, "both AM and PM markers must be provided together, or both must be left empty");
        check101.setLocalizedErrorMessage(SPANISH, "los marcadores AM y PM se deben proporcionar juntos, o se deben dejar ambos en blanco");
        /**/
        check102 = xnor(separador.isNull(), comillas.isNull());
        check102.setLocalizedDescription(ENGLISH, "both separator and quotes are either defined together or left completely blank");
        check102.setLocalizedDescription(SPANISH, "el separador y las comillas se definen juntos o se dejan completamente en blanco");
        check102.setLocalizedErrorMessage(ENGLISH, "both separator and quotes must be provided together, or both must be left empty");
        check102.setLocalizedErrorMessage(SPANISH, "el separador y las comillas se deben proporcionar juntos, o se deben dejar ambos en blanco");
        /**/
        check103 = and(separador.isNotNull(), comillas.isNotNull()).implies(separador.isNotEqualTo(comillas));
        check103.setLocalizedDescription(ENGLISH, "the separator and quotes are not the same character");
        check103.setLocalizedDescription(SPANISH, "el separador y las comillas no son el mismo carácter");
        check103.setLocalizedErrorMessage(ENGLISH, "the separator and quotes must be different characters");
        check103.setLocalizedErrorMessage(SPANISH, "el separador y las comillas deben ser caracteres diferentes");
        /**/
    }

    public void hideFieldOptionParameters() {
        patronFecha.setRenderingFilter(UNTRUTH);
        patronHora.setRenderingFilter(UNTRUTH);
        patronFechaHora.setRenderingFilter(UNTRUTH);
        validacionFlexible.setRenderingFilter(UNTRUTH);
        etiquetaIdioma.setRenderingFilter(UNTRUTH);
        marcadorAM.setRenderingFilter(UNTRUTH);
        marcadorPM.setRenderingFilter(UNTRUTH);
    }

    public void hideFileOptionParameters() {
        codigoCaracteres.setRenderingFilter(UNTRUTH);
        separador.setRenderingFilter(UNTRUTH);
        comillas.setRenderingFilter(UNTRUTH);
        omitirPrimeraLinea.setRenderingFilter(UNTRUTH);
    }

    public void hideLineActionParameters() {
        actualizar.setRenderingFilter(UNTRUTH);
        agregar.setRenderingFilter(UNTRUTH);
    }

    public void hideLineOptionParameters() {
        lineas.setRenderingFilter(UNTRUTH);
        lineasLote.setRenderingFilter(UNTRUTH);
    }

}
