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
package meta.entidad.comun.auditoria;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;

import static adalid.core.AbstractArtifact.ENGLISH;
import static adalid.core.AbstractArtifact.SPANISH;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.OPERATION, resourceGender = ResourceGender.MASCULINE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE, sortOption = SortOption.DESC)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.TRUE, responsiveMode = TableResponsiveMode.PRIORITY)
@EntityDetailView(enabled = Kleenean.TRUE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
public class RastroProcesoNativo extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public RastroProcesoNativo(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        /**/
        setSerializableField(false);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroProcesoNativo's attributes">
        setLocalizedLabel(ENGLISH, "active native process audit trail");
        setLocalizedLabel(SPANISH, "rastro de auditoría de proceso nativo activo");
        setLocalizedShortLabel(ENGLISH, "active native process");
        setLocalizedShortLabel(SPANISH, "proceso nativo activo");
        setLocalizedCollectionLabel(ENGLISH, "Active Native Process Audit Trails");
        setLocalizedCollectionLabel(SPANISH, "Rastros de Auditoría de Procesos Nativos Activos");
        setLocalizedCollectionShortLabel(ENGLISH, "Active Native Processes");
        setLocalizedCollectionShortLabel(SPANISH, "Procesos Nativos Activos");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Active Native Process Audit Trails") + " represents an "
            + "audit trail of an operation executed by a native process that is still active"
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Rastros de Auditoría de Procesos Nativos") + " representa un "
            + "rastro de auditoría de una operación ejecutada por un proceso nativo que aún está activo"
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "audit trail of an operation executed by a native process");
        setLocalizedShortDescription(SPANISH, "rastro de auditoría de una operación ejecutada por un proceso nativo");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE)
    public TimestampProperty fechaHoraInicioEjecucion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty idProcesoNativo;

    @ColumnField(nullable = Kleenean.FALSE)
    @StringField(maxLength = 256)
    @PropertyField(table = Kleenean.TRUE)
    public StringProperty nodoProcesoNativo;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE)
    public TipoRastroAuditoria tipoRastro;

//  do not add a foreign-key referring to RastroInforme
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @OneToOne(navigability = Navigability.UNIDIRECTIONAL, detailView = Kleenean.TRUE)
    @PropertyField(table = Kleenean.FALSE, hiddenWhenNull = Kleenean.TRUE)
    public RastroInforme rastroInforme;

//  do not add a foreign-key referring to RastroProceso
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @OneToOne(navigability = Navigability.UNIDIRECTIONAL, detailView = Kleenean.TRUE)
    @PropertyField(table = Kleenean.FALSE, hiddenWhenNull = Kleenean.TRUE)
    public RastroProceso rastroProceso;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        fechaHoraInicioEjecucion.setLocalizedLabel(ENGLISH, "start");
        fechaHoraInicioEjecucion.setLocalizedLabel(SPANISH, "inicio");
        /**/
        idProcesoNativo.setLocalizedLabel(ENGLISH, "native process");
        idProcesoNativo.setLocalizedLabel(SPANISH, "proceso nativo");
        /**/
        nodoProcesoNativo.setLocalizedDescription(ENGLISH, "The unique identifier of the server or instance where the native process is running");
        nodoProcesoNativo.setLocalizedDescription(SPANISH, "El identificador único del servidor o instancia donde se está ejecutando el proceso nativo");
        nodoProcesoNativo.setLocalizedLabel(ENGLISH, "node");
        nodoProcesoNativo.setLocalizedLabel(SPANISH, "nodo");
        /**/
    }

    protected Cancelar cancelar;

    @OperationClass(access = OperationAccess.PRIVATE, confirmation = Kleenean.TRUE)
    @ProcessOperationClass(builtIn = true)
    public class Cancelar extends ProcessOperation {

        @InstanceReference
        protected RastroProcesoNativo proceso;

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of Cancelar's attributes">
            /**/
            setLocalizedLabel(ENGLISH, "cancel");
            setLocalizedLabel(SPANISH, "cancelar");
            /**/
            setLocalizedDescription(ENGLISH, "cancel the native process");
            setLocalizedDescription(SPANISH, "cancelar el proceso nativo");
            /**/
            setLocalizedSuccessMessage(ENGLISH, "the native process was cancelled");
            setLocalizedSuccessMessage(SPANISH, "el proceso nativo fue cancelado");
            /**/
            // </editor-fold>
        }

    }

}
