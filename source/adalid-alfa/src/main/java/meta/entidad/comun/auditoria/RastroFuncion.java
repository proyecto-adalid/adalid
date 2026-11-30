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
import adalid.core.page.format.*;
import adalid.core.parameters.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.comun.configuracion.basica.CondicionEjeFun;
import meta.entidad.comun.configuracion.basica.Funcion;
import meta.entidad.comun.configuracion.basica.TipoFuncion;
import meta.entidad.comun.control.acceso.Usuario;
import meta.entidad.comun.operacion.basica.RecursoValor;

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
@EntityConsoleView(enabled = Kleenean.TRUE)
@EntityTriggers(afterValue = Kleenean.TRUE)
@EntityWarnings(aboutBusinessKey = Kleenean.FALSE)
public class RastroFuncion extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public RastroFuncion(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @PrimaryKey
    @PropertyField(hidden = Kleenean.FALSE, detail = Kleenean.TRUE, heading = Kleenean.TRUE)
    public LongProperty id;

    @ColumnField(nullable = Kleenean.FALSE, indexed = Kleenean.TRUE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.TRUE, search = Kleenean.TRUE, heading = Kleenean.FALSE, overlay = Kleenean.TRUE)
    public TimestampProperty fechaHoraEjecucion;

    @OwnerProperty
    @SegmentProperty
    @ColumnField(nullable = Kleenean.TRUE)
//  20231209: remove foreign-key referring to Usuario because it might cause ARJUNA012117 and/or ARJUNA012121
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.FALSE, export = Kleenean.FALSE, report = Kleenean.FALSE, heading = Kleenean.FALSE, overlay = Kleenean.FALSE, search = Kleenean.FALSE, filter = Kleenean.FALSE, column = Kleenean.FALSE) // hidden until 02/11/2024
    @QueryMapping(mapKeyProperties = Kleenean.FALSE)
    public Usuario usuario;

    @ColumnField(indexed = Kleenean.TRUE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    @StringField(maxLength = MAX_EMAIL_ADDRESS_LENGTH, displayLength = 36) // maxLength = 36 until 01/12/2023
    public StringProperty codigoUsuario;

    @ColumnField(indexed = Kleenean.TRUE)
    @PropertyField(table = Kleenean.FALSE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE, overlay = Kleenean.TRUE, anchor = "codigoUsuario", anchorType = AnchorType.INLINE)
    @StringField(maxLength = 100)
    public StringProperty nombreUsuario;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(table = Kleenean.FALSE)
    @StringField(maxLength = 40) // IPv4: Máximo de 15 caracteres (con puntos incluidos); IPv6: Máximo de 39 caracteres (con dos puntos incluidos)
    public StringProperty direccionIp;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(table = Kleenean.FALSE, hiddenWhenNull = Kleenean.TRUE)
    @StringField(maxLength = Project.URL_PROPERTY_MAX_LENGTH)
    public StringProperty localizador;

//  20171213: remove foreign-key referring to Funcion
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(table = Kleenean.FALSE, export = Kleenean.FALSE, report = Kleenean.FALSE, heading = Kleenean.FALSE, overlay = Kleenean.FALSE, search = Kleenean.FALSE, filter = Kleenean.FALSE, column = Kleenean.FALSE) // hidden until 11/01/2025
    @QueryMapping(mapKeyProperties = Kleenean.FALSE)
    public Funcion funcion;

    @ColumnField(indexed = Kleenean.TRUE)
    @PropertyField(table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    @StringField(maxLength = 200)
    public StringProperty codigoFuncion;

    @ColumnField(indexed = Kleenean.TRUE)
    @PropertyField(table = Kleenean.FALSE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE, overlay = Kleenean.TRUE, anchor = "codigoFuncion", anchorType = AnchorType.INLINE)
    @StringField(maxLength = 200)
    public StringProperty nombreFuncion;

    @ColumnField(calculable = Kleenean.TRUE)
    @PropertyField(hiddenWhenNull = Kleenean.TRUE, table = Kleenean.FALSE)
    @StringField(maxLength = 0)
    public StringProperty descripcionFuncion;

    @UniformResourceLocator(urlType = UrlType.INTERNAL, urlDisplayType = UrlDisplayType.BUTTON)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.FALSE, search = Kleenean.FALSE, headertextless = Kleenean.TRUE)
    public StringProperty paginaFuncion;

    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(search = Kleenean.TRUE)
    public TipoFuncion tipoFuncion;

    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty idClaseRecursoValor;

    @ColumnField(indexed = Kleenean.TRUE)
    @PropertyField(search = Kleenean.TRUE)
    @StringField(maxLength = 100)
    public StringProperty codigoClaseRecursoValor;

    @ColumnField(indexed = Kleenean.TRUE)
    @PropertyField(search = Kleenean.TRUE, heading = Kleenean.FALSE, overlay = Kleenean.TRUE, anchor = "codigoClaseRecursoValor", anchorType = AnchorType.INLINE)
    @StringField(maxLength = 100)
    public StringProperty nombreClaseRecursoValor;

    @ColumnField(nullable = Kleenean.TRUE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(hidden = Kleenean.TRUE)
    public RecursoValor recursoValor;

    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty idRecurso;

    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty versionRecurso;

    @ColumnField(indexed = Kleenean.FALSE)
    @PropertyField(responsivePriority = 5, hiddenWhenNull = Kleenean.TRUE, table = Kleenean.TRUE, report = Kleenean.TRUE, search = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public StringProperty codigoRecurso;

    @ColumnField(indexed = Kleenean.FALSE)
    @PropertyField(table = Kleenean.FALSE, hiddenWhenNull = Kleenean.TRUE, report = Kleenean.TRUE, search = Kleenean.TRUE, overlay = Kleenean.TRUE, anchor = "codigoRecurso", anchorType = AnchorType.INLINE)
    public StringProperty nombreRecurso;

    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty idPropietarioRecurso;

    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty idSegmentoRecurso;

    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty idSelectRecurso;

    @UniformResourceLocator(urlType = UrlType.INTERNAL, urlDisplayType = UrlDisplayType.BUTTON)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.FALSE, search = Kleenean.FALSE, headertextless = Kleenean.TRUE)
    public StringProperty paginaRecurso;

    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public CondicionEjeFun condicionEjeFun;

    @StringField(maxLength = 0)
    public StringProperty descripcionError;

//  do not add a foreign-key referring to RastroProceso
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @OneToOne(navigability = Navigability.UNIDIRECTIONAL, detailView = Kleenean.TRUE)
    public RastroProceso rastroProceso;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // since 11/11/2025
        setSerializableField(false);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroFuncion's attributes">
        setLocalizedLabel(ENGLISH, "function audit trail");
        setLocalizedLabel(SPANISH, "rastro de auditoría de función");
        setLocalizedShortLabel(ENGLISH, "function trail");
        setLocalizedShortLabel(SPANISH, "rastro de función");
        setLocalizedCollectionLabel(ENGLISH, "Function Audit Trails");
        setLocalizedCollectionLabel(SPANISH, "Rastros de Auditoría de Funciones");
        setLocalizedCollectionShortLabel(ENGLISH, "Function Trails");
        setLocalizedCollectionShortLabel(SPANISH, "Rastros de Funciones");
        /**/
        setLocalizedCollectionLabel(ENGLISH, rastroProceso, "Function Audit Trail");
        setLocalizedCollectionLabel(SPANISH, rastroProceso, "Rastro de Auditoría de Función");
        setLocalizedCollectionShortLabel(ENGLISH, rastroProceso, "Function Trail");
        setLocalizedCollectionShortLabel(SPANISH, rastroProceso, "Rastro de Función");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Function Audit Trails") + " represents an "
            + "audit trail of the execution of CRUD operations and business processes."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Rastros de Auditoría de Funciones") + " representa un "
            + "rastro de auditoría de la ejecución de operaciones de registro y procesos de negocio."
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "audit trail of the execution of CRUD operations and business processes");
        setLocalizedShortDescription(SPANISH, "rastro de auditoría de la ejecución de operaciones de registro y procesos de negocio");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        fechaHoraEjecucion.setInitialValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        fechaHoraEjecucion.setDefaultValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
        /**/
        descripcionFuncion.setCalculableValueExpression(funcion.descripcionFuncion);
        /**/
        condicionEjeFun.setInitialValue(condicionEjeFun.EJECUTADO_SIN_ERRORES);
        condicionEjeFun.setDefaultValue(condicionEjeFun.EJECUTADO_SIN_ERRORES);
        /*
        RastroUtils.setGraphicImageExpressions(condicionEjeFun);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroFuncion's properties">
        /**/
        fechaHoraEjecucion.setLocalizedDescription(ENGLISH, "date and time of the function execution");
        fechaHoraEjecucion.setLocalizedDescription(SPANISH, "fecha y hora de la ejecución de la función");
        fechaHoraEjecucion.setLocalizedLabel(ENGLISH, "timestamp");
        fechaHoraEjecucion.setLocalizedLabel(SPANISH, "fecha y hora");
        /**/
        usuario.setLocalizedDescription(ENGLISH, "user who executed the function");
        usuario.setLocalizedDescription(SPANISH, "usuario que ejecutó la función");
        usuario.setLocalizedShortDescription(ENGLISH, "user who executed the function");
        usuario.setLocalizedShortDescription(SPANISH, "usuario que ejecutó la función");
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        /**/
        codigoUsuario.setLocalizedDescription(ENGLISH, "code of the user who executed the function");
        codigoUsuario.setLocalizedDescription(SPANISH, "código del usuario que ejecutó la función");
        codigoUsuario.setLocalizedLabel(ENGLISH, "user code");
        codigoUsuario.setLocalizedLabel(SPANISH, "código del usuario");
        codigoUsuario.setLocalizedColumnHeader(ENGLISH, "user");
        codigoUsuario.setLocalizedColumnHeader(SPANISH, "usuario");
        codigoUsuario.setLocalizedAnchorLabel(ENGLISH, "user");
        codigoUsuario.setLocalizedAnchorLabel(SPANISH, "usuario");
        codigoUsuario.setLocalizedAnchoredLabel(ENGLISH, "code");
        codigoUsuario.setLocalizedAnchoredLabel(SPANISH, "código");
        /**/
        nombreUsuario.setLocalizedDescription(ENGLISH, "name of the user who executed the function");
        nombreUsuario.setLocalizedDescription(SPANISH, "nombre del usuario que ejecutó la función");
        nombreUsuario.setLocalizedLabel(ENGLISH, "user name");
        nombreUsuario.setLocalizedLabel(SPANISH, "nombre del usuario");
        nombreUsuario.setLocalizedAnchoredLabel(ENGLISH, "name");
        nombreUsuario.setLocalizedAnchoredLabel(SPANISH, "nombre");
        /**/
        direccionIp.setLocalizedDescription(ENGLISH, "IP address");
        direccionIp.setLocalizedDescription(SPANISH, "dirección IP");
        direccionIp.setLocalizedLabel(ENGLISH, "IP");
        direccionIp.setLocalizedLabel(SPANISH, "IP");
        /**/
        localizador.setLocalizedDescription(ENGLISH, "request URI/URL");
        localizador.setLocalizedDescription(SPANISH, "URI/URL de la solicitud");
        localizador.setLocalizedLabel(ENGLISH, "URI/URL");
        localizador.setLocalizedLabel(SPANISH, "URI/URL");
        /**/
        funcion.setLocalizedDescription(ENGLISH, "executed function");
        funcion.setLocalizedDescription(SPANISH, "función ejecutada");
        funcion.setLocalizedShortDescription(ENGLISH, "executed function");
        funcion.setLocalizedShortDescription(SPANISH, "función ejecutada");
        funcion.setLocalizedLabel(ENGLISH, "function");
        funcion.setLocalizedLabel(SPANISH, "función");
        /**/
        tipoFuncion.setLocalizedDescription(ENGLISH, "type of the function");
        tipoFuncion.setLocalizedDescription(SPANISH, "tipo de la función");
        tipoFuncion.setLocalizedShortDescription(ENGLISH, "type of the function");
        tipoFuncion.setLocalizedShortDescription(SPANISH, "tipo de la función");
        tipoFuncion.setLocalizedLabel(ENGLISH, "function type");
        tipoFuncion.setLocalizedLabel(SPANISH, "tipo de función");
        /**/
        codigoFuncion.setLocalizedDescription(ENGLISH, "code of the executed function");
        codigoFuncion.setLocalizedDescription(SPANISH, "código de la función ejecutada");
        codigoFuncion.setLocalizedLabel(ENGLISH, "function code");
        codigoFuncion.setLocalizedLabel(SPANISH, "código de la función");
        codigoFuncion.setLocalizedColumnHeader(ENGLISH, "function");
        codigoFuncion.setLocalizedColumnHeader(SPANISH, "función");
        codigoFuncion.setLocalizedAnchorLabel(ENGLISH, "function");
        codigoFuncion.setLocalizedAnchorLabel(SPANISH, "función");
        codigoFuncion.setLocalizedAnchoredLabel(ENGLISH, "code");
        codigoFuncion.setLocalizedAnchoredLabel(SPANISH, "código");
        /**/
        nombreFuncion.setLocalizedDescription(ENGLISH, "name of the function");
        nombreFuncion.setLocalizedDescription(SPANISH, "nombre de la función");
        nombreFuncion.setLocalizedLabel(ENGLISH, "function name");
        nombreFuncion.setLocalizedLabel(SPANISH, "nombre de la función");
        nombreFuncion.setLocalizedAnchoredLabel(ENGLISH, "name");
        nombreFuncion.setLocalizedAnchoredLabel(SPANISH, "nombre");
        /**/
        descripcionFuncion.setLocalizedDescription(ENGLISH, "description of the function");
        descripcionFuncion.setLocalizedDescription(SPANISH, "descripción de la función");
        descripcionFuncion.setLocalizedLabel(ENGLISH, "function description");
        descripcionFuncion.setLocalizedLabel(SPANISH, "descripción de la función");
        /**/
        paginaFuncion.setLocalizedDescription(ENGLISH, "hyperlink to open the page to execute the function");
        paginaFuncion.setLocalizedDescription(SPANISH, "hipervínculo para abrir la página para ejecutar la función");
        paginaFuncion.setLocalizedLabel(ENGLISH, "function page");
        paginaFuncion.setLocalizedLabel(SPANISH, "página de la función");
        paginaFuncion.setLocalizedTooltip(ENGLISH, "open the function's processing page");
        paginaFuncion.setLocalizedTooltip(SPANISH, "abrir la página de procesamiento de la función");
        /**/
        idClaseRecursoValor.setLocalizedDescription(ENGLISH, "resource class of the function");
        idClaseRecursoValor.setLocalizedDescription(SPANISH, "clase de recurso de la función");
        idClaseRecursoValor.setLocalizedLabel(ENGLISH, "resource class");
        idClaseRecursoValor.setLocalizedLabel(SPANISH, "clase de recurso");
        /**/
        codigoClaseRecursoValor.setLocalizedDescription(ENGLISH, "code of the resource class of the function");
        codigoClaseRecursoValor.setLocalizedDescription(SPANISH, "código de la clase de recurso de la función");
        codigoClaseRecursoValor.setLocalizedLabel(ENGLISH, "resource class code");
        codigoClaseRecursoValor.setLocalizedLabel(SPANISH, "código de la clase de recurso");
        codigoClaseRecursoValor.setLocalizedColumnHeader(ENGLISH, "resource class");
        codigoClaseRecursoValor.setLocalizedColumnHeader(SPANISH, "clase de recurso");
        codigoClaseRecursoValor.setLocalizedAnchorLabel(ENGLISH, "resource class");
        codigoClaseRecursoValor.setLocalizedAnchorLabel(SPANISH, "clase de recurso");
        codigoClaseRecursoValor.setLocalizedAnchoredLabel(ENGLISH, "code");
        codigoClaseRecursoValor.setLocalizedAnchoredLabel(SPANISH, "código");
        /**/
        nombreClaseRecursoValor.setLocalizedDescription(ENGLISH, "name of the resource class of the function");
        nombreClaseRecursoValor.setLocalizedDescription(SPANISH, "nombre de la clase de recurso de la función");
        nombreClaseRecursoValor.setLocalizedLabel(ENGLISH, "resource class name");
        nombreClaseRecursoValor.setLocalizedLabel(SPANISH, "nombre de la clase de recurso");
        nombreClaseRecursoValor.setLocalizedAnchoredLabel(ENGLISH, "name");
        nombreClaseRecursoValor.setLocalizedAnchoredLabel(SPANISH, "nombre");
        /**/
        recursoValor.setLocalizedLabel(ENGLISH, "resource");
        recursoValor.setLocalizedLabel(SPANISH, "recurso");
        /**/
        idRecurso.setLocalizedLabel(ENGLISH, "resource");
        idRecurso.setLocalizedLabel(SPANISH, "recurso");
        /**/
        versionRecurso.setLocalizedLabel(ENGLISH, "resource version");
        versionRecurso.setLocalizedLabel(SPANISH, "versión del recurso");
        /**/
        codigoRecurso.setLocalizedDescription(ENGLISH, "code of the resource on which the function was executed");
        codigoRecurso.setLocalizedDescription(SPANISH, "código del recurso sobre el que se ejecutó la función");
        codigoRecurso.setLocalizedLabel(ENGLISH, "resource code");
        codigoRecurso.setLocalizedLabel(SPANISH, "código del recurso");
        codigoRecurso.setLocalizedColumnHeader(ENGLISH, "resource");
        codigoRecurso.setLocalizedColumnHeader(SPANISH, "recurso");
        codigoRecurso.setLocalizedAnchorLabel(ENGLISH, "resource");
        codigoRecurso.setLocalizedAnchorLabel(SPANISH, "recurso");
        codigoRecurso.setLocalizedAnchoredLabel(ENGLISH, "code");
        codigoRecurso.setLocalizedAnchoredLabel(SPANISH, "código");
        /**/
        nombreRecurso.setLocalizedDescription(ENGLISH, "name of the resource on which the function was executed");
        nombreRecurso.setLocalizedDescription(SPANISH, "nombre del recurso sobre el que se ejecutó la función");
        nombreRecurso.setLocalizedLabel(ENGLISH, "resource name");
        nombreRecurso.setLocalizedLabel(SPANISH, "nombre del recurso");
        nombreRecurso.setLocalizedAnchoredLabel(ENGLISH, "name");
        nombreRecurso.setLocalizedAnchoredLabel(SPANISH, "nombre");
        /**/
        idPropietarioRecurso.setLocalizedLabel(ENGLISH, "resource owner");
        idPropietarioRecurso.setLocalizedLabel(SPANISH, "propietario del recurso");
        /**/
        idSegmentoRecurso.setLocalizedLabel(ENGLISH, "resource segment");
        idSegmentoRecurso.setLocalizedLabel(SPANISH, "segmento del recurso");
        /**/
        idSelectRecurso.setLocalizedLabel(ENGLISH, "resource select function");
        idSelectRecurso.setLocalizedLabel(SPANISH, "función de selección del recurso");
        /**/
        paginaRecurso.setLocalizedDescription(ENGLISH, "hyperlink to open the page to edit the resource");
        paginaRecurso.setLocalizedDescription(SPANISH, "hipervínculo para abrir la página para editar el recurso");
        paginaRecurso.setLocalizedLabel(ENGLISH, "resource page");
        paginaRecurso.setLocalizedLabel(SPANISH, "página del recurso");
        paginaRecurso.setLocalizedTooltip(ENGLISH, "open the resource's registration page");
        paginaRecurso.setLocalizedTooltip(SPANISH, "abrir la página de registro del recurso");
        /**/
        condicionEjeFun.setLocalizedDescription(ENGLISH, "condition code of the function execution");
        condicionEjeFun.setLocalizedDescription(SPANISH, "código de condición de la ejecución de la función");
        condicionEjeFun.setLocalizedShortDescription(ENGLISH, "condition code of the function execution");
        condicionEjeFun.setLocalizedShortDescription(SPANISH, "código de condición de la ejecución de la función");
        condicionEjeFun.setLocalizedLabel(ENGLISH, "function execution condition");
        condicionEjeFun.setLocalizedLabel(SPANISH, "condición de ejecución de función");
        condicionEjeFun.setLocalizedShortLabel(ENGLISH, "condition");
        condicionEjeFun.setLocalizedShortLabel(SPANISH, "condición");
        /**/
        descripcionError.setLocalizedDescription(ENGLISH, "text describing the result of the function execution");
        descripcionError.setLocalizedDescription(SPANISH, "texto que describe el resultado de la ejecución de la función");
        descripcionError.setLocalizedLabel(ENGLISH, "message");
        descripcionError.setLocalizedLabel(SPANISH, "mensaje");
        /**/
        // </editor-fold>
    }

    /**/
    protected Key ix_rastro_funcion_0001;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        ix_rastro_funcion_0001.setUnique(false);
        ix_rastro_funcion_0001.newKeyField(idClaseRecursoValor, recursoValor);
    }

    /**/
    protected Tab tab110, tab120;

    @Override
    protected void settleTabs() {
        super.settleTabs();
        /**/
        tab110.newTabField(id, rastroProceso, fechaHoraEjecucion,
            usuario, funcion,
            codigoClaseRecursoValor, nombreClaseRecursoValor,
            codigoRecurso, nombreRecurso,
            condicionEjeFun, descripcionError, direccionIp, localizador
        );
        /**/
        tab120.newTabField(codigoUsuario, nombreUsuario, codigoFuncion, nombreFuncion, descripcionFuncion, paginaFuncion, tipoFuncion,
            idClaseRecursoValor, codigoClaseRecursoValor, nombreClaseRecursoValor, // 3
            recursoValor, idRecurso, versionRecurso, codigoRecurso, nombreRecurso, idPropietarioRecurso, idSegmentoRecurso, idSelectRecurso, paginaRecurso // 8
        );
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroFuncion's tabs">
        /**/
        tab110.setLocalizedLabel(ENGLISH, "general");
        tab110.setLocalizedLabel(SPANISH, "general");
        /**/
        tab120.setLocalizedLabel(ENGLISH, "details");
        tab120.setLocalizedLabel(SPANISH, "detalles");
        /**/
        // </editor-fold>
    }

    protected Segment biz, dml, mis, misbiz, misdml;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        biz = tipoFuncion.isIn(
            tipoFuncion.PROCEDIMIENTO_PARAMETROS,
            tipoFuncion.PROCESO
        );
        dml = tipoFuncion.isIn(
            tipoFuncion.CREACION,
            tipoFuncion.MODIFICACION,
            tipoFuncion.ELIMINACION
        );
        /**/
        mis = usuario.id.isEqualTo(CURRENT_USER_ID);
        misbiz = mis.and(biz);
        misdml = mis.and(dml);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroFuncion's expressions">
        /**/
        biz.setLocalizedCollectionLabel(ENGLISH, "Business Procedures and Processes");
        biz.setLocalizedCollectionLabel(SPANISH, "Procedimientos y Procesos de Negocio");
        biz.setLocalizedCollectionShortLabel(ENGLISH, "Business Operations");
        biz.setLocalizedCollectionShortLabel(SPANISH, "Operaciones de Negocio");
        /**/
        dml.setLocalizedCollectionLabel(ENGLISH, "Insert, Update and Delete Operations");
        dml.setLocalizedCollectionLabel(SPANISH, "Operaciones de Creación, Modificación y Eliminación");
        dml.setLocalizedCollectionShortLabel(ENGLISH, "Registration Operations");
        dml.setLocalizedCollectionShortLabel(SPANISH, "Operaciones de Registro");
        /**/
        mis.setLocalizedCollectionLabel(ENGLISH, "Operations executed by the current user");
        mis.setLocalizedCollectionLabel(SPANISH, "Operaciones ejecutadas por el usuario actual");
        mis.setLocalizedCollectionShortLabel(ENGLISH, "My Operations");
        mis.setLocalizedCollectionShortLabel(SPANISH, "Mis Operaciones");
        /**/
        misbiz.setLocalizedCollectionLabel(ENGLISH, "Business Procedures and Processes executed by the current user");
        misbiz.setLocalizedCollectionLabel(SPANISH, "Procedimientos y Procesos de Negocio ejecutados por el usuario actual");
        misbiz.setLocalizedCollectionShortLabel(ENGLISH, "My Business Operations");
        misbiz.setLocalizedCollectionShortLabel(SPANISH, "Mis Operaciones de Negocio");
        /**/
        misdml.setLocalizedCollectionLabel(ENGLISH, "Insert, Update and Delete Operations executed by the current user");
        misdml.setLocalizedCollectionLabel(SPANISH, "Operaciones de Creación, Modificación y Eliminación ejecutadas por el usuario actual");
        misdml.setLocalizedCollectionShortLabel(ENGLISH, "My Registration Operations");
        misdml.setLocalizedCollectionShortLabel(SPANISH, "Mis Operaciones de Registro");
        /**/
        // </editor-fold>
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        addSelectSegment(biz, dml);
        addSelectSegment(mis, true);
        addSelectSegment(misbiz, misdml);
        /**/
        usuario.setRenderingFilter(usuario.id.isNotNull()); // mostrar si, y solo si, el usuario no ha sido eliminado
        /**/
    }

    protected View rastrosPorFuncion;

    protected View rastrosPorUsuario;

    protected View rastrosPorFuncionConOrigen;

    @Override
    protected void settleViews() {
        super.settleViews();
        /**/
        ViewField vf;
        final int controlGroupReportElementsWidth = 720;
        /**/
        rastrosPorFuncion.setPageFormatClass(DefaultPageFormat.class);
        /**/
        vf = rastrosPorFuncion.newControlField(codigoFuncion);
        vf.setPixels(controlGroupReportElementsWidth);
        /**/
        vf = rastrosPorFuncion.newHeadingField(nombreFuncion, codigoFuncion);
        vf.setPixels(controlGroupReportElementsWidth);
        /**/
        vf = rastrosPorFuncion.newDetailField(fechaHoraEjecucion, SortOption.ASC);
        vf.setPixels(125);
        /**/
        vf = rastrosPorFuncion.newDetailField(codigoRecurso);
        vf.setPixels(125);
        /**/
        vf = rastrosPorFuncion.newDetailField(nombreRecurso);
        vf.setPixels(225);
        /**/
        vf = rastrosPorFuncion.newDetailField(codigoUsuario);
        vf.setPixels(125);
        /**/
        vf = rastrosPorFuncion.newDetailField(nombreUsuario);
        vf.setPixels(225);
        /**/
        vf = rastrosPorFuncion.newDetailField(condicionEjeFun.codigo);
        vf.setPixels(105);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroFuncion's views">
        rastrosPorFuncion.setLocalizedLabel(ENGLISH, "Function Trails per Function");
        rastrosPorFuncion.setLocalizedLabel(SPANISH, "Rastros de Función por Función");
        ViewField rpf01 = rastrosPorFuncion.getField(codigoFuncion);
        if (rpf01 != null) {
            rpf01.setLocalizedLabel(ENGLISH, "function");
            rpf01.setLocalizedLabel(SPANISH, "función");
        }
        ViewField rpf02 = rastrosPorFuncion.getField(nombreFuncion);
        if (rpf02 != null) {
            rpf02.setLocalizedLabel(ENGLISH, "function name");
            rpf02.setLocalizedLabel(SPANISH, "nombre de la función");
        }
        ViewField rpf03 = rastrosPorFuncion.getField(fechaHoraEjecucion);
        if (rpf03 != null) {
            rpf03.setLocalizedLabel(ENGLISH, "timestamp");
            rpf03.setLocalizedLabel(SPANISH, "fecha/hora");
        }
        ViewField rpf04 = rastrosPorFuncion.getField(codigoRecurso);
        if (rpf04 != null) {
            rpf04.setLocalizedLabel(ENGLISH, "resource");
            rpf04.setLocalizedLabel(SPANISH, "recurso");
        }
        ViewField rpf05 = rastrosPorFuncion.getField(nombreRecurso);
        if (rpf05 != null) {
            rpf05.setLocalizedLabel(ENGLISH, "resource name");
            rpf05.setLocalizedLabel(SPANISH, "nombre del recurso");
        }
        ViewField rpf06 = rastrosPorFuncion.getField(codigoUsuario);
        if (rpf06 != null) {
            rpf06.setLocalizedLabel(ENGLISH, "user");
            rpf06.setLocalizedLabel(SPANISH, "usuario");
        }
        ViewField rpf07 = rastrosPorFuncion.getField(nombreUsuario);
        if (rpf07 != null) {
            rpf07.setLocalizedLabel(ENGLISH, "user name");
            rpf07.setLocalizedLabel(SPANISH, "nombre del usuario");
        }
        ViewField rpf08 = rastrosPorFuncion.getField(condicionEjeFun.codigo);
        if (rpf08 != null) {
            rpf08.setLocalizedLabel(ENGLISH, "condition");
            rpf08.setLocalizedLabel(SPANISH, "condición");
        }
        // </editor-fold>
        /**/
        rastrosPorUsuario.setPageFormatClass(DefaultPageFormat.class);
        /**/
        vf = rastrosPorUsuario.newControlField(codigoUsuario);
        vf.setPixels(controlGroupReportElementsWidth);
        /**/
        vf = rastrosPorUsuario.newHeadingField(nombreUsuario, codigoUsuario);
        vf.setPixels(controlGroupReportElementsWidth);
        /**/
        vf = rastrosPorUsuario.newDetailField(fechaHoraEjecucion, SortOption.ASC);
        vf.setPixels(125);
        /**/
        vf = rastrosPorUsuario.newDetailField(codigoFuncion);
        vf.setPixels(125);
        /**/
        vf = rastrosPorUsuario.newDetailField(nombreFuncion);
        vf.setPixels(225);
        /**/
        vf = rastrosPorUsuario.newDetailField(codigoRecurso);
        vf.setPixels(125);
        /**/
        vf = rastrosPorUsuario.newDetailField(nombreRecurso);
        vf.setPixels(225);
        /**/
        vf = rastrosPorUsuario.newDetailField(condicionEjeFun.codigo);
        vf.setPixels(105);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroFuncion's views">
        rastrosPorUsuario.setLocalizedLabel(ENGLISH, "Function Trails per User");
        rastrosPorUsuario.setLocalizedLabel(SPANISH, "Rastros de Función por Usuario");
        ViewField rpu01 = rastrosPorUsuario.getField(codigoUsuario);
        if (rpu01 != null) {
            rpu01.setLocalizedLabel(ENGLISH, "user");
            rpu01.setLocalizedLabel(SPANISH, "usuario");
        }
        ViewField rpu02 = rastrosPorUsuario.getField(nombreUsuario);
        if (rpu02 != null) {
            rpu02.setLocalizedLabel(ENGLISH, "user name");
            rpu02.setLocalizedLabel(SPANISH, "nombre del usuario");
        }
        ViewField rpu03 = rastrosPorUsuario.getField(fechaHoraEjecucion);
        if (rpu03 != null) {
            rpu03.setLocalizedLabel(ENGLISH, "timestamp");
            rpu03.setLocalizedLabel(SPANISH, "fecha/hora");
        }
        ViewField rpu04 = rastrosPorUsuario.getField(codigoFuncion);
        if (rpu04 != null) {
            rpu04.setLocalizedLabel(ENGLISH, "function");
            rpu04.setLocalizedLabel(SPANISH, "función");
        }
        ViewField rpu05 = rastrosPorUsuario.getField(nombreFuncion);
        if (rpu05 != null) {
            rpu05.setLocalizedLabel(ENGLISH, "function name");
            rpu05.setLocalizedLabel(SPANISH, "nombre de la función");
        }
        ViewField rpu06 = rastrosPorUsuario.getField(codigoRecurso);
        if (rpu06 != null) {
            rpu06.setLocalizedLabel(ENGLISH, "resource");
            rpu06.setLocalizedLabel(SPANISH, "recurso");
        }
        ViewField rpu07 = rastrosPorUsuario.getField(nombreRecurso);
        if (rpu07 != null) {
            rpu07.setLocalizedLabel(ENGLISH, "resource name");
            rpu07.setLocalizedLabel(SPANISH, "nombre del recurso");
        }
        ViewField rpu08 = rastrosPorUsuario.getField(condicionEjeFun.codigo);
        if (rpu08 != null) {
            rpu08.setLocalizedLabel(ENGLISH, "condition");
            rpu08.setLocalizedLabel(SPANISH, "condición");
        }
        // </editor-fold>
        /**/
        rastrosPorFuncionConOrigen.setPageFormatClass(DefaultPageFormat.class);
        /**/
        vf = rastrosPorFuncionConOrigen.newControlField(codigoFuncion);
        vf.setPixels(controlGroupReportElementsWidth);
        /**/
        vf = rastrosPorFuncionConOrigen.newHeadingField(nombreFuncion, codigoFuncion);
        vf.setPixels(controlGroupReportElementsWidth);
        /**/
        vf = rastrosPorFuncionConOrigen.newDetailField(fechaHoraEjecucion, SortOption.ASC);
        vf.setPixels(125);
        /**/
        vf = rastrosPorFuncionConOrigen.newDetailField(codigoUsuario);
        vf.setPixels(125);
        /**/
        vf = rastrosPorFuncionConOrigen.newDetailField(nombreUsuario);
        vf.setPixels(150);
        /**/
        vf = rastrosPorFuncionConOrigen.newDetailField(direccionIp);
        vf.setPixels(100);
        /**/
        vf = rastrosPorFuncionConOrigen.newDetailField(localizador);
        vf.setPixels(325);
        /**/
        vf = rastrosPorFuncionConOrigen.newDetailField(condicionEjeFun.codigo);
        vf.setPixels(105);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of RastroFuncion's views">
        rastrosPorFuncionConOrigen.setLocalizedLabel(ENGLISH, "Function Trails with Origin");
        rastrosPorFuncionConOrigen.setLocalizedLabel(SPANISH, "Rastros de Función con Origen");
        ViewField rco01 = rastrosPorFuncionConOrigen.getField(codigoFuncion);
        if (rco01 != null) {
            rco01.setLocalizedLabel(ENGLISH, "function");
            rco01.setLocalizedLabel(SPANISH, "función");
        }
        ViewField rco02 = rastrosPorFuncionConOrigen.getField(nombreFuncion);
        if (rco02 != null) {
            rco02.setLocalizedLabel(ENGLISH, "function name");
            rco02.setLocalizedLabel(SPANISH, "nombre de la función");
        }
        ViewField rco03 = rastrosPorFuncionConOrigen.getField(fechaHoraEjecucion);
        if (rco03 != null) {
            rco03.setLocalizedLabel(ENGLISH, "timestamp");
            rco03.setLocalizedLabel(SPANISH, "fecha/hora");
        }
        ViewField rco04 = rastrosPorFuncionConOrigen.getField(codigoUsuario);
        if (rco04 != null) {
            rco04.setLocalizedLabel(ENGLISH, "user");
            rco04.setLocalizedLabel(SPANISH, "usuario");
        }
        ViewField rco05 = rastrosPorFuncionConOrigen.getField(nombreUsuario);
        if (rco05 != null) {
            rco05.setLocalizedLabel(ENGLISH, "user name");
            rco05.setLocalizedLabel(SPANISH, "nombre del usuario");
        }
        ViewField rco06 = rastrosPorFuncionConOrigen.getField(direccionIp);
        if (rco06 != null) {
            rco06.setLocalizedLabel(ENGLISH, "IP");
            rco06.setLocalizedLabel(SPANISH, "IP");
        }
        ViewField rco07 = rastrosPorFuncionConOrigen.getField(localizador);
        if (rco07 != null) {
            rco07.setLocalizedLabel(ENGLISH, "URI/URL");
            rco07.setLocalizedLabel(SPANISH, "URI/URL");
        }
        ViewField rco08 = rastrosPorFuncionConOrigen.getField(condicionEjeFun.codigo);
        if (rco08 != null) {
            rco08.setLocalizedLabel(ENGLISH, "condition");
            rco08.setLocalizedLabel(SPANISH, "condición");
        }
        // </editor-fold>
        /**/
    }

    protected ExportarArchivoRastrosPorFuncion archivoRastrosPorFuncion;

    @ExportOperationClass(viewField = "rastrosPorFuncion", fileTypes = {ExportFileType.CSV, ExportFileType.JSON})
    @OperationClass(access = OperationAccess.RESTRICTED)
    public class ExportarArchivoRastrosPorFuncion extends ExportOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of ExportarArchivoRastros's attributes">
            setLocalizedLabel(ENGLISH, "export function trails file per function");
            setLocalizedLabel(SPANISH, "exportar archivo de rastros de función por función");
            setLocalizedActionLabel(ENGLISH, "export trail file per function");
            setLocalizedActionLabel(SPANISH, "exportar archivo de rastros por función");
            setLocalizedShortLabel(ENGLISH, "function trails file per function");
            setLocalizedShortLabel(SPANISH, "archivo de rastros de función por función");
            setLocalizedCollectionLabel(ENGLISH, "Function Audit Trails per Function");
            setLocalizedCollectionLabel(SPANISH, "Rastros de Función por Función");
            setLocalizedDescription(ENGLISH, "export a file of function execution audit trails per function");
            setLocalizedDescription(SPANISH, "exportar un archivo de rastros de ejecución de función por función");
            // </editor-fold>
        }

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.GTEQ)
        protected TimestampParameter desde;

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.LTEQ)
        protected TimestampParameter hasta;

        @ParameterField(linkedField = "usuario")
        protected Usuario usuario;

        @ParameterField(linkedField = "funcion")
        protected Funcion funcion;

        @ParameterField(linkedField = "codigoRecurso")
        protected StringParameter codigoRecurso;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            desde.setMinValue("2001-01-01");
            desde.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            hasta.setMinValue(desde);
            hasta.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of ExportarArchivoRastros's parameters">
            desde.setLocalizedLabel(ENGLISH, "from");
            desde.setLocalizedLabel(SPANISH, "desde");
            /**/
            hasta.setLocalizedLabel(ENGLISH, "to");
            hasta.setLocalizedLabel(SPANISH, "hasta");
            /**/
            usuario.setLocalizedLabel(ENGLISH, "user");
            usuario.setLocalizedLabel(SPANISH, "usuario");
            /**/
            funcion.setLocalizedLabel(ENGLISH, "function");
            funcion.setLocalizedLabel(SPANISH, "función");
            /**/
            codigoRecurso.setLocalizedLabel(ENGLISH, "resource code");
            codigoRecurso.setLocalizedLabel(SPANISH, "código del recurso");
            /**/
            // </editor-fold>
            /**/
        }

    }

    protected EmitirInformeRastrosPorFuncion informeRastrosPorFuncion;

    @ReportOperationClass(viewField = "rastrosPorFuncion")
    @OperationClass(access = OperationAccess.RESTRICTED)
    public class EmitirInformeRastrosPorFuncion extends ReportOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of EmitirInformeRastros's attributes">
            setLocalizedLabel(ENGLISH, "issue function trails report per function");
            setLocalizedLabel(SPANISH, "emitir informe de rastros de función por función");
            setLocalizedActionLabel(ENGLISH, "issue trail report per function");
            setLocalizedActionLabel(SPANISH, "emitir informe de rastros por función");
            setLocalizedShortLabel(ENGLISH, "function trails report per function");
            setLocalizedShortLabel(SPANISH, "informe de rastros de función por función");
            setLocalizedCollectionLabel(ENGLISH, "Function Audit Trails per Function");
            setLocalizedCollectionLabel(SPANISH, "Rastros de Función por Función");
            setLocalizedDescription(ENGLISH, "issue a report of function execution audit trails per function");
            setLocalizedDescription(SPANISH, "emitir un informe de rastros de ejecución de función por función");
            // </editor-fold>
        }

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.GTEQ)
        protected TimestampParameter desde;

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.LTEQ)
        protected TimestampParameter hasta;

        @ParameterField(linkedField = "usuario")
        protected Usuario usuario;

        @ParameterField(linkedField = "funcion")
        protected Funcion funcion;

        @ParameterField(linkedField = "codigoRecurso")
        protected StringParameter codigoRecurso;

        /**/
        @ParameterField
        protected DateParameter expiracion;

        /**/
        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            desde.setMinValue("2001-01-01");
            desde.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            hasta.setMinValue(desde);
            hasta.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            setUrlExpirationDateParameter(expiracion);
            TemporalExpression min = CURRENT_DATE.addDays(1);
            TemporalExpression max = CURRENT_DATE.addDays(30);
            expiracion.setDefaultValue(max);
            expiracion.setInitialValue(max);
            expiracion.setMinValue(min);
            expiracion.setMaxValue(max);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of EmitirInformeRastros's parameters">
            desde.setLocalizedLabel(ENGLISH, "from");
            desde.setLocalizedLabel(SPANISH, "desde");
            /**/
            hasta.setLocalizedLabel(ENGLISH, "to");
            hasta.setLocalizedLabel(SPANISH, "hasta");
            /**/
            usuario.setLocalizedLabel(ENGLISH, "user");
            usuario.setLocalizedLabel(SPANISH, "usuario");
            /**/
            funcion.setLocalizedLabel(ENGLISH, "function");
            funcion.setLocalizedLabel(SPANISH, "función");
            /**/
            codigoRecurso.setLocalizedLabel(ENGLISH, "resource code");
            codigoRecurso.setLocalizedLabel(SPANISH, "código del recurso");
            /**/
            expiracion.setLocalizedLabel(ENGLISH, "QR expiration");
            expiracion.setLocalizedDescription(ENGLISH, ""
                + "expiration date of the public access QR code; "
                + "the report will include the QR code only if its expiration date is specified; "
                + "the validity of the code ends at midnight of that day"
                + "");
            /**/
            expiracion.setLocalizedLabel(SPANISH, "expiración del QR");
            expiracion.setLocalizedDescription(SPANISH, ""
                + "fecha de expiración del código QR de acceso público; "
                + "el informe incluirá el código QR solo si se especifica su fecha de expiración; "
                + "la validez del código finaliza a la medianoche de ese día"
                + "");
            /**/
            // </editor-fold>
            /**/
        }

    }

    protected ExportarArchivoRastrosPorUsuario archivoRastrosPorUsuario;

    @ExportOperationClass(viewField = "rastrosPorUsuario", fileTypes = {ExportFileType.CSV, ExportFileType.JSON})
    @OperationClass(access = OperationAccess.RESTRICTED)
    public class ExportarArchivoRastrosPorUsuario extends ExportOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of ExportarArchivoRastros's attributes">
            setLocalizedLabel(ENGLISH, "export function trails file per user");
            setLocalizedLabel(SPANISH, "exportar archivo de rastros de función por usuario");
            setLocalizedActionLabel(ENGLISH, "export function trail file per user");
            setLocalizedActionLabel(SPANISH, "exportar archivo de rastros de función por usuario");
            setLocalizedShortLabel(ENGLISH, "function trails file per user");
            setLocalizedShortLabel(SPANISH, "archivo de rastros de función por usuario");
            setLocalizedCollectionLabel(ENGLISH, "Function Audit Trails per User");
            setLocalizedCollectionLabel(SPANISH, "Rastros de Función por Usuario");
            setLocalizedDescription(ENGLISH, "export a file of function execution audit trails per user");
            setLocalizedDescription(SPANISH, "exportar un archivo de rastros de ejecución de función por usuario");
            // </editor-fold>
        }

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.GTEQ)
        protected TimestampParameter desde;

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.LTEQ)
        protected TimestampParameter hasta;

        @ParameterField(linkedField = "usuario")
        protected Usuario usuario;

        @ParameterField(linkedField = "funcion")
        protected Funcion funcion;

        @ParameterField(linkedField = "codigoRecurso")
        protected StringParameter codigoRecurso;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            desde.setMinValue("2001-01-01");
            desde.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            hasta.setMinValue(desde);
            hasta.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of ExportarArchivoRastros's parameters">
            desde.setLocalizedLabel(ENGLISH, "from");
            desde.setLocalizedLabel(SPANISH, "desde");
            /**/
            hasta.setLocalizedLabel(ENGLISH, "to");
            hasta.setLocalizedLabel(SPANISH, "hasta");
            /**/
            usuario.setLocalizedLabel(ENGLISH, "user");
            usuario.setLocalizedLabel(SPANISH, "usuario");
            /**/
            funcion.setLocalizedLabel(ENGLISH, "function");
            funcion.setLocalizedLabel(SPANISH, "función");
            /**/
            codigoRecurso.setLocalizedLabel(ENGLISH, "resource code");
            codigoRecurso.setLocalizedLabel(SPANISH, "código del recurso");
            /**/
            // </editor-fold>
            /**/
        }

    }

    protected EmitirInformeRastrosPorUsuario informeRastrosPorUsuario;

    @ReportOperationClass(viewField = "rastrosPorUsuario")
    @OperationClass(access = OperationAccess.RESTRICTED)
    public class EmitirInformeRastrosPorUsuario extends ReportOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of EmitirInformeRastros's attributes">
            setLocalizedLabel(ENGLISH, "issue function trails report per user");
            setLocalizedLabel(SPANISH, "emitir informe de rastros de función por usuario");
            setLocalizedActionLabel(ENGLISH, "issue function trail report per user");
            setLocalizedActionLabel(SPANISH, "emitir informe de rastros de función por usuario");
            setLocalizedShortLabel(ENGLISH, "function trails report per user");
            setLocalizedShortLabel(SPANISH, "informe de rastros de función por usuario");
            setLocalizedCollectionLabel(ENGLISH, "Function Audit Trails per User");
            setLocalizedCollectionLabel(SPANISH, "Rastros de Función por Usuario");
            setLocalizedDescription(ENGLISH, "issue a report of function execution audit trails per user");
            setLocalizedDescription(SPANISH, "emitir un informe de rastros de ejecución de función por usuario");
            // </editor-fold>
        }

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.GTEQ)
        protected TimestampParameter desde;

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.LTEQ)
        protected TimestampParameter hasta;

        @ParameterField(linkedField = "usuario")
        protected Usuario usuario;

        @ParameterField(linkedField = "funcion")
        protected Funcion funcion;

        @ParameterField(linkedField = "codigoRecurso")
        protected StringParameter codigoRecurso;

        /**/
        @ParameterField
        protected DateParameter expiracion;

        /**/
        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            desde.setMinValue("2001-01-01");
            desde.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            hasta.setMinValue(desde);
            hasta.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            setUrlExpirationDateParameter(expiracion);
            TemporalExpression min = CURRENT_DATE.addDays(1);
            TemporalExpression max = CURRENT_DATE.addDays(30);
            expiracion.setDefaultValue(max);
            expiracion.setInitialValue(max);
            expiracion.setMinValue(min);
            expiracion.setMaxValue(max);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of EmitirInformeRastros's parameters">
            desde.setLocalizedLabel(ENGLISH, "from");
            desde.setLocalizedLabel(SPANISH, "desde");
            /**/
            hasta.setLocalizedLabel(ENGLISH, "to");
            hasta.setLocalizedLabel(SPANISH, "hasta");
            /**/
            usuario.setLocalizedLabel(ENGLISH, "user");
            usuario.setLocalizedLabel(SPANISH, "usuario");
            /**/
            funcion.setLocalizedLabel(ENGLISH, "function");
            funcion.setLocalizedLabel(SPANISH, "función");
            /**/
            codigoRecurso.setLocalizedLabel(ENGLISH, "resource code");
            codigoRecurso.setLocalizedLabel(SPANISH, "código del recurso");
            /**/
            expiracion.setLocalizedLabel(ENGLISH, "QR expiration");
            expiracion.setLocalizedDescription(ENGLISH, ""
                + "expiration date of the public access QR code; "
                + "the report will include the QR code only if its expiration date is specified; "
                + "the validity of the code ends at midnight of that day"
                + "");
            /**/
            expiracion.setLocalizedLabel(SPANISH, "expiración del QR");
            expiracion.setLocalizedDescription(SPANISH, ""
                + "fecha de expiración del código QR de acceso público; "
                + "el informe incluirá el código QR solo si se especifica su fecha de expiración; "
                + "la validez del código finaliza a la medianoche de ese día"
                + "");
            /**/
            // </editor-fold>
            /**/
        }

    }

    protected ExportarArchivoRastrosPorFuncionConOrigen archivoFuncionConOrigen;

    @ExportOperationClass(viewField = "rastrosPorFuncionConOrigen", fileTypes = {ExportFileType.CSV, ExportFileType.JSON})
    @OperationClass(access = OperationAccess.RESTRICTED)
    public class ExportarArchivoRastrosPorFuncionConOrigen extends ExportOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of ExportarArchivoRastrosPorFuncionConOrigen's attributes">
            setLocalizedLabel(ENGLISH, "export function trails file per function with origin");
            setLocalizedLabel(SPANISH, "exportar archivo de rastros de función por función con origen");
            setLocalizedActionLabel(ENGLISH, "export trail file per function with origin");
            setLocalizedActionLabel(SPANISH, "exportar archivo de rastros por función con origen");
            setLocalizedShortLabel(ENGLISH, "function trails file with origin");
            setLocalizedShortLabel(SPANISH, "archivo de rastros de función con origen");
            setLocalizedCollectionLabel(ENGLISH, "Function Audit Trails per Function with Origin");
            setLocalizedCollectionLabel(SPANISH, "Rastros de Función por Función con Origen");
            setLocalizedDescription(ENGLISH, "export a file of function execution audit trails per function with origin information");
            setLocalizedDescription(SPANISH, "exportar un archivo de rastros de ejecución de función por función con información de origen");
            // </editor-fold>
        }

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.GTEQ)
        protected TimestampParameter desde;

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.LTEQ)
        protected TimestampParameter hasta;

        @ParameterField(linkedField = "funcion")
        protected Funcion funcion;

        @ParameterField(linkedField = "usuario")
        protected Usuario usuario;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            desde.setMinValue("2001-01-01");
            desde.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            hasta.setMinValue(desde);
            hasta.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of ExportarArchivoRastrosPorFuncionConOrigen's parameters">
            desde.setLocalizedLabel(ENGLISH, "from");
            desde.setLocalizedLabel(SPANISH, "desde");
            /**/
            hasta.setLocalizedLabel(ENGLISH, "to");
            hasta.setLocalizedLabel(SPANISH, "hasta");
            /**/
            funcion.setLocalizedLabel(ENGLISH, "function");
            funcion.setLocalizedLabel(SPANISH, "función");
            /**/
            usuario.setLocalizedLabel(ENGLISH, "user");
            usuario.setLocalizedLabel(SPANISH, "usuario");
            /**/
            // </editor-fold>
            /**/
        }

    }

    protected EmitirInformeRastrosPorFuncionConOrigen informeFuncionConOrigen;

    @ReportOperationClass(viewField = "rastrosPorFuncionConOrigen")
    @OperationClass(access = OperationAccess.RESTRICTED)
    public class EmitirInformeRastrosPorFuncionConOrigen extends ReportOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            // <editor-fold defaultstate="collapsed" desc="localization of EmitirInformeRastrosPorFuncionConOrigen's attributes">
            setLocalizedLabel(ENGLISH, "issue function trails report per function with origin");
            setLocalizedLabel(SPANISH, "emitir informe de rastros de función por función con origen");
            setLocalizedActionLabel(ENGLISH, "issue trail report per function with origin");
            setLocalizedActionLabel(SPANISH, "emitir informe de rastros por función con origen");
            setLocalizedShortLabel(ENGLISH, "function trails report with origin");
            setLocalizedShortLabel(SPANISH, "informe de rastros de función con origen");
            setLocalizedCollectionLabel(ENGLISH, "Function Audit Trails per Function with Origin");
            setLocalizedCollectionLabel(SPANISH, "Rastros de Función por Función con Origen");
            setLocalizedDescription(ENGLISH, "issue a report of function execution audit trails per function with origin information");
            setLocalizedDescription(SPANISH, "emitir un informe de rastros de ejecución de función por función con información de origen");
            // </editor-fold>
        }

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.GTEQ)
        protected TimestampParameter desde;

        @ParameterField(linkedField = "fechaHoraEjecucion", operator = StandardRelationalOp.LTEQ)
        protected TimestampParameter hasta;

        @ParameterField(linkedField = "funcion")
        protected Funcion funcion;

        @ParameterField(linkedField = "usuario")
        protected Usuario usuario;

        /**/
        @ParameterField
        protected DateParameter expiracion;

        /**/
        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            desde.setMinValue("2001-01-01");
            desde.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            hasta.setMinValue(desde);
            hasta.setMaxValue(SpecialTemporalValue.CURRENT_TIMESTAMP);
            /**/
            setUrlExpirationDateParameter(expiracion);
            TemporalExpression min = CURRENT_DATE.addDays(1);
            TemporalExpression max = CURRENT_DATE.addDays(30);
            expiracion.setDefaultValue(max);
            expiracion.setInitialValue(max);
            expiracion.setMinValue(min);
            expiracion.setMaxValue(max);
            /**/
            // <editor-fold defaultstate="collapsed" desc="localization of EmitirInformeRastrosPorFuncionConOrigen's parameters">
            desde.setLocalizedLabel(ENGLISH, "from");
            desde.setLocalizedLabel(SPANISH, "desde");
            /**/
            hasta.setLocalizedLabel(ENGLISH, "to");
            hasta.setLocalizedLabel(SPANISH, "hasta");
            /**/
            funcion.setLocalizedLabel(ENGLISH, "function");
            funcion.setLocalizedLabel(SPANISH, "función");
            /**/
            usuario.setLocalizedLabel(ENGLISH, "user");
            usuario.setLocalizedLabel(SPANISH, "usuario");
            /**/
            expiracion.setLocalizedLabel(ENGLISH, "QR expiration");
            expiracion.setLocalizedDescription(ENGLISH, ""
                + "expiration date of the public access QR code; "
                + "the report will include the QR code only if its expiration date is specified; "
                + "the validity of the code ends at midnight of that day"
                + "");
            /**/
            expiracion.setLocalizedLabel(SPANISH, "expiración del QR");
            expiracion.setLocalizedDescription(SPANISH, ""
                + "fecha de expiración del código QR de acceso público; "
                + "el informe incluirá el código QR solo si se especifica su fecha de expiración; "
                + "la validez del código finaliza a la medianoche de ese día"
                + "");
            /**/
            // </editor-fold>
            /**/
        }

    }

}
