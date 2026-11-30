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
import java.lang.reflect.Field;
import meta.entidad.comun.control.acceso.ext.Usuario;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.OPERATION)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE, proofOfPresence = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.TRUE, menu = ViewMenuOption.WRITING, responsiveMode = TableResponsiveMode.PRIORITY)
@EntityDetailView(enabled = Kleenean.FALSE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
@EntityHooks(beforePersist = Kleenean.TRUE, beforeMerge = Kleenean.TRUE, beforeRemove = Kleenean.FALSE, builtIn = true)
@EntityTriggers(beforeValue = Kleenean.TRUE)
public class UsuarioPasskey extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public UsuarioPasskey(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }

    // </editor-fold>
    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings("usuario.grupo");
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of UsuarioContraseña's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "passkey");
        setLocalizedLabel(SPANISH, "passkey");
        setLocalizedCollectionLabel(ENGLISH, "Passkeys");
        setLocalizedCollectionLabel(SPANISH, "Passkeys");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Passkeys") + " represents "
            + "one of the registered passkeys by an application user."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Passkeys") + " representa "
            + "una de las passkey registradas por un usuario de la aplicación."
            + "");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @OwnerProperty
    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(update = Kleenean.FALSE, table = Kleenean.TRUE)
    public Usuario usuario;

    @NameProperty
    public StringProperty nombreDispositivo;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 36)
    public StringProperty aaguid;

    @ColumnField(nullable = Kleenean.FALSE, unique = Kleenean.TRUE)
    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = Project.STRING_INDEX_MAX_LENGTH)
    public StringProperty credencial;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = Project.STRING_FIELD_MAX_LENGTH)
    public StringProperty llaveCose;

    @PropertyField(auditable = Kleenean.FALSE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 128, displayLength = 36)
    public StringProperty verificador;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public LongProperty contador;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty verificada;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty sincronizable;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(hidden = Kleenean.TRUE)
    public BooleanProperty sincronizada;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(update = Kleenean.FALSE, table = Kleenean.TRUE, responsivePriority = 6)
    public TimestampProperty fechaHoraRegistro;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(update = Kleenean.FALSE, table = Kleenean.TRUE, responsivePriority = 6)
    public TimestampProperty fechaHoraUltimoUso;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        usuario.keepCountOn(usuario.passkeysRegistradas);
        /**/
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        /**/
        nombreDispositivo.setLocalizedLabel(ENGLISH, "device name");
        nombreDispositivo.setLocalizedLabel(SPANISH, "nombre del dispositivo");
        nombreDispositivo.setLocalizedDescription(ENGLISH, "Friendly name assigned to identify this device");
        nombreDispositivo.setLocalizedDescription(SPANISH, "Nombre descriptivo asignado para identificar este dispositivo");
        /**/
        aaguid.setLocalizedLabel(ENGLISH, "AAGUID");
        aaguid.setLocalizedLabel(SPANISH, "AAGUID");
        aaguid.setLocalizedDescription(ENGLISH, "Authenticator Attestation Globally Unique Identifier");
        aaguid.setLocalizedDescription(SPANISH, "Identificador único global de atestación del autenticador");
        /**/
        credencial.setLocalizedLabel(ENGLISH, "credential");
        credencial.setLocalizedLabel(SPANISH, "credencial");
        credencial.setLocalizedDescription(ENGLISH, "Base64URL encoded unique identifier for the passkey credential");
        credencial.setLocalizedDescription(SPANISH, "Identificador único de la credencial passkey codificada en Base64URL");
        /**/
        llaveCose.setLocalizedLabel(ENGLISH, "COSE key");
        llaveCose.setLocalizedLabel(SPANISH, "llave pública");
        llaveCose.setLocalizedDescription(ENGLISH, "Base64URL encoded COSE key used to verify authentication signatures");
        llaveCose.setLocalizedDescription(SPANISH, "La llave COSE utilizada para verificar las firmas de autenticación codificada en Base64URL");
        /**/
        verificador.setLocalizedLabel(ENGLISH, "CVC");
        verificador.setLocalizedLabel(SPANISH, "CVC");
        /**/
        contador.setDefaultValue(0);
        contador.setLocalizedLabel(ENGLISH, "sign counter");
        contador.setLocalizedLabel(SPANISH, "contador de firmas");
        contador.setLocalizedDescription(ENGLISH, "Security counter to detect cloned authenticators");
        contador.setLocalizedDescription(SPANISH, "Contador de seguridad para detectar autenticadores clonados");
        /**/
        verificada.setLocalizedLabel(ENGLISH, "user verified");
        verificada.setLocalizedLabel(SPANISH, "usuario verificado");
        verificada.setLocalizedDescription(ENGLISH, "Indicates if the user identity was confirmed via biometrics or PIN during the operation");
        verificada.setLocalizedDescription(SPANISH, "Indica si la identidad del usuario fue confirmada mediante biometría o PIN durante la operación");
        /**/
        sincronizable.setLocalizedLabel(ENGLISH, "backup elegible");
        sincronizable.setLocalizedLabel(SPANISH, "sincronizable");
        sincronizable.setLocalizedDescription(ENGLISH, "Indicates if the credential can be backed up and synchronized across devices (Passkey)");
        sincronizable.setLocalizedDescription(SPANISH, "Indica si la credencial puede ser respaldada y sincronizada entre dispositivos (Passkey)");
        /**/
        sincronizada.setLocalizedLabel(ENGLISH, "backed up");
        sincronizada.setLocalizedLabel(SPANISH, "sincronizada");
        sincronizada.setLocalizedDescription(ENGLISH, "Indicates if the credential is currently backed up in the cloud");
        sincronizada.setLocalizedDescription(SPANISH, "Indica si la credencial se encuentra actualmente respaldada en la nube");
        /**/
        fechaHoraRegistro.setDefaultValue(CURRENT_TIMESTAMP);
        fechaHoraRegistro.setLocalizedLabel(ENGLISH, "registration date");
        fechaHoraRegistro.setLocalizedLabel(SPANISH, "fecha de registro");
        fechaHoraRegistro.setLocalizedDescription(ENGLISH, "Timestamp when the passkey was registered");
        fechaHoraRegistro.setLocalizedDescription(SPANISH, "Marca de tiempo de cuando se registró la passkey");
        /**/
        fechaHoraUltimoUso.setLocalizedLabel(ENGLISH, "last use");
        fechaHoraUltimoUso.setLocalizedLabel(SPANISH, "último uso");
        fechaHoraUltimoUso.setLocalizedDescription(ENGLISH, "The last time this passkey was used for authentication");
        fechaHoraUltimoUso.setLocalizedDescription(SPANISH, "La última vez que esta passkey se utilizó para autenticación");
        /**/
    }

    @Override
    protected void settleLinks() {
        super.settleLinks();
//      linkForeignSegmentProperty(usuario.grupo);
    }

    protected Segment mis;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        mis = usuario.id.isEqualTo(CURRENT_USER_ID);
        /**/
        mis.setLocalizedCollectionShortLabel(ENGLISH, "My passkeys");
        mis.setLocalizedCollectionShortLabel(SPANISH, "Mis passkeys");
        /**/
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        addSelectSegment(mis, true);
    }

}
