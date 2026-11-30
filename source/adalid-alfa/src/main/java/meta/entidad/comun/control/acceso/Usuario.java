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
import adalid.core.properties.ext.*;
import java.lang.reflect.Field;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.OPERATION, resourceGender = ResourceGender.MASCULINE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntityDocGen(stateDiagram = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE)
@EntityInsertOperation(enabled = Kleenean.TRUE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE)
@EntityTableView(enabled = Kleenean.TRUE, responsiveMode = TableResponsiveMode.PRIORITY, inserts = Kleenean.TRUE, updates = Kleenean.TRUE)
@EntityDetailView(enabled = Kleenean.TRUE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.TRUE)
@EntityTriggers(afterValue = Kleenean.TRUE)
public class Usuario extends AbstractPersistentEntity {

    private static final String base = "/resources/snippets/base/entity/Usuario/",
        ds1 = base + "correoElectronico",
        ds2 = base + "correoCuentaGoogle",
        ds3 = base + "telefonoInteligente",
        ds4 = base + "telefonoMovil";

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public Usuario(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings("usuario.grupo");
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @BusinessKey
    @PropertyField(update = Kleenean.FALSE, overlay = Kleenean.FALSE)
    @StringField(maxLength = MAX_EMAIL_ADDRESS_LENGTH, displayLength = 36, regex = WHITESPACELESS_REGEX) // maxLength = 36 until 01/12/2023
    public StringProperty codigoUsuario;

    @NameProperty
    @StringField(letterCase = LetterCase.CAPITALIZED_NAME)
    public StringProperty nombreUsuario;

    @PasswordField
    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 128, displayLength = 36)
    public StringProperty passwordUsuario;

    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 128, displayLength = 36)
    public StringProperty passwordOriginal;

    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 128, displayLength = 36)
    public StringProperty verificador;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    public LongProperty milisPasswordOriginal;

    @ImageProperty(displayWidth = {144, 96, 72}, displayHeight = {192, 128, 96}, avatarShape = AvatarShape.CIRCLE, avatarDefault = AvatarDefault.USER)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public BinaryProperty octetos;

    @FileReference(types = MimeType.IMAGE, regex = "^(.*)(\\.)(gif|jpe?g|png)$", storage = UploadStorageOption.ROW, blobField = "octetos")
    @PropertyField(create = Kleenean.TRUE, update = Kleenean.TRUE, table = Kleenean.FALSE, report = Kleenean.FALSE)
    public StringProperty archivo;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(create = Kleenean.TRUE, update = Kleenean.TRUE)
    public Metodo2fa metodo2fa;

    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 64)
    public StringProperty codigo2fa;

    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 32)
    public StringProperty vector2fa;

    @ColumnField(calculable = Kleenean.TRUE)
    @BooleanField(displayType = BooleanDisplayType.TOGGLE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "metodo2fa")
    public BooleanProperty vinculado2fa;

    @PropertyField(create = Kleenean.TRUE, readingDetailSnippet = ds1, writingDetailSnippet = ds1, overlay = Kleenean.TRUE, search = Kleenean.TRUE)
    public EmailAddressProperty correoElectronico;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty correoElectronicoVerificado;

    @PropertyField(create = Kleenean.TRUE, readingDetailSnippet = ds2, writingDetailSnippet = ds2)
    public EmailAddressProperty correoCuentaGoogle;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty correoCuentaGoogleVerificado;

    @PropertyField(create = Kleenean.TRUE, readingDetailSnippet = ds3, writingDetailSnippet = ds3)
    public InternationalSmartphoneNumberProperty numeroTelefonoInteligente;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty telefonoInteligenteVerificado;

    @PropertyField(create = Kleenean.TRUE, readingDetailSnippet = ds4, writingDetailSnippet = ds4)
    public InternationalPhoneNumberProperty numeroTelefonoMovil;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty telefonoMovilVerificado;

    @EmbeddedDocument(displayWidth = {960, 640, 320}, displayHeight = {720, 480, 240})
    @PropertyField(hidden = Kleenean.TRUE)
    public GoogleCalendarProperty calendario;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(responsivePriority = 6, create = Kleenean.FALSE, update = Kleenean.FALSE, table = Kleenean.TRUE, report = Kleenean.TRUE)
    public BooleanProperty esSuperUsuario;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(responsivePriority = 6, create = Kleenean.FALSE, update = Kleenean.FALSE, table = Kleenean.TRUE, report = Kleenean.TRUE, anchorType = AnchorType.INLINE, anchor = "esSuperUsuario")
    public BooleanProperty esSuperAuditor;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(responsivePriority = 6, create = Kleenean.FALSE, update = Kleenean.FALSE, table = Kleenean.TRUE, report = Kleenean.TRUE, anchorType = AnchorType.INLINE, anchor = "esSuperUsuario")
    public BooleanProperty esUsuarioEspecial;

    @InactiveIndicator
    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(responsivePriority = 6, create = Kleenean.FALSE, update = Kleenean.FALSE, table = Kleenean.TRUE, report = Kleenean.TRUE, anchorType = AnchorType.INLINE, anchor = "esSuperUsuario", overlay = Kleenean.TRUE, heading = Kleenean.FALSE)
    public BooleanProperty esUsuarioInactivo;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty esUsuarioModificado;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, anchorType = AnchorType.INLINE, anchor = "esSuperUsuario")
    public BooleanProperty esUsuarioAutomatico;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, hiddenWhenNull = Kleenean.TRUE, anchor = "tipoUsuario", anchorType = AnchorType.INLINE)
    public TimestampProperty fechaHoraRegistro;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, hiddenWhenNull = Kleenean.TRUE, anchor = "tipoUsuario", anchorType = AnchorType.INLINE)
    public TimestampProperty fechaHoraSincronizacion;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(create = Kleenean.FALSE, update = Kleenean.FALSE, search = Kleenean.TRUE)
    public TipoUsuario tipoUsuario;

    @PropertyField(hidden = Kleenean.TRUE)
    @StringField(maxLength = MAX_EMAIL_ADDRESS_LENGTH)
    public StringProperty codigoExterno;

    @UserProperty
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(hidden = Kleenean.TRUE)
    public Usuario usuario;

    @SegmentProperty
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.CHARACTER_KEY_AND_NAME, displayMode = DisplayMode.WRITING, returnUponCommit = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.TABLE_AND_DETAIL)
    @PropertyField(responsivePriority = 6, create = Kleenean.TRUE, update = Kleenean.TRUE, required = Kleenean.TRUE, table = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.TRUE, overlay = Kleenean.TRUE)
    public GrupoUsuario grupo;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // since 01/11/2025
        setSerializableField(false);
        setConsoleViewAboveProcessingPanelSnippetFileName("/resources/snippets/base/entity/Usuario/autoCompleteDecoyFields");
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of Usuario's attributes">
        setLocalizedLabel(ENGLISH, "user");
        setLocalizedLabel(SPANISH, "usuario");
        setLocalizedCollectionLabel(ENGLISH, "Users");
        setLocalizedCollectionLabel(SPANISH, "Usuarios");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Users") + " represents an "
            + "application user."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Usuarios") + " representa un "
            + "usuario de la aplicación."
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "application user");
        setLocalizedShortDescription(SPANISH, "usuario de la aplicación");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        milisPasswordOriginal.setDefaultValue(0);
        /**/
        correoElectronicoVerificado.setInitialValue(false);
        correoElectronicoVerificado.setDefaultValue(false);
        /*
        correoCuentaGoogle.setDefaultValue(id.toCharString().concat(EmailConstants.AT_NULL_IS_INVALID));
        correoCuentaGoogle.setSpecialConverterName(EmailConstants.EMAIL_NOT_NULL_WITH_DEFAULT_CONVERTER);
        /**/
        correoCuentaGoogleVerificado.setInitialValue(false);
        correoCuentaGoogleVerificado.setDefaultValue(false);
        /**/
        numeroTelefonoInteligente.setMobileNumber(true);
        numeroTelefonoInteligente.setSmsNumber(false);
        /**/
        telefonoInteligenteVerificado.setInitialValue(false);
        telefonoInteligenteVerificado.setDefaultValue(false);
        /**/
        numeroTelefonoMovil.setMobileNumber(true);
        numeroTelefonoMovil.setDefaultValue(numeroTelefonoInteligente);
        /**/
        telefonoMovilVerificado.setInitialValue(false);
        telefonoMovilVerificado.setDefaultValue(false);
        /**/
        esSuperUsuario.setInitialValue(false);
        esSuperUsuario.setDefaultValue(false);
        /**/
        esSuperAuditor.setInitialValue(false);
        esSuperAuditor.setDefaultValue(false);
        /**/
        esUsuarioEspecial.setInitialValue(false);
        esUsuarioEspecial.setDefaultValue(false);
        /**/
        esUsuarioInactivo.setInitialValue(false);
        esUsuarioInactivo.setDefaultValue(false);
        /**/
        esUsuarioModificado.setInitialValue(false);
        esUsuarioModificado.setDefaultValue(false);
        /**/
        esUsuarioAutomatico.setInitialValue(false);
        esUsuarioAutomatico.setDefaultValue(false);
        /**/
        metodo2fa.setInitialValue(metodo2fa.NINGUNO);
        metodo2fa.setDefaultValue(metodo2fa.NINGUNO);
        /**/
        vinculado2fa.setCalculableValueExpression(or(codigo2fa.isNotNull(), vector2fa.isNotNull()));
        /**/
        tipoUsuario.setInitialValue(tipoUsuario.Local);
        tipoUsuario.setDefaultValue(tipoUsuario.Local);
        /*
        codigoExterno.setDefaultValue(SpecialCharacterValue.RGUID);
        codigoExterno.setInitialValue(SpecialCharacterValue.RGUID);
        /**/
//      grupo.setInitialValue(esUsuarioEspecial.then(grupo.USUARIOS_ESPECIALES).otherwise(grupo.USUARIOS_ORDINARIOS));
//      grupo.setDefaultValue(esUsuarioEspecial.then(grupo.USUARIOS_ESPECIALES).otherwise(grupo.USUARIOS_ORDINARIOS));
        grupo.setInitialValue(usuario.grupo);
        grupo.setDefaultValue(usuario.grupo);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of Usuario's properties">
        /**/
        codigoUsuario.setLocalizedLabel(ENGLISH, "user code");
        codigoUsuario.setLocalizedLabel(SPANISH, "código del usuario");
        codigoUsuario.setLocalizedShortLabel(ENGLISH, "code");
        codigoUsuario.setLocalizedShortLabel(SPANISH, "código");
        codigoUsuario.setLocalizedRegexErrorMessage(ENGLISH, "code contains spaces");
        codigoUsuario.setLocalizedRegexErrorMessage(SPANISH, "código contiene espacios");
        /**/
        nombreUsuario.setLocalizedLabel(ENGLISH, "user name");
        nombreUsuario.setLocalizedLabel(SPANISH, "nombre del usuario");
        nombreUsuario.setLocalizedShortLabel(ENGLISH, "name");
        nombreUsuario.setLocalizedShortLabel(SPANISH, "nombre");
        /**/
        passwordUsuario.setLocalizedLabel(ENGLISH, "user password");
        passwordUsuario.setLocalizedLabel(SPANISH, "contraseña usuario");
        passwordUsuario.setLocalizedShortLabel(ENGLISH, "password");
        passwordUsuario.setLocalizedShortLabel(SPANISH, "contraseña");
        /**/
        passwordOriginal.setLocalizedLabel(ENGLISH, "original password");
        passwordOriginal.setLocalizedLabel(SPANISH, "contraseña original");
        /**/
        verificador.setLocalizedLabel(ENGLISH, "CVC");
        verificador.setLocalizedLabel(SPANISH, "CVC");
        /**/
        milisPasswordOriginal.setLocalizedLabel(ENGLISH, "original password timestamp");
        milisPasswordOriginal.setLocalizedLabel(SPANISH, "timestamp contraseña original");
        /**/
        octetos.setLocalizedLabel(ENGLISH, "portrait");
        octetos.setLocalizedLabel(SPANISH, "retrato");
        octetos.setLocalizedTooltip(ENGLISH, "user portrait");
        octetos.setLocalizedTooltip(SPANISH, "retrato del usuario");
        /**/
        archivo.setLocalizedLabel(ENGLISH, "portrait");
        archivo.setLocalizedLabel(SPANISH, "retrato");
        archivo.setLocalizedTooltip(ENGLISH, "user portrait");
        archivo.setLocalizedTooltip(SPANISH, "retrato del usuario");
        /**/
        metodo2fa.setLocalizedLabel(ENGLISH, "2FA method");
        metodo2fa.setLocalizedLabel(SPANISH, "método 2FA");
        metodo2fa.setLocalizedAnchorLabel(ENGLISH, "two-factor authentication");
        metodo2fa.setLocalizedAnchorLabel(SPANISH, "autenticación de dos fases");
        metodo2fa.setLocalizedAnchoredLabel(ENGLISH, "method");
        metodo2fa.setLocalizedAnchoredLabel(SPANISH, "método");
        metodo2fa.setLocalizedDescription(ENGLISH, "two-factor authentication method");
        metodo2fa.setLocalizedDescription(SPANISH, "método de autenticación de dos fases");
        /**/
        vinculado2fa.setLocalizedLabel(ENGLISH, "linked to Google Authenticator");
        vinculado2fa.setLocalizedLabel(SPANISH, "vínculado a Google Authenticator");
        vinculado2fa.setLocalizedAnchoredLabel(ENGLISH, "linked to Google Authenticator");
        vinculado2fa.setLocalizedAnchoredLabel(SPANISH, "vínculado a Google Authenticator");
        vinculado2fa.setLocalizedDescription(ENGLISH, "user account is linked to Google Authenticator");
        vinculado2fa.setLocalizedDescription(SPANISH, "cuenta de usuario vinculada a Google Authenticator");
        /**/
        codigo2fa.setLocalizedLabel(ENGLISH, "2FA code");
        codigo2fa.setLocalizedLabel(SPANISH, "código 2FA");
        /**/
        vector2fa.setLocalizedLabel(ENGLISH, "2FA vector");
        vector2fa.setLocalizedLabel(SPANISH, "vector 2FA");
        /**/
        correoElectronico.setLocalizedLabel(ENGLISH, "email");
        correoElectronico.setLocalizedLabel(SPANISH, "correo electrónico");
        correoElectronico.setLocalizedAnchorLabel(ENGLISH, "email");
        correoElectronico.setLocalizedAnchorLabel(SPANISH, "correo electrónico");
        correoElectronico.setLocalizedAnchoredLabel(ENGLISH, "address");
        correoElectronico.setLocalizedAnchoredLabel(SPANISH, "dirección");
        /**/
        correoElectronicoVerificado.setLocalizedLabel(ENGLISH, "verified email");
        correoElectronicoVerificado.setLocalizedLabel(SPANISH, "correo electrónico verificado");
        /**/
        correoCuentaGoogle.setLocalizedLabel(ENGLISH, "google account email");
        correoCuentaGoogle.setLocalizedLabel(SPANISH, "correo cuenta google");
        correoCuentaGoogle.setLocalizedDescription(ENGLISH, "user's primary Google account email address");
        correoCuentaGoogle.setLocalizedDescription(SPANISH, "dirección de correo electrónico principal de la cuenta Google del usuario");
        /**/
        correoCuentaGoogleVerificado.setLocalizedLabel(ENGLISH, "verified google account email");
        correoCuentaGoogleVerificado.setLocalizedLabel(SPANISH, "correo cuenta google verificado");
        /**/
        numeroTelefonoInteligente.setLocalizedLabel(ENGLISH, "smartphone number");
        numeroTelefonoInteligente.setLocalizedLabel(SPANISH, "número de teléfono inteligente");
        numeroTelefonoInteligente.setLocalizedShortLabel(ENGLISH, "smartphone");
        numeroTelefonoInteligente.setLocalizedShortLabel(SPANISH, "teléfono inteligente");
        numeroTelefonoInteligente.setLocalizedDescription(ENGLISH, "number of a mobile phone capable of running apps (Google Authenticator, WhatsApp, etc.); " + PHONE_REGEX_ENGLISH_DESCRIPTION);
        numeroTelefonoInteligente.setLocalizedDescription(SPANISH, "número de un teléfono móvil capaz de ejecutar aplicaciones (Autenticador de Google, WhatsApp, etc.); " + PHONE_REGEX_SPANISH_DESCRIPTION);
        numeroTelefonoInteligente.setLocalizedShortDescription(ENGLISH, "number of a mobile phone capable of running apps; " + PHONE_REGEX_ENGLISH_DESCRIPTION);
        numeroTelefonoInteligente.setLocalizedShortDescription(SPANISH, "número de un teléfono móvil capaz de ejecutar aplicaciones; " + PHONE_REGEX_SPANISH_DESCRIPTION);
        /**/
        telefonoInteligenteVerificado.setLocalizedLabel(ENGLISH, "verified smartphone");
        telefonoInteligenteVerificado.setLocalizedLabel(SPANISH, "teléfono inteligente verificado");
        /**/
        numeroTelefonoMovil.setLocalizedLabel(ENGLISH, "mobile phone number");
        numeroTelefonoMovil.setLocalizedLabel(SPANISH, "número de teléfono móvil");
        numeroTelefonoMovil.setLocalizedShortLabel(ENGLISH, "mobile phone");
        numeroTelefonoMovil.setLocalizedShortLabel(SPANISH, "teléfono móvil");
        numeroTelefonoMovil.setLocalizedDescription(ENGLISH, "number of a mobile phone capable of receiving SMS messages; " + PHONE_REGEX_ENGLISH_DESCRIPTION);
        numeroTelefonoMovil.setLocalizedDescription(SPANISH, "número de un teléfono móvil capaz de recibir mensajes de texto (SMS); " + PHONE_REGEX_SPANISH_DESCRIPTION);
        numeroTelefonoMovil.setLocalizedShortDescription(ENGLISH, "number of a mobile phone capable of receiving SMS messages; " + PHONE_REGEX_ENGLISH_DESCRIPTION);
        numeroTelefonoMovil.setLocalizedShortDescription(SPANISH, "número de un teléfono móvil capaz de recibir mensajes de texto (SMS); " + PHONE_REGEX_SPANISH_DESCRIPTION);
        /**/
        telefonoMovilVerificado.setLocalizedLabel(ENGLISH, "verified mobile phone");
        telefonoMovilVerificado.setLocalizedLabel(SPANISH, "teléfono móvil verificado");
        /**/
        calendario.setLocalizedLabel(ENGLISH, "calendar");
        calendario.setLocalizedLabel(ENGLISH, "calendario");
        /**/
        esSuperUsuario.setLocalizedAnchorLabel(ENGLISH, "status markers");
        esSuperUsuario.setLocalizedAnchorLabel(SPANISH, "marcas de gestión");
        esSuperUsuario.setLocalizedLabel(ENGLISH, "super-user");
        esSuperUsuario.setLocalizedLabel(SPANISH, "súper-usuario");
        esSuperUsuario.setLocalizedDescription(ENGLISH, "designated as super-user");
        esSuperUsuario.setLocalizedDescription(SPANISH, "designado como súper-usuario");
        esSuperUsuario.setLocalizedShortDescription(ENGLISH, "super-user");
        esSuperUsuario.setLocalizedShortDescription(SPANISH, "súper-usuario");
        /**/
        esSuperAuditor.setLocalizedLabel(ENGLISH, "super-auditor");
        esSuperAuditor.setLocalizedLabel(SPANISH, "súper-auditor");
        esSuperAuditor.setLocalizedDescription(ENGLISH, "designated as super-auditor");
        esSuperAuditor.setLocalizedDescription(SPANISH, "designado como súper-auditor");
        esSuperAuditor.setLocalizedShortDescription(ENGLISH, "super-auditor");
        esSuperAuditor.setLocalizedShortDescription(SPANISH, "súper-auditor");
        /**/
        esUsuarioEspecial.setLocalizedLabel(ENGLISH, "special user");
        esUsuarioEspecial.setLocalizedLabel(SPANISH, "usuario especial");
        esUsuarioEspecial.setLocalizedShortLabel(ENGLISH, "special");
        esUsuarioEspecial.setLocalizedShortLabel(SPANISH, "especial");
        esUsuarioEspecial.setLocalizedDescription(ENGLISH, "special user");
        esUsuarioEspecial.setLocalizedDescription(SPANISH, "usuario especial");
        /**/
        esUsuarioInactivo.setLocalizedLabel(ENGLISH, "inactive user");
        esUsuarioInactivo.setLocalizedLabel(SPANISH, "usuario inactivo");
        esUsuarioInactivo.setLocalizedShortLabel(ENGLISH, "inactive");
        esUsuarioInactivo.setLocalizedShortLabel(SPANISH, "inactivo");
        esUsuarioInactivo.setLocalizedDescription(ENGLISH, "inactive user");
        esUsuarioInactivo.setLocalizedDescription(SPANISH, "usuario inactivo");
        /**/
        esUsuarioModificado.setLocalizedLabel(ENGLISH, "modified user");
        esUsuarioModificado.setLocalizedLabel(SPANISH, "usuario modificado");
        esUsuarioModificado.setLocalizedShortLabel(ENGLISH, "modified");
        esUsuarioModificado.setLocalizedShortLabel(SPANISH, "modificado");
        esUsuarioModificado.setLocalizedDescription(ENGLISH, "modified user");
        esUsuarioModificado.setLocalizedDescription(SPANISH, "usuario modificado");
        /**/
        esUsuarioAutomatico.setLocalizedLabel(ENGLISH, "automatically registered user");
        esUsuarioAutomatico.setLocalizedLabel(SPANISH, "usuario registrado automáticamente");
        esUsuarioAutomatico.setLocalizedShortLabel(ENGLISH, "automatic");
        esUsuarioAutomatico.setLocalizedShortLabel(SPANISH, "automático");
        esUsuarioAutomatico.setLocalizedDescription(ENGLISH, "automatically registered user");
        esUsuarioAutomatico.setLocalizedDescription(SPANISH, "usuario registrado automáticamente");
        esUsuarioAutomatico.setLocalizedShortDescription(ENGLISH, "automatic user");
        esUsuarioAutomatico.setLocalizedShortDescription(SPANISH, "usuario automático");
        /**/
        fechaHoraRegistro.setLocalizedLabel(ENGLISH, "automatic registration timestamp");
        fechaHoraRegistro.setLocalizedLabel(SPANISH, "fecha/hora registro automático");
        fechaHoraRegistro.setLocalizedShortLabel(ENGLISH, "registration timestamp");
        fechaHoraRegistro.setLocalizedShortLabel(SPANISH, "fecha/hora registro");
        fechaHoraRegistro.setLocalizedDescription(ENGLISH, "automatic registration timestamp");
        fechaHoraRegistro.setLocalizedDescription(SPANISH, "fecha/hora de registro automático");
        /**/
        fechaHoraSincronizacion.setLocalizedLabel(ENGLISH, "last synchronization timestamp");
        fechaHoraSincronizacion.setLocalizedLabel(SPANISH, "fecha/hora última sincronización");
        fechaHoraSincronizacion.setLocalizedShortLabel(ENGLISH, "synchronization timestamp");
        fechaHoraSincronizacion.setLocalizedShortLabel(SPANISH, "fecha/hora sincronización");
        fechaHoraSincronizacion.setLocalizedDescription(ENGLISH, "timestamp of last synchronization");
        fechaHoraSincronizacion.setLocalizedDescription(SPANISH, "fecha/hora de la última sincronización");
        /**/
        tipoUsuario.setLocalizedLabel(ENGLISH, "user type");
        tipoUsuario.setLocalizedLabel(SPANISH, "tipo de usuario");
        tipoUsuario.setLocalizedAnchorLabel(ENGLISH, "user type");
        tipoUsuario.setLocalizedAnchorLabel(SPANISH, "tipo de usuario");
        tipoUsuario.setLocalizedAnchoredLabel(ENGLISH, "source");
        tipoUsuario.setLocalizedAnchoredLabel(SPANISH, "origen");
        tipoUsuario.setLocalizedDescription(ENGLISH, "Local, Google, Facebook, Twitter");
        tipoUsuario.setLocalizedDescription(SPANISH, "Local, Google, Facebook, Twitter");
        /**/
        codigoExterno.setLocalizedLabel(ENGLISH, "external code");
        codigoExterno.setLocalizedLabel(SPANISH, "código externo");
        codigoExterno.setLocalizedAnchoredLabel(ENGLISH, "code");
        codigoExterno.setLocalizedAnchoredLabel(SPANISH, "código");
        /**/
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        usuario.setLocalizedDescription(ENGLISH, "user who added or last modified the user");
        usuario.setLocalizedDescription(SPANISH, "usuario que agregó el usuario o lo modificó por última vez");
        /**/
        grupo.setLocalizedLabel(ENGLISH, "user group");
        grupo.setLocalizedLabel(SPANISH, "grupo de usuarios");
        grupo.setLocalizedShortLabel(ENGLISH, "group");
        grupo.setLocalizedShortLabel(SPANISH, "grupo");
        grupo.setLocalizedDescription(ENGLISH, "group to which this user belongs");
        grupo.setLocalizedDescription(SPANISH, "grupo al que pertenece este usuario");
        grupo.setLocalizedTooltip(ENGLISH, "code of the group to which this user belongs");
        grupo.setLocalizedTooltip(SPANISH, "código del grupo al que pertenece este usuario");
        /**/
        // </editor-fold>
    }

    protected Key ix_usuario_0001, ix_usuario_0002, uk_usuario_0001, uk_usuario_0002;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        /**/
        ix_usuario_0001.setUnique(false);
        ix_usuario_0001.newKeyField(correoElectronico);
        /**/
        ix_usuario_0002.setUnique(false);
        ix_usuario_0002.newKeyField(numeroTelefonoMovil);
        /**/
        uk_usuario_0001.setUnique(true);
        uk_usuario_0001.setNullsNotDistinct(false);
        uk_usuario_0001.setDubiousKeyFieldsWarningEnabled(false);
        uk_usuario_0001.newKeyField(tipoUsuario, correoCuentaGoogle);
        /**/
        uk_usuario_0002.setUnique(true);
        uk_usuario_0002.setNullsNotDistinct(false);
        uk_usuario_0002.setDubiousKeyFieldsWarningEnabled(false);
        uk_usuario_0002.newKeyField(tipoUsuario, codigoExterno);
        /**/
    }

    public Instance ADMINISTRADOR;

    public Instance AUDITOR;

    public Instance OPERADOR;

    /**
     * Administrator user instance getter (for velocity templates)
     *
     * @return the administrator user instance
     */
    public Instance getAdministratorUserInstance() {
        return ADMINISTRADOR;
    }

    /**
     * Auditor user instance getter (for velocity templates)
     *
     * @return the auditor user instance
     */
    public Instance getAuditorUserInstance() {
        return AUDITOR;
    }

    /**
     * Basic user instance getter (for velocity templates)
     *
     * @return the basic user instance
     */
    public Instance getBasicUserInstance() {
        return OPERADOR;
    }

    protected static final int ID_ADMINISTRADOR = 101, ID_AUDITOR = 102, ID_OPERADOR = 103;

    @Override
    protected void settleInstances() {
        super.settleInstances();
        /**/
        ADMINISTRADOR.newInstanceField(id, ID_ADMINISTRADOR);
        ADMINISTRADOR.newInstanceField(codigoUsuario, "admin");
        ADMINISTRADOR.newInstanceField(nombreUsuario, "Administrador");
        ADMINISTRADOR.newInstanceField(passwordUsuario, "sesamo");
        ADMINISTRADOR.newInstanceField(esSuperUsuario, true);
        ADMINISTRADOR.newInstanceField(esSuperAuditor, false);
        ADMINISTRADOR.newInstanceField(esUsuarioEspecial, true);
        /**/
        AUDITOR.newInstanceField(id, ID_AUDITOR);
        AUDITOR.newInstanceField(codigoUsuario, "audit");
        AUDITOR.newInstanceField(nombreUsuario, "Auditor");
        AUDITOR.newInstanceField(passwordUsuario, "sesamo");
        AUDITOR.newInstanceField(esSuperUsuario, false);
        AUDITOR.newInstanceField(esSuperAuditor, true);
        AUDITOR.newInstanceField(esUsuarioEspecial, true);
        /**/
        OPERADOR.newInstanceField(id, ID_OPERADOR);
        OPERADOR.newInstanceField(codigoUsuario, "oper");
        OPERADOR.newInstanceField(nombreUsuario, "Operador");
//      OPERADOR.newInstanceField(passwordUsuario, "sesamo");
        OPERADOR.newInstanceField(esSuperUsuario, false);
        OPERADOR.newInstanceField(esSuperAuditor, false);
        OPERADOR.newInstanceField(esUsuarioEspecial, true);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of Usuario's instances">
        ADMINISTRADOR.newInstanceField(codigoUsuario, "admin", ENGLISH);
        ADMINISTRADOR.newInstanceField(codigoUsuario, "admin", SPANISH);
        /**/
        ADMINISTRADOR.newInstanceField(nombreUsuario, "Administrator", ENGLISH);
        ADMINISTRADOR.newInstanceField(nombreUsuario, "Administrador", SPANISH);
        /**/
        AUDITOR.newInstanceField(codigoUsuario, "audit", ENGLISH);
        AUDITOR.newInstanceField(codigoUsuario, "audit", SPANISH);
        /**/
        AUDITOR.newInstanceField(nombreUsuario, "Auditor", ENGLISH);
        AUDITOR.newInstanceField(nombreUsuario, "Auditor", SPANISH);
        /**/
        OPERADOR.newInstanceField(codigoUsuario, "oper", ENGLISH);
        OPERADOR.newInstanceField(codigoUsuario, "oper", SPANISH);
        /**/
        OPERADOR.newInstanceField(nombreUsuario, "Operator", ENGLISH);
        OPERADOR.newInstanceField(nombreUsuario, "Operador", SPANISH);
        // </editor-fold>
    }

    protected Segment usuariosEspeciales, usuariosOrdinarios;

    protected Segment usuariosLocales, usuariosExternos;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        usuariosEspeciales = esUsuarioEspecial.isTrue();
        usuariosOrdinarios = esUsuarioEspecial.isFalse();
        usuariosLocales = tipoUsuario.isEqualTo(tipoUsuario.Local);
        usuariosExternos = tipoUsuario.isNotEqualTo(tipoUsuario.Local);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of Usuario's expressions">
        /**/
        usuariosEspeciales.setLocalizedDescription(ENGLISH, "the user is a special user");
        usuariosEspeciales.setLocalizedDescription(SPANISH, "el usuario es un usuario especial");
        usuariosEspeciales.setLocalizedErrorMessage(ENGLISH, "the user is not a special user");
        usuariosEspeciales.setLocalizedErrorMessage(SPANISH, "el usuario no es un usuario especial");
        /**/
        usuariosOrdinarios.setLocalizedDescription(ENGLISH, "the user is not a special user");
        usuariosOrdinarios.setLocalizedDescription(SPANISH, "el usuario no es un usuario especial");
        usuariosOrdinarios.setLocalizedErrorMessage(ENGLISH, "the user is a special user");
        usuariosOrdinarios.setLocalizedErrorMessage(SPANISH, "el usuario es un usuario especial");
        /**/
        usuariosLocales.setLocalizedDescription(ENGLISH, "the user is not a local user");
        usuariosLocales.setLocalizedDescription(SPANISH, "el usuario no es un usuario local");
        usuariosLocales.setLocalizedErrorMessage(ENGLISH, "the user is a local user");
        usuariosLocales.setLocalizedErrorMessage(SPANISH, "el usuario es un usuario local");
        /**/
        usuariosExternos.setLocalizedDescription(ENGLISH, "the user is not a external user");
        usuariosExternos.setLocalizedDescription(SPANISH, "el usuario no es un usuario externo");
        usuariosExternos.setLocalizedErrorMessage(ENGLISH, "the user is a external user");
        usuariosExternos.setLocalizedErrorMessage(SPANISH, "el usuario es un usuario externo");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        nombreUsuario.setModifyingFilter(usuariosLocales);
        archivo.setModifyingFilter(usuariosLocales);
        correoElectronico.setModifyingFilter(usuariosLocales);
        correoCuentaGoogle.setModifyingFilter(usuariosLocales);
        /**/
        archivo.setRenderingFilter(UNTRUTH, true);
        /**/
    }

}
