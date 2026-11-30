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
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.base.PersistentEntityBase;
import meta.entidad.comun.auditoria.ArchivoAdjunto;
import meta.entidad.comun.configuracion.basica.CondicionEjeFun;
import meta.entidad.comun.configuracion.basica.SeveridadMensaje;
import meta.entidad.comun.control.acceso.ext.Usuario;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE)
@EntitySelectOperation(enabled = Kleenean.TRUE, sortOption = SortOption.DESC)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityReferenceDisplay(style = EntityReferenceStyle.NAME)
@EntityWarnings(aboutBusinessKey = Kleenean.FALSE)
public class ArchivoImportado extends PersistentEntityBase {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public ArchivoImportado(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "imported file");
        setLocalizedLabel(SPANISH, "archivo importado");
        setLocalizedShortLabel(ENGLISH, "file");
        setLocalizedShortLabel(SPANISH, "archivo");
        setLocalizedCollectionLabel(ENGLISH, "Imported Files");
        setLocalizedCollectionLabel(SPANISH, "Archivos Importados");
        setLocalizedCollectionShortLabel(ENGLISH, "Files");
        setLocalizedCollectionShortLabel(SPANISH, "Archivos");
        /**/
    }

    @NameProperty
    @ColumnField(calculable = Kleenean.TRUE)
    public StringProperty nombre;

    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1000)
    public TipoArchivoImportado tipo;

    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1000, anchorType = AnchorType.INLINE, anchor = "tipo")
    public FormatoArchivoImportado formato;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1100)
    public TimestampProperty fechaHora;

    @PropertyField(sequence = 1100, anchorType = AnchorType.INLINE, anchor = "fechaHora")
    public TimestampProperty fechaHoraConfirmacion;

    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.TABLE_AND_DETAIL)
    @PropertyField(responsivePriority = 5, table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1200, hiddenWhenNull = Kleenean.TRUE)
    public ArchivoImportado archivoZip;

    @ColumnField(nullable = Kleenean.FALSE)
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 5, table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1200)
    @EntityReferenceDisplay(style = EntityReferenceStyle.NAME)
    public ArchivoAdjunto adjunto;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000)
    @StringField(maxLength = 30)
    public StringProperty patronFecha;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "patronFecha")
    @StringField(maxLength = 30)
    public StringProperty patronHora;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "patronFecha")
    @StringField(maxLength = 30)
    public StringProperty patronFechaHora;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "patronFecha")
    public BooleanProperty validacionFlexible;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000)
    @StringField(maxLength = 5)
    public StringProperty etiquetaIdioma;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "etiquetaIdioma")
    @StringField(maxLength = 5)
    public StringProperty marcadorAM;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "etiquetaIdioma")
    @StringField(maxLength = 5)
    public StringProperty marcadorPM;

    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.CHARACTER_KEY_AND_NAME)
    @EntityReferenceDisplay(style = EntityReferenceStyle.NAME)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000)
    public CodigoCaracteres codigoCaracteres;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    public CharacterProperty separador;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    public CharacterProperty comillas;

    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    public BooleanProperty omitirPrimeraLinea;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000)
    public BooleanProperty actualizarFilas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "actualizarFilas")
    public BooleanProperty agregarFilas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE, sequence = 2000)
    public BooleanProperty eliminarFilas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000)
    public IntegerProperty archivos;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "archivos")
    public IntegerProperty archivosLeidos;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "archivos")
    public IntegerProperty archivosValidos;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "archivos")
    public IntegerProperty archivosInvalidos;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "archivos")
    public IntegerProperty archivosOmitidos;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "archivos")
    public IntegerProperty archivosConfirmados;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "archivos")
    public IntegerProperty archivosDescartados;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000)
    public IntegerProperty lineasArchivo;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE, sequence = 3000)
    public IntegerProperty lineasLote;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "lineasArchivo")
    public IntegerProperty lineasLeidas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "lineasArchivo")
    public IntegerProperty lineasValidas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "lineasArchivo")
    public IntegerProperty lineasInvalidas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "lineasArchivo")
    public IntegerProperty lineasOmitidas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "lineasArchivo")
    public IntegerProperty lineasConfirmadas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "lineasArchivo")
    public IntegerProperty lineasDescartadas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 4000)
    public IntegerProperty filasActualizadas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 4000, anchorType = AnchorType.INLINE, anchor = "filasActualizadas")
    public IntegerProperty filasAgregadas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE, sequence = 4000)
    public IntegerProperty filasEliminadas;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 5, table = Kleenean.TRUE, report = Kleenean.TRUE, sequence = 5000)
    public CondicionEjeFun condicion;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(hidden = Kleenean.TRUE, sequence = 5000)
    public SeveridadMensaje severidad;

    @UserProperty
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, search = Kleenean.TRUE, sequence = 5000)
    public Usuario usuario;

    @StringField(maxLength = Project.STRING_FIELD_MAX_LENGTH)
    @PropertyField(sequence = 5000)
    public StringProperty observaciones;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        nombre.setCalculableValueExpression(adjunto.archivoCliente);
        /**/
        tipo.setLocalizedAnchorLabel(ENGLISH, "type and format");
        tipo.setLocalizedAnchorLabel(SPANISH, "tipo y formato");
        tipo.setLocalizedAnchoredLabel(ENGLISH, "type");
        tipo.setLocalizedAnchoredLabel(SPANISH, "tipo");
        tipo.setDefaultValue(tipo.INDETERMINADO);
        tipo.setInitialValue(tipo.INDETERMINADO);
        /**/
        formato.setLocalizedAnchoredLabel(ENGLISH, "format");
        formato.setLocalizedAnchoredLabel(SPANISH, "formato");
        formato.setDefaultValue(tipo.INDETERMINADO);
        formato.setInitialValue(tipo.INDETERMINADO);
        /**/
        fechaHora.setLocalizedAnchorLabel(ENGLISH, "timestamp");
        fechaHora.setLocalizedAnchorLabel(SPANISH, "fecha y hora");
        fechaHora.setLocalizedAnchoredLabel(ENGLISH, "start");
        fechaHora.setLocalizedAnchoredLabel(SPANISH, "inicio");
        fechaHora.setLocalizedLabel(ENGLISH, "start timestamp");
        fechaHora.setLocalizedLabel(SPANISH, "fecha y hora inicio");
        fechaHora.setDefaultValue(CURRENT_TIMESTAMP);
        fechaHora.setInitialValue(CURRENT_TIMESTAMP);
        /**/
        fechaHoraConfirmacion.setLocalizedAnchoredLabel(ENGLISH, "last commit");
        fechaHoraConfirmacion.setLocalizedAnchoredLabel(SPANISH, "última confirmación");
        fechaHoraConfirmacion.setLocalizedLabel(ENGLISH, "last commit timestamp");
        fechaHoraConfirmacion.setLocalizedLabel(SPANISH, "fecha y hora última confirmación");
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
        etiquetaIdioma.setLocalizedDescription(ENGLISH, "language tag that defines the valid symbols in date, time, and number formats");
        etiquetaIdioma.setLocalizedDescription(SPANISH, "etiqueta de idioma que define los símbolos válidos en formatos de fecha, hora y números");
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
        /**/
        marcadorPM.setLocalizedAnchoredLabel(ENGLISH, "PM");
        marcadorPM.setLocalizedAnchoredLabel(SPANISH, "PM");
        marcadorPM.setLocalizedLabel(ENGLISH, "PM marker");
        marcadorPM.setLocalizedLabel(SPANISH, "marcador PM");
        marcadorPM.setLocalizedDescription(ENGLISH, "PM time marker for 12-hour clock formats");
        marcadorPM.setLocalizedDescription(SPANISH, "Marcador de tiempo PM para formatos de 12 horas");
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
        /**/
        comillas.setLocalizedAnchoredLabel(ENGLISH, "quotes");
        comillas.setLocalizedAnchoredLabel(SPANISH, "comillas");
        comillas.setLocalizedLabel(ENGLISH, "quotes");
        comillas.setLocalizedLabel(SPANISH, "comillas");
        comillas.setLocalizedDescription(ENGLISH, "character used to enclose field values in the CSV file");
        comillas.setLocalizedDescription(SPANISH, "carácter utilizado para encerrar los valores de los campos en el archivo CSV");
        /**/
        omitirPrimeraLinea.setLocalizedAnchoredLabel(ENGLISH, "skip first line");
        omitirPrimeraLinea.setLocalizedAnchoredLabel(SPANISH, "omitir primera línea");
        omitirPrimeraLinea.setLocalizedLabel(ENGLISH, "skip first line");
        omitirPrimeraLinea.setLocalizedLabel(SPANISH, "omitir primera línea");
        omitirPrimeraLinea.setLocalizedDescription(ENGLISH, "skip the first line because it contains the field names of the remaining lines");
        omitirPrimeraLinea.setLocalizedDescription(SPANISH, "omitir la primera línea porque contiene los nombres de los campos del resto de las líneas");
        /**/
        actualizarFilas.setLocalizedAnchorLabel(ENGLISH, "actions");
        actualizarFilas.setLocalizedAnchorLabel(SPANISH, "acciones");
        actualizarFilas.setLocalizedAnchoredLabel(ENGLISH, "update rows");
        actualizarFilas.setLocalizedAnchoredLabel(SPANISH, "actualizar filas");
        actualizarFilas.setLocalizedLabel(ENGLISH, "update rows");
        actualizarFilas.setLocalizedLabel(SPANISH, "actualizar filas");
        actualizarFilas.setLocalizedDescription(ENGLISH, "update rows that already exist");
        actualizarFilas.setLocalizedDescription(SPANISH, "actualizar las filas que ya existen");
        actualizarFilas.setDefaultValue(false);
        actualizarFilas.setInitialValue(false);
        /**/
        agregarFilas.setLocalizedAnchoredLabel(ENGLISH, "insert rows");
        agregarFilas.setLocalizedAnchoredLabel(SPANISH, "agregar filas");
        agregarFilas.setLocalizedLabel(ENGLISH, "insert rows");
        agregarFilas.setLocalizedLabel(SPANISH, "agregar filas");
        agregarFilas.setLocalizedDescription(ENGLISH, "insert rows that do not exist");
        agregarFilas.setLocalizedDescription(SPANISH, "agregar las filas que no existen");
        agregarFilas.setDefaultValue(false);
        agregarFilas.setInitialValue(false);
        /**/
        eliminarFilas.setLocalizedAnchoredLabel(ENGLISH, "delete rows");
        eliminarFilas.setLocalizedAnchoredLabel(SPANISH, "eliminar filas");
        eliminarFilas.setLocalizedLabel(ENGLISH, "delete rows");
        eliminarFilas.setLocalizedLabel(SPANISH, "eliminar filas");
        eliminarFilas.setLocalizedDescription(ENGLISH, "delete rows that are not in the file");
        eliminarFilas.setLocalizedDescription(SPANISH, "eliminar las filas que no están en el archivo");
        eliminarFilas.setDefaultValue(false);
        eliminarFilas.setInitialValue(false);
        /**/
        lineasArchivo.setLocalizedAnchorLabel(ENGLISH, "lines or nodes");
        lineasArchivo.setLocalizedAnchorLabel(SPANISH, "líneas o nodos");
        lineasArchivo.setLocalizedAnchoredLabel(ENGLISH, "expected");
        lineasArchivo.setLocalizedAnchoredLabel(SPANISH, "esperados");
        lineasArchivo.setLocalizedLabel(ENGLISH, "expected lines or nodes");
        lineasArchivo.setLocalizedLabel(SPANISH, "líneas o nodos esperados");
        lineasArchivo.setLocalizedDescription(ENGLISH, "number of lines or nodes the file should have"
            + ", not counting the header line with the field names in CSV files"
            + "; 0 to skip validation of the number of lines or nodes in the file");
        lineasArchivo.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos que debería tener el archivo"
            + ", sin contar la línea de encabezado con los nombres de los campos en los archivos CSV"
            + "; 0 para no validar la cantidad de líneas o nodos en el archivo");
        /**/
        lineasArchivo.setDefaultValue(0);
        lineasArchivo.setInitialValue(0);
        /**/
        lineasLote.setLocalizedAnchoredLabel(ENGLISH, "per batch");
        lineasLote.setLocalizedAnchoredLabel(SPANISH, "por lote");
        lineasLote.setLocalizedLabel(ENGLISH, "lines or nodes per batch");
        lineasLote.setLocalizedLabel(SPANISH, "líneas o nodos por lote");
        lineasLote.setLocalizedDescription(ENGLISH, "number of lines or nodes grouped for batch commit"
            + "; 0 to commit only after all lines or nodes in the file have been processed"
        );
        lineasLote.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos agrupados para confirmar en lote"
            + "; 0 para confirmar solo al terminar de procesar todas las líneas o nodos en el archivo"
        );
        lineasLote.setDefaultValue(0);
        lineasLote.setInitialValue(0);
        /**/
        lineasLeidas.setLocalizedAnchoredLabel(ENGLISH, "read");
        lineasLeidas.setLocalizedAnchoredLabel(SPANISH, "leídos");
        lineasLeidas.setLocalizedLabel(ENGLISH, "read lines or nodes");
        lineasLeidas.setLocalizedLabel(SPANISH, "líneas o nodos leídos");
        lineasLeidas.setLocalizedDescription(ENGLISH, "number of lines or nodes read");
        lineasLeidas.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos leídos");
        lineasLeidas.setDefaultValue(0);
        lineasLeidas.setInitialValue(0);
        /**/
        lineasValidas.setLocalizedAnchoredLabel(ENGLISH, "valid");
        lineasValidas.setLocalizedAnchoredLabel(SPANISH, "válidos");
        lineasValidas.setLocalizedLabel(ENGLISH, "valid lines or nodes");
        lineasValidas.setLocalizedLabel(SPANISH, "líneas o nodos válidos");
        lineasValidas.setLocalizedDescription(ENGLISH, "number of lines or nodes without errors");
        lineasValidas.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos sin errores");
        lineasValidas.setDefaultValue(0);
        lineasValidas.setInitialValue(0);
        /**/
        lineasInvalidas.setLocalizedAnchoredLabel(ENGLISH, "invalid");
        lineasInvalidas.setLocalizedAnchoredLabel(SPANISH, "inválidos");
        lineasInvalidas.setLocalizedLabel(ENGLISH, "invalid lines or nodes");
        lineasInvalidas.setLocalizedLabel(SPANISH, "líneas o nodos inválidos");
        lineasInvalidas.setLocalizedDescription(ENGLISH, "number of lines or nodes with errors");
        lineasInvalidas.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos con errores");
        lineasInvalidas.setDefaultValue(0);
        lineasInvalidas.setInitialValue(0);
        /**/
        lineasOmitidas.setLocalizedAnchoredLabel(ENGLISH, "skipped");
        lineasOmitidas.setLocalizedAnchoredLabel(SPANISH, "omitidos");
        lineasOmitidas.setLocalizedLabel(ENGLISH, "skipped lines or nodes");
        lineasOmitidas.setLocalizedLabel(SPANISH, "líneas o nodos omitidos");
        lineasOmitidas.setLocalizedDescription(ENGLISH, "number of skipped (not processed) lines or nodes");
        lineasOmitidas.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos omitidos (no procesados)");
        lineasOmitidas.setDefaultValue(0);
        lineasOmitidas.setInitialValue(0);
        /**/
        lineasConfirmadas.setLocalizedAnchoredLabel(ENGLISH, "committed");
        lineasConfirmadas.setLocalizedAnchoredLabel(SPANISH, "confirmados");
        lineasConfirmadas.setLocalizedLabel(ENGLISH, "committed lines or nodes");
        lineasConfirmadas.setLocalizedLabel(SPANISH, "líneas o nodos confirmados");
        lineasConfirmadas.setLocalizedDescription(ENGLISH, "number of committed lines or nodes");
        lineasConfirmadas.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos confirmados");
        lineasConfirmadas.setDefaultValue(0);
        lineasConfirmadas.setInitialValue(0);
        /**/
        lineasDescartadas.setLocalizedAnchoredLabel(ENGLISH, "discarded");
        lineasDescartadas.setLocalizedAnchoredLabel(SPANISH, "descartados");
        lineasDescartadas.setLocalizedLabel(ENGLISH, "discarded lines or nodes");
        lineasDescartadas.setLocalizedLabel(SPANISH, "líneas o nodos descartados");
        lineasDescartadas.setLocalizedDescription(ENGLISH, "number of discarded lines or nodes");
        lineasDescartadas.setLocalizedDescription(SPANISH, "cantidad de líneas o nodos descartados");
        lineasDescartadas.setDefaultValue(0);
        lineasDescartadas.setInitialValue(0);
        /**/
        archivos.setLocalizedAnchorLabel(ENGLISH, "files");
        archivos.setLocalizedAnchorLabel(SPANISH, "archivos");
        archivos.setLocalizedAnchoredLabel(ENGLISH, "archived");
        archivos.setLocalizedAnchoredLabel(SPANISH, "archivados");
        archivos.setLocalizedLabel(ENGLISH, "compressed files");
        archivos.setLocalizedLabel(SPANISH, "archivos comprimidos");
        archivos.setLocalizedDescription(ENGLISH, "number of compressed files inside the zip file");
        archivos.setLocalizedDescription(SPANISH, "cantidad de archivos comprimidos dentro del archivo zip");
        archivos.setDefaultValue(0);
        archivos.setInitialValue(0);
        /**/
        archivosLeidos.setLocalizedAnchoredLabel(ENGLISH, "read");
        archivosLeidos.setLocalizedAnchoredLabel(SPANISH, "leídos");
        archivosLeidos.setLocalizedLabel(ENGLISH, "read files");
        archivosLeidos.setLocalizedLabel(SPANISH, "archivos leídos");
        archivosLeidos.setLocalizedDescription(ENGLISH, "number of files read");
        archivosLeidos.setLocalizedDescription(SPANISH, "cantidad de archivos leídos");
        archivosLeidos.setDefaultValue(0);
        archivosLeidos.setInitialValue(0);
        /**/
        archivosValidos.setLocalizedAnchoredLabel(ENGLISH, "valid");
        archivosValidos.setLocalizedAnchoredLabel(SPANISH, "válidos");
        archivosValidos.setLocalizedLabel(ENGLISH, "valid files");
        archivosValidos.setLocalizedLabel(SPANISH, "archivos válidos");
        archivosValidos.setLocalizedDescription(ENGLISH, "number of files without errors");
        archivosValidos.setLocalizedDescription(SPANISH, "cantidad de archivos sin errores");
        archivosValidos.setDefaultValue(0);
        archivosValidos.setInitialValue(0);
        /**/
        archivosInvalidos.setLocalizedAnchoredLabel(ENGLISH, "invalid");
        archivosInvalidos.setLocalizedAnchoredLabel(SPANISH, "inválidos");
        archivosInvalidos.setLocalizedLabel(ENGLISH, "invalid files");
        archivosInvalidos.setLocalizedLabel(SPANISH, "archivos inválidos");
        archivosInvalidos.setLocalizedDescription(ENGLISH, "number of files with errors");
        archivosInvalidos.setLocalizedDescription(SPANISH, "cantidad de archivos con errores");
        archivosInvalidos.setDefaultValue(0);
        archivosInvalidos.setInitialValue(0);
        /**/
        archivosOmitidos.setLocalizedAnchoredLabel(ENGLISH, "skipped");
        archivosOmitidos.setLocalizedAnchoredLabel(SPANISH, "omitidos");
        archivosOmitidos.setLocalizedLabel(ENGLISH, "skipped files");
        archivosOmitidos.setLocalizedLabel(SPANISH, "archivos omitidos");
        archivosOmitidos.setLocalizedDescription(ENGLISH, "number of skipped (not processed) files");
        archivosOmitidos.setLocalizedDescription(SPANISH, "cantidad de archivos omitidos (no procesados)");
        archivosOmitidos.setDefaultValue(0);
        archivosOmitidos.setInitialValue(0);
        /**/
        archivosConfirmados.setLocalizedAnchoredLabel(ENGLISH, "committed");
        archivosConfirmados.setLocalizedAnchoredLabel(SPANISH, "confirmados");
        archivosConfirmados.setLocalizedLabel(ENGLISH, "committed files");
        archivosConfirmados.setLocalizedLabel(SPANISH, "archivos confirmados");
        archivosConfirmados.setLocalizedDescription(ENGLISH, "number of committed files");
        archivosConfirmados.setLocalizedDescription(SPANISH, "cantidad de archivos confirmados");
        archivosConfirmados.setDefaultValue(0);
        archivosConfirmados.setInitialValue(0);
        /**/
        archivosDescartados.setLocalizedAnchoredLabel(ENGLISH, "discarded");
        archivosDescartados.setLocalizedAnchoredLabel(SPANISH, "descartados");
        archivosDescartados.setLocalizedLabel(ENGLISH, "discarded files");
        archivosDescartados.setLocalizedLabel(SPANISH, "archivos descartados");
        archivosDescartados.setLocalizedDescription(ENGLISH, "number of discarded files");
        archivosDescartados.setLocalizedDescription(SPANISH, "cantidad de archivos descartados");
        archivosDescartados.setDefaultValue(0);
        archivosDescartados.setInitialValue(0);
        /**/
        filasActualizadas.setLocalizedAnchorLabel(ENGLISH, "rows");
        filasActualizadas.setLocalizedAnchorLabel(SPANISH, "filas");
        filasActualizadas.setLocalizedAnchoredLabel(ENGLISH, "updated");
        filasActualizadas.setLocalizedAnchoredLabel(SPANISH, "actualizadas");
        filasActualizadas.setLocalizedLabel(ENGLISH, "updated rows");
        filasActualizadas.setLocalizedLabel(SPANISH, "filas actualizadas");
        filasActualizadas.setLocalizedDescription(ENGLISH, "number of updated rows");
        filasActualizadas.setLocalizedDescription(SPANISH, "cantidad de filas actualizadas");
        filasActualizadas.setDefaultValue(0);
        filasActualizadas.setInitialValue(0);
        /**/
        filasAgregadas.setLocalizedAnchoredLabel(ENGLISH, "added");
        filasAgregadas.setLocalizedAnchoredLabel(SPANISH, "agregadas");
        filasAgregadas.setLocalizedLabel(ENGLISH, "added rows");
        filasAgregadas.setLocalizedLabel(SPANISH, "filas agregadas");
        filasAgregadas.setLocalizedDescription(ENGLISH, "number of added rows");
        filasAgregadas.setLocalizedDescription(SPANISH, "cantidad de filas agregadas");
        filasAgregadas.setDefaultValue(0);
        filasAgregadas.setInitialValue(0);
        /**/
        filasEliminadas.setLocalizedAnchoredLabel(ENGLISH, "deleted");
        filasEliminadas.setLocalizedAnchoredLabel(SPANISH, "eliminadas");
        filasEliminadas.setLocalizedLabel(ENGLISH, "deleted rows");
        filasEliminadas.setLocalizedLabel(SPANISH, "filas eliminadas");
        filasEliminadas.setLocalizedDescription(ENGLISH, "number of deleted rows");
        filasEliminadas.setLocalizedDescription(SPANISH, "cantidad de filas eliminadas");
        filasEliminadas.setDefaultValue(0);
        filasEliminadas.setInitialValue(0);
        /**/
        condicion.setLocalizedLabel(ENGLISH, "condition");
        condicion.setLocalizedLabel(SPANISH, "condición");
        condicion.setDefaultValue(condicion.EJECUCION_EN_PROGRESO);
        condicion.setInitialValue(condicion.EJECUCION_EN_PROGRESO);
        /**/
        severidad.setLocalizedAnchoredLabel(ENGLISH, "severity");
        severidad.setLocalizedAnchoredLabel(SPANISH, "severidad");
        severidad.setLocalizedLabel(ENGLISH, "severity");
        severidad.setLocalizedLabel(SPANISH, "severidad");
        severidad.setDefaultValue(severidad.INFORMATIVO);
        severidad.setInitialValue(severidad.INFORMATIVO);
        /**/
        usuario.setLocalizedDescription(ENGLISH, "user who executed the import operation");
        usuario.setLocalizedDescription(SPANISH, "usuario que ejecutó la operación de importación");
        /**/
        observaciones.setLocalizedLabel(ENGLISH, "remarks");
        observaciones.setLocalizedLabel(SPANISH, "observaciones");
        observaciones.setLocalizedDescription(ENGLISH, "optional remarks or comments");
        observaciones.setLocalizedDescription(SPANISH, "observaciones o comentarios opcionales");
        /**/
    }

    Segment txt, csv, zip;

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
//      pdq = formato.isEqualTo(formato.ZIP).or(archivoZip.isNull());
        txt = formato.isIn(formato.CSV, formato.GEOJSON, formato.PLAIN_JSON);
        csv = formato.isEqualTo(formato.CSV);
        zip = formato.isEqualTo(formato.ZIP);
        /**/
        setMasterDetailFilter(archivoZip.zip);
        adjunto.setRenderingFilter(or(archivoZip.isNull(), zip), true);
        /**/
        patronFecha.setRenderingFilter(txt, true);
        patronHora.setRenderingFilter(txt, true);
        patronFechaHora.setRenderingFilter(txt, true);
        validacionFlexible.setRenderingFilter(txt, true);
        marcadorAM.setRenderingFilter(txt, true);
        marcadorPM.setRenderingFilter(txt, true);
        etiquetaIdioma.setRenderingFilter(txt, true);
        codigoCaracteres.setRenderingFilter(txt, true);
        /**/
        separador.setRenderingFilter(csv, true);
        comillas.setRenderingFilter(csv, true);
        omitirPrimeraLinea.setRenderingFilter(csv, true);
        /**/
        actualizarFilas.setRenderingFilter(txt, true);
        agregarFilas.setRenderingFilter(txt, true);
        eliminarFilas.setRenderingFilter(txt, true);
        /**/
        archivos.setRenderingFilter(zip, true);
        archivosLeidos.setRenderingFilter(zip, true);
        archivosValidos.setRenderingFilter(zip, true);
        archivosInvalidos.setRenderingFilter(zip, true);
        archivosOmitidos.setRenderingFilter(zip, true);
        archivosConfirmados.setRenderingFilter(zip, true);
        archivosDescartados.setRenderingFilter(zip, true);
        /**/
    }

}
