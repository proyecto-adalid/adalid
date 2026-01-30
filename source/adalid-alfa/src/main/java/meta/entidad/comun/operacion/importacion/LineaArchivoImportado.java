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
import meta.entidad.comun.configuracion.basica.SeveridadMensaje;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
public class LineaArchivoImportado extends PersistentEntityBase {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public LineaArchivoImportado(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "imported file line");
        setLocalizedLabel(SPANISH, "línea de archivo importado");
        setLocalizedShortLabel(ENGLISH, "line");
        setLocalizedShortLabel(SPANISH, "línea");
        setLocalizedCollectionLabel(ENGLISH, "Imported File Lines");
        setLocalizedCollectionLabel(SPANISH, "Líneas de Archivo Importado");
        setLocalizedCollectionShortLabel(ENGLISH, "Lines");
        setLocalizedCollectionShortLabel(SPANISH, "Líneas");
        setLocalizedCollectionLabel(ENGLISH, archivo, "Lines by File");
        setLocalizedCollectionLabel(SPANISH, archivo, "Líneas por Archivo");
        setLocalizedCollectionShortLabel(ENGLISH, archivo, "Lines");
        setLocalizedCollectionShortLabel(SPANISH, archivo, "Líneas");
        /**/
    }

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(navigability = Navigability.BIDIRECTIONAL, view = MasterDetailView.TABLE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.TRUE)
    public ArchivoImportado archivo;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.TRUE)
    public IntegerProperty linea;

    @ColumnField(nullable = Kleenean.FALSE)
    @StringField(maxLength = Constants.MAX_STRING_LENGTH)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public StringProperty texto;

    @StringField(maxLength = Constants.MAX_STRING_LENGTH)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public StringProperty observaciones;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 5, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public SeveridadMensaje severidad;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        setOrderBy(archivo, linea);
        /**/
        linea.setLocalizedLabel(ENGLISH, "line number");
        linea.setLocalizedLabel(SPANISH, "número de línea");
        linea.setLocalizedShortLabel(ENGLISH, "line");
        linea.setLocalizedShortLabel(SPANISH, "línea");
        /**/
        texto.setLocalizedLabel(ENGLISH, "text");
        texto.setLocalizedLabel(SPANISH, "texto");
        texto.setLocalizedDescription(ENGLISH, "content of the imported file line");
        texto.setLocalizedDescription(SPANISH, "contenido de la línea del archivo importado");
        /**/
        observaciones.setLocalizedLabel(ENGLISH, "remarks");
        observaciones.setLocalizedLabel(SPANISH, "observaciones");
        observaciones.setLocalizedDescription(ENGLISH, "optional remarks or comments");
        observaciones.setLocalizedDescription(SPANISH, "observaciones o comentarios opcionales");
        /**/
        severidad.setDefaultValue(severidad.INFORMATIVO);
        severidad.setInitialValue(severidad.INFORMATIVO);
        severidad.setLocalizedLabel(ENGLISH, "severity");
        severidad.setLocalizedLabel(SPANISH, "severidad");
        /**/
    }

}
