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
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.MASCULINE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, access = OperationAccess.PUBLIC, rowsLimit = 0)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.TRUE, updates = Kleenean.TRUE, menu = ViewMenuOption.WRITING, responsiveMode = TableResponsiveMode.AUTO)
@EntityDetailView(enabled = Kleenean.TRUE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
public class TipoAccesoAnomalo extends AbstractPersistentEnumerationEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public TipoAccesoAnomalo(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of TipoEvento's attributes">
        setLocalizedLabel(ENGLISH, "anomalous access type");
        setLocalizedLabel(SPANISH, "tipo de acceso anómalo");
        setLocalizedShortLabel(ENGLISH, "type");
        setLocalizedShortLabel(SPANISH, "tipo");
        setLocalizedCollectionLabel(ENGLISH, "Types of Anomalous Accesses");
        setLocalizedCollectionLabel(SPANISH, "Tipos de Accesos Anómalos");
        // </editor-fold>
    }

    @PrimaryKey
    public IntegerProperty numero;

    @VersionProperty
    public LongProperty version;

    @BusinessKey
    public StringProperty codigo;

    public Instance EXITO_ANOMALO;

    public Instance PASSWORD_INVALIDO;

    public Instance USUARIO_DESCONOCIDO;

    public Instance USUARIO_INACTIVO;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.TRUE, responsivePriority = 6)
    @NumericField(type = NumericFieldType.KNOB)
    public IntegerProperty intentosAdvertencia;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.TRUE, responsivePriority = 6)
    @NumericField(type = NumericFieldType.KNOB, step = 5)
    public IntegerProperty minutosAdvertencia;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.TRUE, responsivePriority = 6)
    @NumericField(type = NumericFieldType.KNOB)
    public IntegerProperty intentosAlarma;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(table = Kleenean.TRUE, report = Kleenean.TRUE, update = Kleenean.TRUE, responsivePriority = 6)
    @NumericField(type = NumericFieldType.KNOB, step = 5)
    public IntegerProperty minutosAlarma;

    /*
    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(update = Kleenean.TRUE)
    @StringField(maxLength = 256, validator = EmailConstants.EMAIL_ADDRESS_LIST_VALIDATOR)
    public StringProperty correosAdvertencia;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(update = Kleenean.TRUE)
    @StringField(maxLength = 128, validator = PhoneConstants.PHONE_NUMBER_LIST_VALIDATOR)
    public StringProperty telefonosAdvertencia;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(update = Kleenean.TRUE)
    @StringField(maxLength = 256, validator = EmailConstants.EMAIL_ADDRESS_LIST_VALIDATOR)
    public StringProperty correosAlarma;

    @ColumnField(nullable = Kleenean.TRUE)
    @PropertyField(update = Kleenean.TRUE)
    @StringField(maxLength = 128, validator = PhoneConstants.PHONE_NUMBER_LIST_VALIDATOR)
    public StringProperty telefonosAlarma;

    /**/
    @EntityCollectionField(create = Kleenean.TRUE, update = Kleenean.TRUE, detail = Kleenean.TRUE)
    @OneToMany(targetEntity = UsuarioTipoAccesoAnomalo.class, mappedBy = "tipo", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    public EntityCollection usuarios;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        intentosAdvertencia.setInitialValue(5);
        intentosAdvertencia.setDefaultValue(5);
        intentosAdvertencia.setMinValue(0);
        intentosAdvertencia.setMaxValue(15);
        /**/
        minutosAdvertencia.setInitialValue(10);
        minutosAdvertencia.setDefaultValue(10);
        minutosAdvertencia.setMinValue(0);
        minutosAdvertencia.setMaxValue(60);
        /**/
        intentosAlarma.setInitialValue(10);
        intentosAlarma.setDefaultValue(10);
        intentosAlarma.setMinValue(0);
        intentosAlarma.setMaxValue(15);
        /**/
        minutosAlarma.setInitialValue(20);
        minutosAlarma.setDefaultValue(20);
        minutosAlarma.setMinValue(0);
        minutosAlarma.setMaxValue(60);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of TipoEvento's properties">
        /**/
        numero.setLocalizedLabel(ENGLISH, "type number");
        numero.setLocalizedLabel(SPANISH, "número del tipo");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        codigo.setLocalizedLabel(ENGLISH, "type code");
        codigo.setLocalizedLabel(SPANISH, "código del tipo");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        /**/
        intentosAdvertencia.setLocalizedLabel(ENGLISH, "attempts to warn");
        intentosAdvertencia.setLocalizedLabel(SPANISH, "intentos para advertir");
        intentosAdvertencia.setLocalizedDescription(ENGLISH, "number of consecutive attempts to raise suspicion and generate a warning");
        intentosAdvertencia.setLocalizedDescription(SPANISH, "número de intentos consecutivos para levantar sospecha y generar una advertencia");
        /**/
        minutosAdvertencia.setLocalizedLabel(ENGLISH, "minutes to warn");
        minutosAdvertencia.setLocalizedLabel(SPANISH, "minutos para advertir");
        minutosAdvertencia.setLocalizedDescription(ENGLISH, "period of time, expressed in minutes, "
            + "during which the number of consecutive attempts raises suspicion and generates a warning");
        minutosAdvertencia.setLocalizedDescription(SPANISH, "período de tiempo, expresado en minutos, "
            + "en el que el número de intentos consecutivos levanta sospecha y genera una advertencia");
        /**/
        intentosAlarma.setLocalizedLabel(ENGLISH, "attempts to alarm");
        intentosAlarma.setLocalizedLabel(SPANISH, "intentos para alarmar");
        intentosAlarma.setLocalizedDescription(ENGLISH, "number of consecutive attempts to cause concern and issue an alarm");
        intentosAlarma.setLocalizedDescription(SPANISH, "número de intentos consecutivos para causar preocupación y generar una alarma");
        /**/
        minutosAlarma.setLocalizedLabel(ENGLISH, "minutes to alarm");
        minutosAlarma.setLocalizedLabel(SPANISH, "minutos para alarmar");
        minutosAlarma.setLocalizedDescription(ENGLISH, "period of time, expressed in minutes, "
            + "during which the number of consecutive attempts causes concern and generates an alarm");
        minutosAlarma.setLocalizedDescription(SPANISH, "período de tiempo, expresado en minutos, "
            + "en el que el número de intentos consecutivos causa preocupación y genera una alarma");
        /*
        correosAdvertencia.setLocalizedLabel(ENGLISH, "emails to warn");
        correosAdvertencia.setLocalizedLabel(SPANISH, "correos para advertir");
        correosAdvertencia.setLocalizedDescription(ENGLISH, "email addresses, separated by commas, to which warning messages are sent");
        correosAdvertencia.setLocalizedDescription(SPANISH, "direcciones de correo electrónico, separadas por comas, a las que se envían los mensajes de advertencias");
        /*
        telefonosAdvertencia.setLocalizedLabel(ENGLISH, "phones to warn");
        telefonosAdvertencia.setLocalizedLabel(SPANISH, "teléfonos para advertir");
        telefonosAdvertencia.setLocalizedDescription(ENGLISH, "telephone numbers, in international format and separated by commas, to which warning messages are sent");
        telefonosAdvertencia.setLocalizedDescription(SPANISH, "números de teléfono, en formato internacional y separados por comas, a los que se envían los mensajes de advertencias");
        /*
        correosAlarma.setLocalizedLabel(ENGLISH, "emails to alarm");
        correosAlarma.setLocalizedLabel(SPANISH, "correos para alarmar");
        correosAlarma.setLocalizedDescription(ENGLISH, "email addresses, separated by commas, to which warning messages are sent");
        correosAlarma.setLocalizedDescription(SPANISH, "direcciones de correo electrónico, separadas por comas, a las que se envían los mensajes de alarmas");
        /*
        telefonosAlarma.setLocalizedLabel(ENGLISH, "phones to alarm");
        telefonosAlarma.setLocalizedLabel(SPANISH, "teléfonos para alarmar");
        telefonosAlarma.setLocalizedDescription(ENGLISH, "telephone numbers, in international format and separated by commas, to which alarm messages are sent");
        telefonosAlarma.setLocalizedDescription(SPANISH, "números de teléfono, en formato internacional y separados por comas, a los que se envían los mensajes de alarmas");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleInstances() {
        super.settleInstances();
        // <editor-fold defaultstate="collapsed" desc="localization of TipoEvento's instances">
        /**/
        EXITO_ANOMALO.newInstanceField(codigo, "Anomalous Success", ENGLISH);
        EXITO_ANOMALO.newInstanceField(codigo, "Éxito anómalo", SPANISH);
        /**/
        PASSWORD_INVALIDO.newInstanceField(codigo, "Invalid password", ENGLISH);
        PASSWORD_INVALIDO.newInstanceField(codigo, "Contraseña inválida", SPANISH);
        /**/
        USUARIO_DESCONOCIDO.newInstanceField(codigo, "Unknown user attempt", ENGLISH);
        USUARIO_DESCONOCIDO.newInstanceField(codigo, "Intento de usuario desconocido", SPANISH);
        /**/
        USUARIO_INACTIVO.newInstanceField(codigo, "Inactive user attempt", ENGLISH);
        USUARIO_INACTIVO.newInstanceField(codigo, "Intento de usuario inactivo", SPANISH);
        /**/
        // </editor-fold>
    }

    Check check111, check112, check113, check114;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        check111 = intentosAdvertencia.isGreaterOrEqualTo(3).and(intentosAdvertencia.isLessOrEqualTo(15));
        check111.setLocalizedDescription(ENGLISH, " attempts to warn is between 3 and 15");
        check111.setLocalizedDescription(SPANISH, " intentos para advertir está entre 3 y 15");
        check111.setLocalizedErrorMessage(ENGLISH, " attempts to warn is less than 3 or greater than 15");
        check111.setLocalizedErrorMessage(SPANISH, " intentos para advertir es menor que 3 o mayor que 15");
        /**/
        check112 = minutosAdvertencia.isGreaterOrEqualTo(5).and(minutosAdvertencia.isLessOrEqualTo(60));
        check112.setLocalizedDescription(ENGLISH, " minutes to warn is between 5 and 60");
        check112.setLocalizedDescription(SPANISH, " minutos para advertir está entre 5 y 60");
        check112.setLocalizedErrorMessage(ENGLISH, " minutes to warn is less than 5 or greater than 60");
        check112.setLocalizedErrorMessage(SPANISH, " minutos para advertir es menor que 5 o mayor que 60");
        /**/
        check113 = intentosAlarma.isGreaterOrEqualTo(3).and(intentosAlarma.isLessOrEqualTo(15));
        check113.setLocalizedDescription(ENGLISH, " attempts to alarm is between 3 and 15");
        check113.setLocalizedDescription(SPANISH, " intentos para alarmar está entre 3 y 15");
        check113.setLocalizedErrorMessage(ENGLISH, " attempts to alarm is less than 3 or greater than 15");
        check113.setLocalizedErrorMessage(SPANISH, " intentos para alarmar es menor que 3 o mayor que 15");
        /**/
        check114 = minutosAlarma.isGreaterOrEqualTo(5).and(minutosAlarma.isLessOrEqualTo(60));
        check114.setLocalizedDescription(ENGLISH, " minutes to alarm is between 5 and 60");
        check114.setLocalizedDescription(SPANISH, " minutos para alarmar está entre 5 y 60");
        check114.setLocalizedErrorMessage(ENGLISH, " minutes to alarm is less than 5 or greater than 60");
        check114.setLocalizedErrorMessage(SPANISH, " minutos para alarmar es menor que 5 o mayor que 60");
        /**/
    }

}
