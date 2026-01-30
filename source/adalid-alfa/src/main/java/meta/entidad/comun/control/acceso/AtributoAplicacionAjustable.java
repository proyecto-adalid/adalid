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
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.MASCULINE, startWith = 0)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.TRUE, menu = ViewMenuOption.WRITING)
@EntityExportOperation(enabled = Kleenean.FALSE)
@EntityReportOperation(enabled = Kleenean.FALSE)
public class AtributoAplicacionAjustable extends AbstractPersistentEnumerationEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public AtributoAplicacionAjustable(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @PrimaryKey
    public IntegerProperty numero;

    @VersionProperty
    public LongProperty version;

    @BusinessKey
    @PropertyField(hidden = Kleenean.TRUE)
    public StringProperty codigo;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        /**/
        setLocalizedLabel(ENGLISH, "adjustable application attribute");
        setLocalizedLabel(SPANISH, "atributo ajustable de la aplicación");
        setLocalizedShortLabel(ENGLISH, "adjustable attribute");
        setLocalizedShortLabel(SPANISH, "atributo ajustable");
        setLocalizedCollectionLabel(ENGLISH, "Adjustable Application Attributes");
        setLocalizedCollectionLabel(SPANISH, "Atributos Ajustables de la Aplicación");
        setLocalizedCollectionShortLabel(ENGLISH, "Adjustable Attributes");
        setLocalizedCollectionShortLabel(SPANISH, "Atributos Ajustables");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Adjustable Application Attributes") + " represents an "
            + "application attribute that can be adjusted at runtime."
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Atributos de la Aplicación") + " representa un "
            + "atributo de aplicación que se puede ajustar en tiempo de ejecución."
            + "");
        /**/
    }

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(update = Kleenean.TRUE)
    @NumericField(type = NumericFieldType.KNOB, step = 5)
    public IntegerProperty periodoMonitor;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(update = Kleenean.TRUE)
    public IntegerProperty usuariosAlarma;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(update = Kleenean.TRUE)
    public IntegerProperty incrementoAdvertencia;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        numero.setLocalizedLabel(ENGLISH, "attribute number");
        numero.setLocalizedLabel(SPANISH, "número del atributo ajustable");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        codigo.setLocalizedLabel(ENGLISH, "attribute code");
        codigo.setLocalizedLabel(SPANISH, "código del atributo ajustable");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        /**/
        periodoMonitor.setInitialValue(10);
        periodoMonitor.setDefaultValue(10);
        periodoMonitor.setMinValue(0);
        periodoMonitor.setMaxValue(60);
        /**/
        periodoMonitor.setLocalizedLabel(ENGLISH, "monitor period");
        periodoMonitor.setLocalizedLabel(SPANISH, "período de monitoreo");
        periodoMonitor.setLocalizedDescription(ENGLISH, "period of time, expressed in minutes, "
            + "between successive executions of the logon event monitor;"
            + "changes to this attribute will take effect after the current monitoring period ends");
        periodoMonitor.setLocalizedDescription(SPANISH, "período de tiempo, expresado en minutos, "
            + "entre ejecuciones sucesivas del monitor de eventos de inicio de sesión; "
            + "los cambios a este atributo tendrán efecto después que finalice el período de monitoreo en curso");
        /**/
        usuariosAlarma.setInitialValue(1_000);
        usuariosAlarma.setDefaultValue(1_000);
        usuariosAlarma.setMinValue(1_000);
        usuariosAlarma.setMaxValue(100_000);
        /**/
        usuariosAlarma.setLocalizedLabel(ENGLISH, "users to alarm");
        usuariosAlarma.setLocalizedLabel(SPANISH, "usuarios para alarmar");
        usuariosAlarma.setLocalizedDescription(ENGLISH, "number of users with anomalous access at a given time "
            + "that causes concern and generates an alarm; "
            + "changes to this attribute will take effect after the current monitoring period ends");
        usuariosAlarma.setLocalizedDescription(SPANISH, "número de usuarios con accesos anómalos en un momento dato "
            + "que causa preocupación y genera una alarma; "
            + "los cambios a este atributo tendrán efecto después que finalice el período de monitoreo en curso");
        /**/
        incrementoAdvertencia.setInitialValue(100);
        incrementoAdvertencia.setDefaultValue(100);
        incrementoAdvertencia.setMinValue(100);
        incrementoAdvertencia.setMaxValue(usuariosAlarma.over(4));
        incrementoAdvertencia.setPrimalMaxValue(25_000);
        /**/
        incrementoAdvertencia.setLocalizedLabel(ENGLISH, "increase to warn");
        incrementoAdvertencia.setLocalizedLabel(SPANISH, "incremento para advertir");
        incrementoAdvertencia.setLocalizedDescription(ENGLISH, "increase in the number of users with anomalous access during the period "
            + "that raises suspicion and generates a warning; "
            + "changes to this attribute will take effect after the current monitoring period ends");
        incrementoAdvertencia.setLocalizedDescription(SPANISH, "incremento en el número de usuarios con accesos anómalos durante el período "
            + "que levanta sospecha y genera una advertencia; "
            + "los cambios a este atributo tendrán efecto después que finalice el período de monitoreo en curso");
        /**/
        incrementoAdvertencia.setLocalizedMaximumValueTag(ENGLISH, "quotient of the division of " + b("users to alarm") + " by 4");
        incrementoAdvertencia.setLocalizedMaximumValueTag(SPANISH, "cociente de la división de " + b("usuarios para alarmar") + " entre 4");
        /**/
    }

    public Instance GLOBAL;

    @Override
    protected void settleInstances() {
        super.settleInstances();
        GLOBAL.newInstanceField(numero, 0);
        GLOBAL.newInstanceField(codigo, "global");
    }

    Check check111;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        check111 = periodoMonitor.isGreaterOrEqualTo(5).and(periodoMonitor.isLessOrEqualTo(60));
        check111.setLocalizedDescription(ENGLISH, " monitor period is between 5 and 60");
        check111.setLocalizedDescription(SPANISH, " período de monitoreo está entre 5 y 60");
        check111.setLocalizedErrorMessage(ENGLISH, " monitor period is less than 5 or greater than 60");
        check111.setLocalizedErrorMessage(SPANISH, " período de monitoreo es menor que 5 o mayor que 60");
        /**/
    }

}
