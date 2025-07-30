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
import adalid.core.properties.*;
import adalid.core.properties.ext.EmailAddressProperty;
import adalid.core.properties.ext.InternationalPhoneNumberProperty;
import java.lang.reflect.Field;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE)
@EntityInsertOperation(enabled = Kleenean.TRUE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE)
@EntityTableView(enabled = Kleenean.TRUE, menu = ViewMenuOption.WRITING, responsiveMode = TableResponsiveMode.PRIORITY)
@EntityDetailView(enabled = Kleenean.FALSE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
@EntityWarnings(aboutDubiousKeyFields = Kleenean.FALSE)
public class UsuarioTipoAccesoAnomalo extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public UsuarioTipoAccesoAnomalo(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of UsuarioTipoAccesoAnomalo's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "user/anomalous access type association");
        setLocalizedLabel(SPANISH, "asociación usuario/tipo de acceso anómalo");
        setLocalizedCollectionLabel(ENGLISH, "User/Types of Anomalous Accesses");
        setLocalizedCollectionLabel(SPANISH, "Asociaciones Usuario/Tipos de Accesos Anómalos");
        /**/
        setLocalizedCollectionLabel(ENGLISH, usuario, "Types by User");
        setLocalizedCollectionLabel(SPANISH, usuario, "Tipos por Usuario");
        setLocalizedCollectionShortLabel(ENGLISH, usuario, "Types");
        setLocalizedCollectionShortLabel(SPANISH, usuario, "Tipos");
        /*
        setLocalizedCollectionLabel(ENGLISH, tipo, "Users by Type");
        setLocalizedCollectionLabel(SPANISH, tipo, "Usuario por Tipo");
        setLocalizedCollectionShortLabel(ENGLISH, tipo, "Users");
        setLocalizedCollectionShortLabel(SPANISH, tipo, "Usuarios");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("User/Types of Anomalous Accesses Associations") + " represents a "
            + "anomalous access type monitored by the user."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Asociaciones Usuario/Tipos de Accesos Anómalos") + " representa un "
            + "tipo de acceso anómalo monitoreado por el usuario."
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "anomalous access type monitored by the user");
        setLocalizedShortDescription(SPANISH, "tipo de acceso anómalo monitoreado por el usuario");
        /**/
        // </editor-fold>
        /**/
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(view = MasterDetailView.TABLE)
    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, detail = Kleenean.TRUE, report = Kleenean.TRUE, export = Kleenean.TRUE)
    public Usuario usuario;

    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE, quickAdding = QuickAddingFilter.MISSING)
    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(create = Kleenean.TRUE, table = Kleenean.TRUE, detail = Kleenean.TRUE, report = Kleenean.TRUE, export = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME)
    public TipoAccesoAnomalo tipo;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 0, table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    public SeveridadAccesoAnomalo severidad;

    @ColumnField(calculable = Kleenean.TRUE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, search = Kleenean.FALSE)
    public EmailAddressProperty correoElectronico;

    @ColumnField(calculable = Kleenean.TRUE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, search = Kleenean.FALSE)
    public InternationalPhoneNumberProperty numeroTelefonoMovil;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        correoElectronico.setCalculableValueExpression(usuario.correoElectronico);
        correoElectronico.setLocalizedLabel(ENGLISH, "email");
        correoElectronico.setLocalizedLabel(SPANISH, "correo electrónico");
        /**/
        numeroTelefonoMovil.setCalculableValueExpression(usuario.numeroTelefonoMovil);
        numeroTelefonoMovil.setMobileNumber(true);
        numeroTelefonoMovil.setLocalizedLabel(ENGLISH, "mobile phone number");
        numeroTelefonoMovil.setLocalizedLabel(SPANISH, "número de teléfono móvil");
        numeroTelefonoMovil.setLocalizedShortLabel(ENGLISH, "mobile phone");
        numeroTelefonoMovil.setLocalizedShortLabel(SPANISH, "teléfono móvil");
        numeroTelefonoMovil.setLocalizedDescription(ENGLISH, "number of a mobile phone capable of receiving SMS messages; " + PHONE_REGEX_ENGLISH_DESCRIPTION);
        numeroTelefonoMovil.setLocalizedDescription(SPANISH, "número de un teléfono móvil capaz de recibir mensajes de texto (SMS); " + PHONE_REGEX_SPANISH_DESCRIPTION);
        numeroTelefonoMovil.setLocalizedShortDescription(ENGLISH, "number of a mobile phone capable of receiving SMS messages; " + PHONE_REGEX_ENGLISH_DESCRIPTION);
        numeroTelefonoMovil.setLocalizedShortDescription(SPANISH, "número de un teléfono móvil capaz de recibir mensajes de texto (SMS); " + PHONE_REGEX_SPANISH_DESCRIPTION);
        /**/
    }

    protected Key uk_usuario_tipo_0001;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        /**/
        uk_usuario_tipo_0001.setUnique(true);
        uk_usuario_tipo_0001.setNullsNotDistinct(true);
        uk_usuario_tipo_0001.newKeyField(usuario, tipo);
        /**/
    }

}
