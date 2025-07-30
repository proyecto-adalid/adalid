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
package meta.entidad.comun.control.acceso;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.parameters.*;
import adalid.core.properties.*;
import adalid.jee2.meta.proyecto.base.ProyectoJava1;
import java.lang.reflect.Field;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.MASCULINE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.TRUE, access = OperationAccess.PROTECTED)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.TRUE, responsiveMode = TableResponsiveMode.PRIORITY, quickFilter = Kleenean.TRUE, menu = ViewMenuOption.WRITING)
@EntityDetailView(enabled = Kleenean.TRUE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.TRUE, menu = Kleenean.FALSE)
public class ClienteServicioWeb extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public ClienteServicioWeb(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    public ViewMenuOption getTableViewMenuOption() {
        return TLC.getProject() instanceof ProyectoJava1 pj1 && pj1.isWebServicesDisabled() ? ViewMenuOption.NONE : super.getTableViewMenuOption();
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @BusinessKey
    @PropertyField(update = Kleenean.FALSE)
    public StringProperty codigo;

    @NameProperty
    public StringProperty nombre;

    @OwnerProperty
    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.FALSE)
    public Usuario propietario;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.FALSE)
    public TimestampProperty fechaHora;

    @StringField(maxLength = 64)
    @PropertyField(hidden = Kleenean.TRUE)
    public StringProperty codigo2fa;

    @StringField(maxLength = 32)
    @PropertyField(hidden = Kleenean.TRUE)
    public StringProperty vector2fa;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        /**/
        setLocalizedLabel(ENGLISH, "web service client");
        setLocalizedLabel(SPANISH, "cliente de servicios web");
        setLocalizedShortLabel(ENGLISH, "client");
        setLocalizedShortLabel(SPANISH, "cliente");
        setLocalizedCollectionLabel(ENGLISH, "Web Service Clients");
        setLocalizedCollectionLabel(SPANISH, "Clientes de Servicios Web");
        setLocalizedCollectionShortLabel(ENGLISH, "Clients");
        setLocalizedCollectionShortLabel(SPANISH, "Clientes");
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Web Service Clients") + " represents an "
            + "external entity that can use this application web services."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Clientes de Servicios Web") + " representa una "
            + "entidad externa que puede utilizar los servicios web de la aplicación."
            + "");
        /**/
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        setOrderBy(codigo);
        /**/
        codigo.setLocalizedLabel(ENGLISH, "web service client code");
        codigo.setLocalizedLabel(SPANISH, "código del cliente de servicios web");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        /**/
        nombre.setLocalizedLabel(ENGLISH, "web service client name");
        nombre.setLocalizedLabel(SPANISH, "nombre del cliente de servicios web");
        nombre.setLocalizedShortLabel(ENGLISH, "name");
        nombre.setLocalizedShortLabel(SPANISH, "nombre");
        /**/
        propietario.setDefaultValue(CURRENT_USER);
        propietario.setInitialValue(CURRENT_USER);
        /**/
        fechaHora.setDefaultValue(CURRENT_TIMESTAMP);
        fechaHora.setInitialValue(CURRENT_TIMESTAMP);
        /**/
        codigo2fa.setLocalizedLabel(ENGLISH, "2FA code");
        codigo2fa.setLocalizedLabel(SPANISH, "código 2FA");
        /**/
        vector2fa.setLocalizedLabel(ENGLISH, "2FA vector");
        vector2fa.setLocalizedLabel(SPANISH, "vector 2FA");
        /**/
    }

    protected Agregar agregar;

    @ProcessOperationClass(builtIn = true)
    @ConstructionOperationClass(type = ClienteServicioWeb.class, onsuccess = OnConstructionOperationSuccess.DISPLAY_NEW_INSTANCE)
    public class Agregar extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            /**/
            setLocalizedLabel(ENGLISH, "add");
            setLocalizedLabel(SPANISH, "agregar");
            setLocalizedDescription(ENGLISH, "add a new web service client");
            setLocalizedDescription(SPANISH, "agregar un nuevo cliente de servicios web");
            setLocalizedSuccessMessage(ENGLISH, "the web service client was successfully added");
            setLocalizedSuccessMessage(SPANISH, "el cliente de servicios web fue agregado con éxito");
            /**/
        }

        @ParameterField(required = Kleenean.TRUE, linkedField = "codigo")
        @StringField(maxLength = 30)
        protected StringParameter codigo;

        @ParameterField(required = Kleenean.TRUE, linkedField = "nombre")
        @StringField(maxLength = 100)
        protected StringParameter nombre;

        @ParameterField(required = Kleenean.TRUE, linkedField = "propietario")
        protected Usuario propietario;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            codigo.setLocalizedLabel(ENGLISH, "code");
            codigo.setLocalizedLabel(SPANISH, "código");
            codigo.setLocalizedDescription(ENGLISH, "Code of the new web service client");
            codigo.setLocalizedDescription(SPANISH, "Código del nuevo cliente de servicios web");
            /**/
            nombre.setLocalizedLabel(ENGLISH, "name");
            nombre.setLocalizedLabel(SPANISH, "nombre");
            nombre.setLocalizedDescription(ENGLISH, "Name of the new web service client");
            nombre.setLocalizedDescription(SPANISH, "Nombre del nuevo cliente de servicios web");
            /**/
            propietario.setDefaultValue(CURRENT_USER);
            propietario.setInitialValue(CURRENT_USER);
            /**/
        }

    }

    protected CambiarPropietario cambiarPropietario;

    @ProcessOperationClass()
    @OperationClass(access = OperationAccess.PROTECTED)
    public class CambiarPropietario extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            /**/
            setLocalizedLabel(ENGLISH, "assign owner");
            setLocalizedLabel(SPANISH, "asignar propietario");
            setLocalizedDescription(ENGLISH, "assign a new owner to a web service client");
            setLocalizedDescription(SPANISH, "asignar un nuevo propietario a un cliente de servicios web");
            setLocalizedSuccessMessage(ENGLISH, "a new owner was assigned to the web service client");
            setLocalizedSuccessMessage(SPANISH, "se asignó un nuevo propietario al cliente de servicios web");
            /**/
        }

        @InstanceReference
        protected ClienteServicioWeb cliente;

        @ParameterField(required = Kleenean.TRUE, linkedField = "propietario")
        protected Usuario propietario;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            /**/
            propietario.setDefaultValue(CURRENT_USER);
            propietario.setInitialValue(CURRENT_USER);
            /**/
        }

    }

    protected RegenerarCredenciales regenerar;

    @ProcessOperationClass(builtIn = true)
    @OperationClass(access = OperationAccess.RESTRICTED)
    public class RegenerarCredenciales extends ProcessOperation {

        @Override
        protected void settleAttributes() {
            super.settleAttributes();
            /**/
            setLocalizedLabel(ENGLISH, "regenerate");
            setLocalizedLabel(SPANISH, "regenerar");
            setLocalizedDescription(ENGLISH, "regenerate web services client credentials");
            setLocalizedDescription(SPANISH, "regenerar las credenciales del cliente de servicios web");
            setLocalizedSuccessMessage(ENGLISH, "the web services client credentials were successfully regenerated");
            setLocalizedSuccessMessage(SPANISH, "las credenciales del cliente de servicios web fueron regeneradas con éxito");
            /**/
        }

        @InstanceReference
        protected ClienteServicioWeb cliente;

        @Override
        protected void settleParameters() {
            super.settleParameters();
            cliente.fechaHora.setCurrentValue(CURRENT_TIMESTAMP);
        }

    }

}
