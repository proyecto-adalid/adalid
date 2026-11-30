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

import adalid.commons.bundles.*;
import adalid.commons.util.StrUtils;
import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import java.util.Locale;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.TRUE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.FEMININE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE, access = OperationAccess.PUBLIC, rowsLimit = 0)
@EntityInsertOperation(enabled = Kleenean.FALSE)
@EntityUpdateOperation(enabled = Kleenean.FALSE)
@EntityDeleteOperation(enabled = Kleenean.FALSE)
@EntityTableView(enabled = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.FALSE)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
@EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.CHARACTER_KEY)
public class ClaseFabricador extends AbstractPersistentEnumerationEntity {

    private static final Logger logger = LogManager.getLogger(ClaseFabricador.class);

    private static final String PREFIJO_PAQUETE = "project_root_package_name.";

    private static final String PAQUETE_CONTROL = PREFIJO_PAQUETE + "lib.core.control";

    private static final String PREFIJO_FABRICA = "FabricadorConjunto";

    protected static final String DEFAULT_PACKAGE_PREFIX = PREFIJO_PAQUETE;

    protected static final String DEFAULT_CUSTOM_PACKAGE = PAQUETE_CONTROL + ".custom";

    protected static final String DEFAULT_FACTORY_PREFIX = PREFIJO_FABRICA;

    public static final String FCSS_VALIDATOR = "fcssValidator";

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public ClaseFabricador(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @PrimaryKey
    public IntegerProperty numero;

    @BusinessKey
    @StringField(maxLength = 100)
    @PropertyField(overlay = Kleenean.TRUE)
    public StringProperty codigo;

    @ColumnField(nullable = Kleenean.FALSE)
    @StringField(maxLength = 100)
    @PropertyField(overlay = Kleenean.TRUE)
    public StringProperty codigoClaseRecurso;

    @ColumnField(nullable = Kleenean.FALSE)
    @StringField(maxLength = 200)
    public StringProperty nombreClaseFabricador;

    @StringField(maxLength = 200)
    public StringProperty codigoConjuntoSegmento;

    @StringField(maxLength = 200)
    public StringProperty nombreConjuntoSegmento;

    @DescriptionProperty
    @StringField(maxLength = 0)
    public StringProperty descripcionConjuntoSegmento;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(overlay = Kleenean.TRUE)
    public BooleanProperty elemental;

    public Instance C01, C02, C03, C04, C05, C06;

    public Instance C0A, C0B, C0C, C0D, C0E, C0F, C0G;

    public Instance C07, C08;

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of ClaseFabricador's attributes">
        setLocalizedLabel(ENGLISH, "segment set factory class");
        setLocalizedLabel(SPANISH, "clase de fabricador de conjunto de segmentos");
        setLocalizedShortLabel(ENGLISH, "factory class");
        setLocalizedShortLabel(SPANISH, "clase de fabricador");
        setLocalizedCollectionLabel(ENGLISH, "Segment Set Factory Classes");
        setLocalizedCollectionLabel(SPANISH, "Clases de Fabricador de Conjunto de Segmentos");
        setLocalizedCollectionShortLabel(ENGLISH, "Factory Classes");
        setLocalizedCollectionShortLabel(SPANISH, "Clases de Fabricador");
        // </editor-fold>
    }

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        elemental.setInitialValue(false);
        elemental.setDefaultValue(false);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of ClaseFabricador's properties">
        /**/
        numero.setLocalizedLabel(ENGLISH, "factory class number");
        numero.setLocalizedLabel(SPANISH, "número de la clase de fabricador");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        codigo.setLocalizedLabel(ENGLISH, "factory class code");
        codigo.setLocalizedLabel(SPANISH, "código de la clase de fabricador");
        codigo.setLocalizedShortLabel(ENGLISH, "code");
        codigo.setLocalizedShortLabel(SPANISH, "código");
        /**/
        codigoClaseRecurso.setLocalizedLabel(ENGLISH, "resource class code");
        codigoClaseRecurso.setLocalizedLabel(SPANISH, "código de la clase de recurso");
        codigoClaseRecurso.setLocalizedShortLabel(ENGLISH, "resource class code");
        codigoClaseRecurso.setLocalizedShortLabel(SPANISH, "código clase recurso");
        /**/
        nombreClaseFabricador.setLocalizedLabel(ENGLISH, "factory class name");
        nombreClaseFabricador.setLocalizedLabel(SPANISH, "nombre de la clase de fabricador");
        nombreClaseFabricador.setLocalizedShortLabel(ENGLISH, "factory class name");
        nombreClaseFabricador.setLocalizedShortLabel(SPANISH, "nombre clase fabricador");
        /**/
        codigoConjuntoSegmento.setLocalizedLabel(ENGLISH, "segment set code");
        codigoConjuntoSegmento.setLocalizedLabel(SPANISH, "código del conjunto de segmentos");
        /**/
        nombreConjuntoSegmento.setLocalizedLabel(ENGLISH, "segment set name");
        nombreConjuntoSegmento.setLocalizedLabel(SPANISH, "nombre del conjunto de segmentos");
        /**/
        descripcionConjuntoSegmento.setLocalizedLabel(ENGLISH, "segment set description");
        descripcionConjuntoSegmento.setLocalizedLabel(SPANISH, "descripción del conjunto de segmentos");
        /**/
        elemental.setLocalizedDescription(ENGLISH, "the factory class requires a set of explicitly defined elements");
        elemental.setLocalizedDescription(SPANISH, "la clase de fabricador requiere un conjunto de elementos definidos explícitamente");
        elemental.setLocalizedLabel(ENGLISH, "requires elements");
        elemental.setLocalizedLabel(SPANISH, "requiere elementos");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleInstances() {
        super.settleInstances();
        /**/
        setInstanceFields(C01, "usuario", "UsuariosSupervisados");
        setInstanceFields(C02, "usuario", "UsuariosSupervisadosDirectamente");
        setInstanceFields(C03, "usuario", "UsuariosSupervisadosSinIncluirSupervisor");
        setInstanceFields(C04, "usuario", "UsuariosSupervisadosDirectamenteSinIncluirSupervisor");
        setInstanceFields(C05, "usuario", "UsuariosUsuarioActual");
        setInstanceFields(C06, "usuario", "UsuariosUsuarioOperacionesCalendarizadas");
        setInstanceFields(C07, "usuario", "UsuariosSupervisadosIndirectamente");
        setInstanceFields(C08, "usuario", "UsuariosSupervisadosIndirectamenteSinIncluirSupervisor");
        /**/
        setInstanceFields(C0A, "grupo_usuario", "GrupoDelUsuarioActual");
        setInstanceFields(C0B, "grupo_usuario", "GrupoDelUsuarioActualConSusSubgrupos");
        setInstanceFields(C0C, "grupo_usuario", "GrupoDelUsuarioActualConSusSubgruposDirectos");
        setInstanceFields(C0D, "grupo_usuario", "SubgruposDelGrupoDelUsuarioActual");
        setInstanceFields(C0E, "grupo_usuario", "SubgruposDirectosDelGrupoDelUsuarioActual");
        setInstanceFields(C0F, "grupo_usuario", "GruposDelConjuntoConSusSubgrupos", true);
        setInstanceFields(C0G, "grupo_usuario", "GruposDelConjuntoConSusSubgruposDirectos", true);
        /**/
    }

    private void setInstanceFields(Instance clase, String tabla, String conjunto) {
        setInstanceFields(clase, tabla, conjunto, false);
    }

    private void setInstanceFields(Instance clase, String tabla, String conjunto, boolean elementado) {
        String codigoClaseFabricador = PREFIJO_FABRICA + conjunto;
        clase.newInstanceField(codigo, codigoClaseFabricador);
        clase.newInstanceField(codigoClaseRecurso, tabla);
        clase.newInstanceField(nombreClaseFabricador, PAQUETE_CONTROL + "." + codigoClaseFabricador);
        clase.newInstanceField(elemental, elementado);
        setInstanceFields(clase, codigoClaseFabricador, ENGLISH);
        setInstanceFields(clase, codigoClaseFabricador, SPANISH);
    }

    private void setInstanceFields(Instance clase, String codigoClaseFabricador, Locale locale) {
        String code = Bundle.getTrimmedToNullString(codigoClaseFabricador + ".code", locale);
        String name = Bundle.getTrimmedToNullString(codigoClaseFabricador + ".name", locale);
        String description = Bundle.getTrimmedToNullString(codigoClaseFabricador + ".description", locale);
        clase.newInstanceField(codigoConjuntoSegmento, code, locale);
        clase.newInstanceField(nombreConjuntoSegmento, name, locale);
        clase.newInstanceField(descripcionConjuntoSegmento, description, locale);
    }

    protected void setInstanceFields(Instance instance, int instanceNumber, String instanceCode, String tableName, String packageName,
        String segmentSetCode, String segmentSetName, String segmentSetDescription) {
        if (instance == null) {
            logger.fatal("ClaseFabricador.setInstanceFields \"instance\" parameter is null");
            Project.increaseParserErrorCount();
            return;
        }
        /**/
        instanceCode = StringUtils.trimToNull(instanceCode);
        tableName = StringUtils.trimToNull(tableName);
        packageName = StringUtils.trimToNull(packageName);
        segmentSetCode = StringUtils.trimToNull(segmentSetCode);
        segmentSetName = StringUtils.trimToNull(segmentSetName);
        segmentSetDescription = StringUtils.trimToNull(segmentSetDescription);
        /**/
        if (instanceNumber < 1000) {
            instanceNumber = 1000;
            logger.error(instance.getName() + " instance number is less than 1000");
            Project.increaseParserErrorCount();
        }
        if (tableName == null) {
            tableName = StrUtils.getSnakeCase(instance.getName());
            logger.error(instance.getName() + " table name is null");
            Project.increaseParserErrorCount();
        } else {
            tableName = StrUtils.getSnakeCase(tableName);
        }
        if (segmentSetCode == null) {
            segmentSetCode = instance.getName();
            logger.error(instance.getName() + " segment set code is null");
            Project.increaseParserErrorCount();
        }
        if (segmentSetName == null) {
            segmentSetName = instance.getName();
            logger.error(instance.getName() + " segment set name is null");
            Project.increaseParserErrorCount();
        }
        if (instanceCode == null) {
            instanceCode = DEFAULT_FACTORY_PREFIX + StringUtils.capitalize(segmentSetCode);
        }
        if (packageName == null) {
            packageName = DEFAULT_CUSTOM_PACKAGE;
        } else {
            packageName = DEFAULT_PACKAGE_PREFIX + packageName;
        }
        /*
        logger.warn(instance.getName() + " numero = " + instanceNumber);
        logger.warn(instance.getName() + " codigo = " + instanceCode);
        logger.warn(instance.getName() + " codigoClaseRecurso = " + tableName);
        logger.warn(instance.getName() + " nombreClaseFabricador = " + packageName + "." + instanceCode);
        logger.warn(instance.getName() + " codigoConjuntoSegmento = " + segmentSetCode);
        logger.warn(instance.getName() + " nombreConjuntoSegmento = " + segmentSetName);
        logger.warn(instance.getName() + " descripcionConjuntoSegmento = " + segmentSetDescription);
        /**/
        instance.newInstanceField(numero, instanceNumber);
        instance.newInstanceField(codigo, instanceCode);
        instance.newInstanceField(codigoClaseRecurso, tableName);
        instance.newInstanceField(nombreClaseFabricador, packageName + "." + instanceCode);
        instance.newInstanceField(codigoConjuntoSegmento, segmentSetCode);
        instance.newInstanceField(nombreConjuntoSegmento, segmentSetName);
        instance.newInstanceField(descripcionConjuntoSegmento, segmentSetDescription);
    }

}
