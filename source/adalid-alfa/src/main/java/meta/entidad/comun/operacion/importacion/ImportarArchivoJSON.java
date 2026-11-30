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
public class ImportarArchivoJSON extends ProcessOperation implements JsonImportOperation {

    public final JsonImportSettings settings = JsonImportSettings.of(this);

    @Override
    public JsonImportSettings getSettings() {
        return settings;
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "import JSON");
        setLocalizedDescription(ENGLISH, ""
            + "import JSON file. "
            + "");
        setLocalizedShortDescription(ENGLISH, "import JSON file");
        setLocalizedSuccessMessage(ENGLISH, "file imported successfully");
        /**/
        setLocalizedLabel(SPANISH, "importar JSON");
        setLocalizedDescription(SPANISH, ""
            + "importar archivo JSON. "
            + "");
        setLocalizedShortDescription(SPANISH, "importar archivo JSON");
        setLocalizedSuccessMessage(SPANISH, "archivo importado con éxito");
        /**/
    }

    @FileReference(max = Constants.FIT_UPLOAD_SIZE_LIMIT, regex = "^.*\\.(geo)?json$", storage = UploadStorageOption.FILE)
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
        lineas.setLocalizedAnchorLabel(ENGLISH, "nodes");
        lineas.setLocalizedAnchorLabel(SPANISH, "nodos");
        lineas.setLocalizedAnchoredLabel(ENGLISH, "expected");
        lineas.setLocalizedAnchoredLabel(SPANISH, "esperados");
        lineas.setLocalizedLabel(ENGLISH, "expected nodes");
        lineas.setLocalizedLabel(SPANISH, "nodos esperados");
        lineas.setLocalizedDescription(ENGLISH, "number of nodes the file should have"
            + "; 0 to skip validation of the number of nodes in the file");
        lineas.setLocalizedDescription(SPANISH, "cantidad de nodos que debería tener el archivo"
            + "; 0 para no validar la cantidad de nodos en el archivo");
        /**/
        lineas.setDefaultValue(0);
        lineas.setInitialValue(0);
        /**/
        lineasLote.setLocalizedAnchoredLabel(ENGLISH, "per batch");
        lineasLote.setLocalizedAnchoredLabel(SPANISH, "por lote");
        lineasLote.setLocalizedLabel(ENGLISH, "nodes per batch");
        lineasLote.setLocalizedLabel(SPANISH, "nodos por lote");
        lineasLote.setLocalizedDescription(ENGLISH, "number of nodes grouped for batch commit"
            + "; the default value is 1000 (commit every 1000 nodes)"
            + "; 0 to commit only after all nodes in the file have been processed"
        );
        lineasLote.setLocalizedDescription(SPANISH, "cantidad de nodos agrupados para confirmar en lote"
            + "; su valor predeterminado es 1000 (confirmar cada 1000 nodos)"
            + "; 0 para confirmar solo al terminar de procesar todos los nodos del archivo"
        );
        lineasLote.setDefaultValue(1000);
        lineasLote.setInitialValue(1000);
        lineasLote.setMaxValue(10000);
        /**/
    }

    Check check101;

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
