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
//@AbstractClass
//@InheritanceMapping(strategy = InheritanceMappingStrategy.TABLE_PER_CLASS)
@EntityClass(independent = Kleenean.TRUE)
@EntitySelectOperation(enabled = Kleenean.TRUE, sortOption = SortOption.DESC)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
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

    //@DiscriminatorColumn
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1000)
    public TipoArchivoImportado tipo;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1100)
    public TimestampProperty fechaHora;

    @PropertyField(sequence = 1100, anchorType = AnchorType.INLINE, anchor = "fechaHora")
    public TimestampProperty fechaHoraConfirmacion;

    @ColumnField(nullable = Kleenean.FALSE)
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 5, table = Kleenean.TRUE, heading = Kleenean.TRUE, sequence = 1200)
    @EntityReferenceDisplay(style = EntityReferenceStyle.NAME)
    public ArchivoAdjunto adjunto;

    @ColumnField(nullable = Kleenean.FALSE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.CHARACTER_KEY_AND_NAME)
    @EntityReferenceDisplay(style = EntityReferenceStyle.NAME)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000)
    public CodigoCaracteres codigoCaracteres;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    public CharacterProperty separador;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "codigoCaracteres")
    public CharacterProperty comillas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000)
    public BooleanProperty omitirPrimeraLinea;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "omitirPrimeraLinea")
    public BooleanProperty actualizarFilas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "omitirPrimeraLinea")
    public BooleanProperty agregarFilas;

    @ColumnField(nullable = Kleenean.FALSE)
//  @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 2000, anchorType = AnchorType.INLINE, anchor = "omitirPrimeraLinea")
    @PropertyField(hidden = Kleenean.TRUE, sequence = 2000)
    public BooleanProperty eliminarFilas;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000)
    public IntegerProperty lineasArchivo;

    @ColumnField(nullable = Kleenean.FALSE)
//  @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 3000, anchorType = AnchorType.INLINE, anchor = "lineasArchivo")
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
//  @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 4000, anchorType = AnchorType.INLINE, anchor = "filasActualizadas")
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
//  @PropertyField(table = Kleenean.FALSE, report = Kleenean.FALSE, sequence = 5000, anchorType = AnchorType.INLINE, anchor = "condicion")
    @PropertyField(hidden = Kleenean.TRUE, sequence = 5000)
    public SeveridadMensaje severidad;

    @UserProperty
    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, search = Kleenean.TRUE, sequence = 5000)
    public Usuario usuario;

    @StringField(maxLength = Constants.MAX_STRING_LENGTH)
    @PropertyField(sequence = 5000)
    public StringProperty observaciones;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        tipo.setDefaultValue(tipo.INDETERMINADO);
        tipo.setInitialValue(tipo.INDETERMINADO);
        /**/
        fechaHora.setLocalizedAnchorLabel(ENGLISH, "date/time");
        fechaHora.setLocalizedAnchorLabel(SPANISH, "fecha/hora");
        fechaHora.setLocalizedAnchoredLabel(ENGLISH, "start");
        fechaHora.setLocalizedAnchoredLabel(SPANISH, "inicio");
        fechaHora.setLocalizedLabel(ENGLISH, "start date/time");
        fechaHora.setLocalizedLabel(SPANISH, "fecha/hora inicio");
        fechaHora.setDefaultValue(CURRENT_TIMESTAMP);
        fechaHora.setInitialValue(CURRENT_TIMESTAMP);
        /**/
        fechaHoraConfirmacion.setLocalizedAnchoredLabel(ENGLISH, "last commit");
        fechaHoraConfirmacion.setLocalizedAnchoredLabel(SPANISH, "última confirmación");
        fechaHoraConfirmacion.setLocalizedLabel(ENGLISH, "last commit date/time");
        fechaHoraConfirmacion.setLocalizedLabel(SPANISH, "fecha/hora última confirmación");
        /**/
        codigoCaracteres.setLocalizedAnchorLabel(ENGLISH, "format");
        codigoCaracteres.setLocalizedAnchorLabel(SPANISH, "formato");
        codigoCaracteres.setDefaultValue(codigoCaracteres.ISO_8859_1);
        codigoCaracteres.setInitialValue(codigoCaracteres.ISO_8859_1);
        /**/
        separador.setLocalizedAnchoredLabel(ENGLISH, "separator");
        separador.setLocalizedAnchoredLabel(SPANISH, "separador");
        separador.setLocalizedLabel(ENGLISH, "separator");
        separador.setLocalizedLabel(SPANISH, "separador");
        separador.setLocalizedDescription(ENGLISH, "character used to separate fields in the CSV file");
        separador.setLocalizedDescription(SPANISH, "carácter utilizado para separar los campos en el archivo CSV");
        separador.setDefaultValue(";");
        separador.setInitialValue(";");
        /**/
        comillas.setLocalizedAnchoredLabel(ENGLISH, "quotes");
        comillas.setLocalizedAnchoredLabel(SPANISH, "comillas");
        comillas.setLocalizedLabel(ENGLISH, "quotes");
        comillas.setLocalizedLabel(SPANISH, "comillas");
        comillas.setLocalizedDescription(ENGLISH, "character used to enclose field values in the CSV file");
        comillas.setLocalizedDescription(SPANISH, "carácter utilizado para encerrar los valores de los campos en el archivo CSV");
        comillas.setDefaultValue("\"");
        comillas.setInitialValue("\"");
        /**/
        omitirPrimeraLinea.setLocalizedAnchorLabel(ENGLISH, "options");
        omitirPrimeraLinea.setLocalizedAnchorLabel(SPANISH, "opciones");
        omitirPrimeraLinea.setLocalizedAnchoredLabel(ENGLISH, "skip first line");
        omitirPrimeraLinea.setLocalizedAnchoredLabel(SPANISH, "omitir primera línea");
        omitirPrimeraLinea.setLocalizedLabel(ENGLISH, "skip first line");
        omitirPrimeraLinea.setLocalizedLabel(SPANISH, "omitir primera línea");
        omitirPrimeraLinea.setLocalizedDescription(ENGLISH, "skip the first line because it contains the field names of the remaining lines");
        omitirPrimeraLinea.setLocalizedDescription(SPANISH, "omitir la primera línea porque contiene los nombres de los campos del resto de las líneas");
        omitirPrimeraLinea.setDefaultValue(false);
        omitirPrimeraLinea.setInitialValue(false);
        /**/
        actualizarFilas.setLocalizedAnchoredLabel(ENGLISH, "update rows");
        actualizarFilas.setLocalizedAnchoredLabel(SPANISH, "actualizar filas");
        actualizarFilas.setLocalizedLabel(ENGLISH, "update rows");
        actualizarFilas.setLocalizedLabel(SPANISH, "actualizar filas");
        actualizarFilas.setLocalizedDescription(ENGLISH, "update rows that already exist");
        actualizarFilas.setLocalizedDescription(SPANISH, "actualizar las filas que ya existen");
        actualizarFilas.setDefaultValue(false);
        actualizarFilas.setInitialValue(false);
        /**/
        agregarFilas.setLocalizedAnchoredLabel(ENGLISH, "add rows");
        agregarFilas.setLocalizedAnchoredLabel(SPANISH, "agregar filas");
        agregarFilas.setLocalizedLabel(ENGLISH, "add rows");
        agregarFilas.setLocalizedLabel(SPANISH, "agregar filas");
        agregarFilas.setLocalizedDescription(ENGLISH, "add rows that do not exist");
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
        lineasArchivo.setLocalizedAnchorLabel(ENGLISH, "lines");
        lineasArchivo.setLocalizedAnchorLabel(SPANISH, "líneas");
        lineasArchivo.setLocalizedAnchoredLabel(ENGLISH, "expected");
        lineasArchivo.setLocalizedAnchoredLabel(SPANISH, "esperadas");
        lineasArchivo.setLocalizedLabel(ENGLISH, "expected lines");
        lineasArchivo.setLocalizedLabel(SPANISH, "líneas esperadas");
        lineasArchivo.setLocalizedDescription(ENGLISH, "number of lines the file should have, not counting the header line with the field names"
            + "; 0 to skip validation of the number of lines in the file");
        lineasArchivo.setLocalizedDescription(SPANISH, "cantidad de líneas que debería tener el archivo, sin contar la línea de encabezado con los nombres de los campos"
            + "; 0 para no validar la cantidad de líneas en el archivo");
        /**/
        lineasArchivo.setDefaultValue(0);
        lineasArchivo.setInitialValue(0);
        /**/
        lineasLote.setLocalizedAnchoredLabel(ENGLISH, "per batch");
        lineasLote.setLocalizedAnchoredLabel(SPANISH, "por lote");
        lineasLote.setLocalizedLabel(ENGLISH, "lines per batch");
        lineasLote.setLocalizedLabel(SPANISH, "lineas por lote");
        lineasLote.setLocalizedDescription(ENGLISH, "number of lines grouped for batch commit"
            + "; 0 to commit only after all lines in the file have been processed"
        );
        lineasLote.setLocalizedDescription(SPANISH, "cantidad de líneas agrupadas para confirmar en lote"
            + "; 0 para confirmar solo al terminar de procesar todas las líneas del archivo"
        );
        lineasLote.setDefaultValue(0);
        lineasLote.setInitialValue(0);
        /**/
        lineasLeidas.setLocalizedAnchoredLabel(ENGLISH, "read");
        lineasLeidas.setLocalizedAnchoredLabel(SPANISH, "leídas");
        lineasLeidas.setLocalizedLabel(ENGLISH, "read lines");
        lineasLeidas.setLocalizedLabel(SPANISH, "líneas leídas");
        lineasLeidas.setLocalizedDescription(ENGLISH, "number of lines read");
        lineasLeidas.setLocalizedDescription(SPANISH, "cantidad de líneas leídas");
        lineasLeidas.setDefaultValue(0);
        lineasLeidas.setInitialValue(0);
        /**/
        lineasValidas.setLocalizedAnchoredLabel(ENGLISH, "valid");
        lineasValidas.setLocalizedAnchoredLabel(SPANISH, "válidas");
        lineasValidas.setLocalizedLabel(ENGLISH, "valid lines");
        lineasValidas.setLocalizedLabel(SPANISH, "líneas válidas");
        lineasValidas.setLocalizedDescription(ENGLISH, "number of lines without errors");
        lineasValidas.setLocalizedDescription(SPANISH, "cantidad de líneas sin errores");
        lineasValidas.setDefaultValue(0);
        lineasValidas.setInitialValue(0);
        /**/
        lineasInvalidas.setLocalizedAnchoredLabel(ENGLISH, "invalid");
        lineasInvalidas.setLocalizedAnchoredLabel(SPANISH, "inválidas");
        lineasInvalidas.setLocalizedLabel(ENGLISH, "invalid lines");
        lineasInvalidas.setLocalizedLabel(SPANISH, "líneas inválidas");
        lineasInvalidas.setLocalizedDescription(ENGLISH, "number of lines with errors");
        lineasInvalidas.setLocalizedDescription(SPANISH, "cantidad de líneas con errores");
        lineasInvalidas.setDefaultValue(0);
        lineasInvalidas.setInitialValue(0);
        /**/
        lineasOmitidas.setLocalizedAnchoredLabel(ENGLISH, "skipped");
        lineasOmitidas.setLocalizedAnchoredLabel(SPANISH, "omitidas");
        lineasOmitidas.setLocalizedLabel(ENGLISH, "skipped lines");
        lineasOmitidas.setLocalizedLabel(SPANISH, "líneas omitidas");
        lineasOmitidas.setLocalizedDescription(ENGLISH, "number of skipped (not processed) lines");
        lineasOmitidas.setLocalizedDescription(SPANISH, "cantidad de líneas omitidas (no procesadas)");
        lineasOmitidas.setDefaultValue(0);
        lineasOmitidas.setInitialValue(0);
        /**/
        lineasConfirmadas.setLocalizedAnchoredLabel(ENGLISH, "committed");
        lineasConfirmadas.setLocalizedAnchoredLabel(SPANISH, "confirmadas");
        lineasConfirmadas.setLocalizedLabel(ENGLISH, "committed lines");
        lineasConfirmadas.setLocalizedLabel(SPANISH, "líneas confirmadas");
        lineasConfirmadas.setLocalizedDescription(ENGLISH, "number of committed lines");
        lineasConfirmadas.setLocalizedDescription(SPANISH, "cantidad de líneas confirmadas");
        lineasConfirmadas.setDefaultValue(0);
        lineasConfirmadas.setInitialValue(0);
        /**/
        lineasDescartadas.setLocalizedAnchoredLabel(ENGLISH, "discarded");
        lineasDescartadas.setLocalizedAnchoredLabel(SPANISH, "descartadas");
        lineasDescartadas.setLocalizedLabel(ENGLISH, "discarded lines");
        lineasDescartadas.setLocalizedLabel(SPANISH, "líneas descartadas");
        lineasDescartadas.setLocalizedDescription(ENGLISH, "number of committed lines");
        lineasDescartadas.setLocalizedDescription(SPANISH, "cantidad de líneas descartadas");
        lineasDescartadas.setDefaultValue(0);
        lineasDescartadas.setInitialValue(0);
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

}
