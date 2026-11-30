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
        setLocalizedLabel(ENGLISH, "imported file line or node");
        setLocalizedLabel(SPANISH, "línea o nodo de archivo importado");
        setLocalizedShortLabel(ENGLISH, "line or node");
        setLocalizedShortLabel(SPANISH, "línea o nodo");
        setLocalizedCollectionLabel(ENGLISH, "Imported File Lines or Nodes");
        setLocalizedCollectionLabel(SPANISH, "Líneas o Nodos de Archivo Importado");
        setLocalizedCollectionShortLabel(ENGLISH, "Lines or Nodes");
        setLocalizedCollectionShortLabel(SPANISH, "Líneas o Nodos");
        setLocalizedCollectionLabel(ENGLISH, archivo, "Lines or Nodes by File");
        setLocalizedCollectionLabel(SPANISH, archivo, "Líneas o Nodos por Archivo");
        setLocalizedCollectionShortLabel(ENGLISH, archivo, "Lines or Nodes");
        setLocalizedCollectionShortLabel(SPANISH, archivo, "Líneas o Nodos");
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
    @StringField(maxLength = Project.STRING_FIELD_MAX_LENGTH)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public StringProperty texto;

    @StringField(maxLength = Project.STRING_FIELD_MAX_LENGTH)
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
        linea.setLocalizedLabel(ENGLISH, "line or node number");
        linea.setLocalizedLabel(SPANISH, "número de línea o nodo");
        linea.setLocalizedShortLabel(ENGLISH, "line or node");
        linea.setLocalizedShortLabel(SPANISH, "línea o nodo");
        /**/
        texto.setLocalizedLabel(ENGLISH, "text");
        texto.setLocalizedLabel(SPANISH, "texto");
        texto.setLocalizedDescription(ENGLISH, "content of the imported file line or node");
        texto.setLocalizedDescription(SPANISH, "contenido de la línea o nodo del archivo importado");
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

    @Override
    protected void settleFilters() {
        super.settleFilters();
        setMasterDetailFilter(archivo.txt);
    }

}
