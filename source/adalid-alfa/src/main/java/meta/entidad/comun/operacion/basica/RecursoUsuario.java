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
package meta.entidad.comun.operacion.basica;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.comun.configuracion.basica.Pagina;
import meta.entidad.comun.configuracion.basica.TipoFuncion;
import meta.entidad.comun.control.acceso.Usuario;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.OPERATION, resourceGender = ResourceGender.MASCULINE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.FALSE, access = OperationAccess.PRIVATE)
@EntityInsertOperation(enabled = Kleenean.FALSE, access = OperationAccess.PRIVATE)
@EntityUpdateOperation(enabled = Kleenean.FALSE, access = OperationAccess.PRIVATE)
@EntityDeleteOperation(enabled = Kleenean.FALSE, access = OperationAccess.PRIVATE)
@EntityTableView(enabled = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.FALSE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
public class RecursoUsuario extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public RecursoUsuario(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of RecursoUsuario's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "recent record");
        setLocalizedLabel(SPANISH, "registro reciente");
        setLocalizedCollectionLabel(ENGLISH, "Recent Records");
        setLocalizedCollectionLabel(SPANISH, "Registros Recientes");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Recent Records") + " represents a "
            + "record recently accessed or modified by an application user."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Registros Recientes") + " representa un "
            + "registro recientemente consultado o modificado por un usuario de la aplicación."
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "recent record of an application user");
        setLocalizedShortDescription(SPANISH, "registro reciente de un usuario de la aplicación");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(view = MasterDetailView.NONE)
    public Usuario usuario;

    @ColumnField(nullable = Kleenean.FALSE)
    @ManyToOne(view = MasterDetailView.NONE)
    public Pagina pagina;

    @ColumnField(nullable = Kleenean.FALSE)
    @StringField(maxLength = 100)
    public StringProperty codigoPagina;

    @ColumnField(nullable = Kleenean.FALSE)
    @StringField(maxLength = 100)
    public StringProperty codigoClaseRecurso;

    @ColumnField(nullable = Kleenean.FALSE)
    public LongProperty idRecurso;

    @ColumnField(nullable = Kleenean.TRUE)
    @StringField(maxLength = 100)
    public StringProperty codigoRecurso;

    @ColumnField(nullable = Kleenean.TRUE)
    @StringField(maxLength = 200)
    public StringProperty nombreRecurso;

    @ColumnField(nullable = Kleenean.FALSE)
    @ManyToOne(view = MasterDetailView.NONE)
    public TipoFuncion tipoFuncion;

    @ColumnField(nullable = Kleenean.FALSE)
    public TimestampProperty fechaHora;

    @ColumnField(nullable = Kleenean.FALSE)
    public BooleanProperty anclado;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        /**/
        pagina.setLocalizedLabel(ENGLISH, "resource page");
        pagina.setLocalizedLabel(SPANISH, "página del recurso");
        /**/
        codigoPagina.setLocalizedLabel(ENGLISH, "page code");
        codigoPagina.setLocalizedLabel(SPANISH, "código de la página");
        /**/
        codigoClaseRecurso.setLocalizedLabel(ENGLISH, "resource class code");
        codigoClaseRecurso.setLocalizedLabel(SPANISH, "código de la clase de recurso");
        /**/
        idRecurso.setLocalizedLabel(ENGLISH, "resource id");
        idRecurso.setLocalizedLabel(SPANISH, "id del recurso");
        /**/
        codigoRecurso.setLocalizedLabel(ENGLISH, "resource code");
        codigoRecurso.setLocalizedLabel(SPANISH, "código del recurso");
        /**/
        nombreRecurso.setLocalizedLabel(ENGLISH, "resource name");
        nombreRecurso.setLocalizedLabel(SPANISH, "nombre del recurso");
        /**/
        tipoFuncion.setLocalizedLabel(ENGLISH, "function type");
        tipoFuncion.setLocalizedLabel(SPANISH, "tipo de función");
        /**/
        fechaHora.setLocalizedLabel(ENGLISH, "date/time");
        fechaHora.setLocalizedLabel(SPANISH, "fecha/hora");
        fechaHora.setDefaultValue(CURRENT_TIMESTAMP);
        fechaHora.setInitialValue(CURRENT_TIMESTAMP);
        /**/
        anclado.setLocalizedLabel(ENGLISH, "pinned");
        anclado.setLocalizedLabel(SPANISH, "anclado");
        anclado.setDefaultValue(false);
        anclado.setInitialValue(false);
        /**/
    }

}
