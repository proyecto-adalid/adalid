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
@EntitySelectOperation(enabled = Kleenean.TRUE, onload = SelectOnloadOption.EXECUTE, sortOption = SortOption.DESC)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.TRUE, responsiveMode = TableResponsiveMode.PRIORITY)
@EntityDetailView(enabled = Kleenean.TRUE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
@EntityWarnings(aboutBusinessKey = Kleenean.FALSE)
public class AccesoAnomalo extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public AccesoAnomalo(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of EventoAcceso's attributes">
        setLocalizedLabel(ENGLISH, "anomalous access");
        setLocalizedLabel(SPANISH, "acceso anómalo");
        setLocalizedCollectionLabel(ENGLISH, "Anomalous Accesses");
        setLocalizedCollectionLabel(SPANISH, "Accesos Anómalos");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Anomalous Access") + " represents an event that "
            + "raises suspicion and generates a warning, or causes concern and issues an alarm."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Accesos Anómalos") + " representa un evento que "
            + "levanta sospecha y genera una advertencia, o causa preocupación y emite una alarma."
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, "anomalous access that generates a warning or issues an alarm");
        setLocalizedShortDescription(SPANISH, "acceso anómalo que genera una advertencia o emite una alarma");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @ColumnField(nullable = Kleenean.FALSE, indexed = Kleenean.TRUE)
    @PropertyField(responsivePriority = 1, table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    public TimestampProperty fechaHora;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 1, table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    public SeveridadAccesoAnomalo severidad;

    @ColumnField(nullable = Kleenean.FALSE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 2, table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    public TipoAccesoAnomalo tipo;

    @ColumnField(nullable = Kleenean.TRUE)
//  20231209: remove foreign-key referring to Usuario because it might cause ARJUNA012117 and/or ARJUNA012121
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(responsivePriority = 3, table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    @QueryMapping(mapKeyProperties = Kleenean.FALSE)
    public Usuario usuario;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(responsivePriority = 4, table = Kleenean.TRUE, search = Kleenean.TRUE, report = Kleenean.TRUE, heading = Kleenean.FALSE)
    @StringField(maxLength = MAX_EMAIL_ADDRESS_LENGTH, displayLength = 36) // maxLength = 36 until 01/12/2023
    public StringProperty codigoUsuario;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.TRUE)
    public IntegerProperty intentos;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(responsivePriority = 6, table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.TRUE)
    public IntegerProperty minutos;

    @ColumnField(nullable = Kleenean.TRUE)
    @StringField(maxLength = 256)
    public StringProperty correos;

    @ColumnField(nullable = Kleenean.TRUE)
    @StringField(maxLength = 128)
    public StringProperty telefonos;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        // <editor-fold defaultstate="collapsed" desc="localization of EventoAcceso's properties">
        /**/
        fechaHora.setLocalizedLabel(ENGLISH, "date/time");
        fechaHora.setLocalizedLabel(SPANISH, "fecha/hora");
        /**/
        codigoUsuario.setLocalizedLabel(ENGLISH, "user code");
        codigoUsuario.setLocalizedLabel(SPANISH, "código del usuario");
        /**/
        correos.setLocalizedLabel(ENGLISH, "emails");
        correos.setLocalizedLabel(SPANISH, "correos");
        correos.setLocalizedDescription(ENGLISH, "email addresses to which this anomaly message was sent");
        correos.setLocalizedDescription(SPANISH, "direcciones de correo electrónico a las que se envió el mensaje de esta anomalía");
        /**/
        telefonos.setLocalizedLabel(ENGLISH, "phones");
        telefonos.setLocalizedLabel(SPANISH, "teléfonos");
        telefonos.setLocalizedDescription(ENGLISH, "telephone numbers to which this anomaly message was sent");
        telefonos.setLocalizedDescription(SPANISH, "números de teléfono a los que se envió el mensaje de esta anomalía");
        /**/
        // </editor-fold>
    }

}
