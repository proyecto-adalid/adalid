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
public class UsuarioPassword extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public UsuarioPassword(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of UsuarioContraseña's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "user/password history");
        setLocalizedLabel(SPANISH, "histórico Usuario/Contraseña");
        setLocalizedCollectionLabel(ENGLISH, "User/Password History");
        setLocalizedCollectionLabel(SPANISH, "Histórico Usuario/Contraseña");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("User/Password History") + " represents a "
            + "previous password of an application user."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Histórico Usuario/Contraseña") + " representa un "
            + "contraseña anterior de un usuario de la aplicación."
            + "");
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
    @PropertyField(auditable = Kleenean.FALSE, password = Kleenean.TRUE, hidden = Kleenean.TRUE)
    @StringField(maxLength = 128, displayLength = 36)
    public StringProperty passwordUsuario;

    @ColumnField(nullable = Kleenean.FALSE)
    public DateProperty fechaPassword;

    @ColumnField(nullable = Kleenean.FALSE)
    @StringField(maxLength = 10)
    public StringProperty algoritmo; // MD2, MD5, SHA-1, SHA-256, SHA-384, SHA-512

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        usuario.setLocalizedLabel(ENGLISH, "user");
        usuario.setLocalizedLabel(SPANISH, "usuario");
        /**/
        passwordUsuario.setLocalizedLabel(ENGLISH, "user password");
        passwordUsuario.setLocalizedLabel(SPANISH, "contraseña usuario");
        passwordUsuario.setLocalizedShortLabel(ENGLISH, "password");
        passwordUsuario.setLocalizedShortLabel(SPANISH, "contraseña");
        /**/
        fechaPassword.setLocalizedLabel(ENGLISH, "password date");
        fechaPassword.setLocalizedLabel(SPANISH, "fecha de la contraseña");
        fechaPassword.setLocalizedShortLabel(ENGLISH, "date");
        fechaPassword.setLocalizedShortLabel(SPANISH, "fecha");
        /**/
        fechaPassword.setDefaultValue(CURRENT_DATE);
        fechaPassword.setInitialValue(CURRENT_DATE);

        /**/
    }

}
