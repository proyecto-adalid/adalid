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
package adalid.jee2.meta.proyecto.base;

import adalid.commons.util.*;
import adalid.commons.velocity.*;
import adalid.core.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.jee.JavaWebProject;
import adalid.core.programmers.*;
import adalid.jee2.*;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import meta.entidad.comun.configuracion.basica.Aplicacion;
import meta.entidad.comun.configuracion.basica.ClaseRecurso;
import meta.entidad.comun.configuracion.basica.Dominio;
import meta.entidad.comun.configuracion.basica.Funcion;
import meta.entidad.comun.configuracion.basica.FuncionParametro;
import meta.entidad.comun.configuracion.basica.GrupoProceso;
import meta.entidad.comun.configuracion.basica.Pagina;
import meta.entidad.comun.configuracion.basica.Parametro;
import meta.enumeracion.base.TipoModuloBase;
import meta.modulo.base.ModuloConsulta;
import meta.modulo.base.ModuloProcesamiento;
import meta.modulo.base.ModuloRegistro;
import meta.paquete.base.PaqueteBase;
import meta.paquete.comun.PaqueteConsultaRecursosBasicos;
import meta.paquete.comun.PaqueteProcesamientoRecursosBasicos;
import meta.paquete.comun.PaqueteRegistroRecursosBasicos;
import meta.psm.ProjectAttributeKeys;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Jorge Campins
 */
public abstract class ProyectoJava1 extends ProyectoBase implements JavaWebProject {

    private static final Logger logger = LogManager.getLogger(Project.class);

    private static final long globalApplicationID = 10101L;

    private static final PhoneNumberUtil PHONE_UTIL = PhoneNumberUtil.getInstance();

    protected static final boolean TYPELESS_REALM_NAME = true;

    /**
     * Ruta del directorio de contenido estático de la aplicación en Linux. El directorio debe existir antes de definir las propiedades del sistema en
     * el servidor de aplicaciones y el servidor de aplicaciones se debe configurar para utilizar este directorio en lugar del predeterminado.
     */
    protected static final String CONTENT_ROOT_DIR_LINUX = "content.root.dir.linux";

    /**
     * Ruta del directorio de contenido estático de la aplicación en Windows. El directorio debe existir antes de definir las propiedades del sistema
     * en el servidor de aplicaciones y el servidor de aplicaciones se debe configurar para utilizar este directorio en lugar del predeterminado.
     * Utilice / como separador en lugar de \. Por ejemplo: C:/xyz2ap101/content-root
     */
    protected static final String CONTENT_ROOT_DIR_WINDOWS = "content.root.dir.windows";

    /**
     * Nombre del subdirectorio de contenido estático de la aplicación. Debe ser un nombre válido tanto para Linux como para Windows. El subdirectorio
     * debe existir antes de definir las propiedades del sistema en el servidor de aplicaciones y el servidor de aplicaciones se debe configurar para
     * utilizar este subdirectorio en lugar del predeterminado. El nombre predeterminado del subdirectorio es el alias del proyecto.
     */
    protected static final String CONTENT_ROOT_SUBDIR = "content.root.subdir";

    /**
     * Ruta del directorio HOME de la aplicación en Linux generada con la plataforma de solo base de datos. El directorio debe existir antes de
     * definir las propiedades del sistema en el servidor de aplicaciones y el servidor de aplicaciones se debe configurar para utilizar este
     * directorio en lugar del predeterminado.
     */
    protected static final String DATABASE_HOME_DIR_LINUX = "database.home.dir.linux";

    /**
     * Ruta del directorio HOME de la aplicación en Windows generada con la plataforma de solo base de datos. El directorio debe existir antes de
     * definir las propiedades del sistema en el servidor de aplicaciones y el servidor de aplicaciones se debe configurar para utilizar este
     * directorio en lugar del predeterminado. Utilice / como separador en lugar de \. Por ejemplo: C:/xyz2ap101/database-home
     */
    protected static final String DATABASE_HOME_DIR_WINDOWS = "database.home.dir.windows";

    /**
     * Ruta del directorio HOME de Java en Linux
     */
    protected static final String JAVA_HOME_DIR_LINUX = "java.home.dir.linux";

    /**
     * Ruta del directorio HOME de Java en Windows
     */
    protected static final String JAVA_HOME_DIR_WINDOWS = "java.home.dir.windows";

    /**
     * Plataforma de Java EE (javax o jakarta)
     */
    protected static final String JAVA_PLATFORM = "java.platform";

    /**
     * Plataforma de Java EE (javax o jakarta)
     */
    protected static final String PLATAFORMA_JAVA = JAVA_PLATFORM;

    /**
     * Versión de Jakarta EE
     */
    protected static final String JAKARTA_VERSION = "jakarta.version";

    /**
     * Versión de Jakarta EE
     */
    protected static final String VERSION_JAKARTA = JAKARTA_VERSION;

    /**
     * Versión de Java
     */
    protected static final String JAVA_VERSION = "java.version";

    /**
     * Versión de Java
     */
    protected static final String VERSION_JAVA = JAVA_VERSION;

    /**
     * Versión de JasperReports
     */
    protected static final String JASPERREPORTS_VERSION = "jasperreports.version";

    /**
     * Versión de JasperReports
     */
    protected static final String VERSION_JASPERREPORTS = JASPERREPORTS_VERSION;

    /**
     * Adaptador de Datos predeterminado en Jaspersoft Studio
     */
    protected static final String JASPERREPORTS_DATA_ADAPTER = "jasperreports.data.adapter";

    protected static final String BARCODE4J_VERSION = "net.sf.barcode4j.version";

    protected static final String VERSION_BARCODE4J = BARCODE4J_VERSION;

    protected static final String BATIK_BRIDGE_VERSION = "org.apache.xmlgraphics.batik-bridge.version";

    protected static final String VERSION_BATIK_BRIDGE = BATIK_BRIDGE_VERSION;

    /**
     * quick filter snippet path
     */
    protected static final String QUICK_FILTER_SNIPPET = Constants.QUICK_FILTER_SNIPPET;

    protected static final WebLoginAuthMethod[] SUPPORTED_WEB_AUTH_METHODS = {
        WebLoginAuthMethod.BASIC,
        WebLoginAuthMethod.FORM,
        WebLoginAuthMethod.NONE
    };

    protected static final WebLoginAuthMethod[] SUPPORTED_WEB_API_AUTH_METHODS = {
        WebLoginAuthMethod.BASIC,
        WebLoginAuthMethod.NONE
    };

    protected static final Map<String, String> ENBG = new LinkedHashMap<>(); // Entity Name Bundle Getters

    protected static final Set<String> PAKS; // Package Alias Keyword Set

    static {
        ENBG.put(Aplicacion.class.getSimpleName(), "BundleWebui.getNombreAplicacion");
        ENBG.put(ClaseRecurso.class.getSimpleName(), "BundleDominios.getNombreClaseRecurso");
        ENBG.put(Dominio.class.getSimpleName(), "BundleDominios.getNombreDominio");
//      ENBG.put(DominioParametro.class.getSimpleName(), "BundleParametros.getNombreDominioParametro");
        ENBG.put(Funcion.class.getSimpleName(), "BundleFunciones.getNombreFuncion");
        ENBG.put(FuncionParametro.class.getSimpleName(), "BundleParametros.getNombreFuncionParametro");
        ENBG.put(GrupoProceso.class.getSimpleName(), "BundleFunciones.getNombreGrupoProceso");
//      ENBG.put(OpcionMenu.class.getSimpleName(), "BundleMenus.getNombreOpcionMenu");
        ENBG.put(Pagina.class.getSimpleName(), "BundleWebui.getNombrePagina");
        ENBG.put(Parametro.class.getSimpleName(), "BundleParametros.getNombreParametro");
        /**/
        PAKS = AbstractJavaProgrammer.getJavaKeywords();
        PAKS.add("context");
        PAKS.add("pages");
    }

    public static String getEntityNameBundleGetter(Entity entity) {
        return entity == null ? null : getEntityNameBundleGetter(entity.getName());
    }

    public static String getEntityNameBundleGetter(String entityName) {
        return entityName == null ? null : ENBG.get(entityName);
    }

    public ProyectoJava1() {
        super();
        initializeContextParameters();
        initializeImageFiles();
        initializeJobSchedules();
    }

    @Override
    public boolean beforeWriting() {
        boolean beforeWriting = super.beforeWriting();
        boolean webAppMapIsOK = checkWebApplicationMap();
        return beforeWriting && webAppMapIsOK;
    }

    public long getGlobalApplicationID() {
        return globalApplicationID;
    }

    protected ModuloConsulta consulta;

    protected ModuloProcesamiento procesamiento;

    protected ModuloRegistro registro;

    protected PaqueteConsultaRecursosBasicos consultaRecursosBasicos;

    protected PaqueteProcesamientoRecursosBasicos procesamientoRecursosBasicos;

    protected PaqueteRegistroRecursosBasicos registroRecursosBasicos;

    protected final ImageFile pageBookmarkIcon = new ImageFile("PBI");

    protected final ImageFile headerLeftBanner = new ImageFile("HLB");

    protected final ImageFile headerRightBanner = new ImageFile("HRB");

    protected final ImageFile welcomePageBanner = new ImageFile("WPB");

    protected final ImageFile changePasswordBanner = new ImageFile("CPB");

    protected final ImageFile helpPageLogo = new ImageFile("HPL");

    private final List<ImageFile> _headerBannerList = new ArrayList<>();

    private final List<String> _predefinedHeaderBannerNames = new ArrayList<>();

    protected final AutoPreserve autoPreserve = new AutoPreserve();

    protected final XlintSettings xlintSettings = new XlintSettings();

    protected final StrongPasswordValidatorRules strongPasswordValidatorRules = new StrongPasswordValidatorRules();

    protected final JobSchedule nativeProcessMonitorSchedule = new JobSchedule("nativeProcessMonitorSchedule");

    protected final JobSchedule taskNotifierSchedule = new JobSchedule("taskNotifierSchedule");

    protected final JobSchedule dailyProcessSchedule = new JobSchedule("dailyProcessSchedule");

    protected final JobSchedule weeklyProcessSchedule = new JobSchedule("weeklyProcessSchedule");

    protected final JobSchedule monthlyProcessSchedule = new JobSchedule("monthlyProcessSchedule");

    private final List<JobSchedule> _jobScheduleList = new ArrayList<>();

    private final List<String> _predefinedJobScheduleNames = new ArrayList<>();

    private final Map<ProjectModuleType, Map<String, String>> _contextParameters = new LinkedHashMap<>();

    private final Map<String, WebApplication> _webApplicationMap = new LinkedHashMap<>();

    public Map<String, WebApplication> getWebApplicationMap() {
        return _webApplicationMap;
    }

    private boolean _webApplicationMapFinalized;

    private boolean checkWebApplicationMap() {
        String code = getWebProjectName();
        WebApplication webapp = _webApplicationMap.get(code);
        if (webapp == null) {
            webapp = addWebApplication(WebApplication.of(code, null, null, false));
        }
        _webApplicationMapFinalized = true;
        if (webapp == null) {
            return false;
        }
        webapp.setId(globalApplicationID);
        logger.trace("web application " + code + " has been updated: ID=" + webapp.getNumericCode());
        Map<String, WebApplication> map = new LinkedHashMap<>();
        map.put(code, webapp);
        map.putAll(_webApplicationMap);
        _webApplicationMap.clear();
        _webApplicationMap.putAll(map);
        return true;
    }

    /**
     * El método addWebApplication se utiliza para agregar una aplicación a la lista de aplicaciones Web del proyecto. Por lo general, en todo
     * proyecto se genera automáticamente una sola aplicación Web; esté método permite agregar aplicaciones adicionales y, por lo tanto, suele
     * utilizarse solamente en proyectos maestros que generan una base de datos compartida por múltiples aplicaciones.
     *
     * @param webapp la aplicación Web a agregar. Para construir una aplicación Web se utiliza el método estático of de la clase WebApplication
     * @return aplicación Web
     */
    protected WebApplication addWebApplication(WebApplication webapp) {
        if (webapp == null) {
            logger.error("web application argument is null");
        } else {
            String code = webapp.getCode();
            if (code == null) {
                logger.error("code of " + webapp + " is null and therefore this web application was not added");
            } else if (_webApplicationMapFinalized) {
                logger.error("web application " + code + " was not added; web applications must be added in the configureBuilder method");
            } else if (_webApplicationMap.containsKey(code)) {
                logger.warn("web application " + code + " has already been added and has not been replaced");
                increaseWriterWarnings(1);
                return webapp;
            } else {
                _webApplicationMap.put(code, webapp);
                Long id = webapp.getId();
                if (id != null && id == globalApplicationID) {
                    webapp.setId(null);
                }
                logger.trace("web application \"" + code + "\" has been added; ID=" + webapp.getNumericCode());
                return webapp;
            }
        }
        increaseWriterErrors(1);
        return null;
    }

    private void initializeContextParameters() {
        _contextParameters.put(ProjectModuleType.WEB, new LinkedHashMap<>());
        _contextParameters.put(ProjectModuleType.WEB_API, new LinkedHashMap<>());
    }

    /**
     * El método addWebContextParameter se utiliza para agregar un parámetro de contexto al descriptor de implementación del módulo web (archivo
     * web.xml).
     *
     * @param key nombre del parámetro
     * @param value valor del parámetro
     */
    public void addWebContextParameter(String key, String value) {
        if (StringUtils.isNotBlank(key) && StringUtils.isNotBlank(value)) {
            _contextParameters.get(ProjectModuleType.WEB).put(key, value);
        }
    }

    public Map<String, String> getWebContextParameters() {
        return _contextParameters.get(ProjectModuleType.WEB);
    }

    /**
     * El método addWebApiContextParameter se utiliza para agregar un parámetro de contexto al descriptor de implementación del módulo web-api
     * (archivo web.xml).
     *
     * @param key nombre del parámetro
     * @param value valor del parámetro
     */
    public void addWebApiContextParameter(String key, String value) {
        if (StringUtils.isNotBlank(key) && StringUtils.isNotBlank(value)) {
            _contextParameters.get(ProjectModuleType.WEB_API).put(key, value);
        }
    }

    public Map<String, String> getWebApiContextParameters() {
        return _contextParameters.get(ProjectModuleType.WEB_API);
    }

    private void initializeImageFiles() {
        addImageFile(pageBookmarkIcon);
        addImageFile(headerLeftBanner);
        addImageFile(headerRightBanner);
        addImageFile(welcomePageBanner);
        addImageFile(changePasswordBanner);
        addImageFile(helpPageLogo);
        /**/
        pageBookmarkIcon.path = "/resources/images/base/favicon.png";
        pageBookmarkIcon.height = 16;
        /**/
        headerLeftBanner.path = "/resources/images/base/index_hlb.png";
        headerLeftBanner.height = 36;
        /**/
        headerRightBanner.path = "/resources/images/base/index_hrb.png";
        headerRightBanner.height = 36;
        /**/
        welcomePageBanner.path = "/resources/images/base/index.png";
        welcomePageBanner.height = 200;
        /**/
        changePasswordBanner.path = "/resources/images/base/index.png";
        changePasswordBanner.width = 250;
        /**/
        helpPageLogo.path = "/resources/images/base/logo.png";
        helpPageLogo.height = 60;
        /**/
    }

    /**
     * @return the header banner list
     */
    public List<ImageFile> getImageFileList() {
        return _headerBannerList;
    }

    private void addImageFile(ImageFile imageFile) {
        _headerBannerList.add(imageFile);
        _predefinedHeaderBannerNames.add(imageFile.getImageFileName());
    }

    public StrongPasswordValidatorRules getStrongPasswordValidatorRules() {
        return strongPasswordValidatorRules;
    }

    private void initializeJobSchedules() {
        addJobSchedule(nativeProcessMonitorSchedule);
        addJobSchedule(taskNotifierSchedule);
        addJobSchedule(dailyProcessSchedule);
        addJobSchedule(weeklyProcessSchedule);
        addJobSchedule(monthlyProcessSchedule);
//      @Schedule(hour = "*", minute = "*/10", persistent = false) // cada 10 minutos
        nativeProcessMonitorSchedule.hour = "*";
        nativeProcessMonitorSchedule.minute = "*/10";
//      @Schedule(hour = "*", minute = "*/15", persistent = false) // cada cuarto de hora
        taskNotifierSchedule.hour = "*";
        taskNotifierSchedule.minute = "*/15";
        taskNotifierSchedule.second = "30";
//      @Schedule(hour = "4") // todos los dias, a las 4:00 AM
        dailyProcessSchedule.hour = "4";
//      @Schedule(dayOfWeek = "Mon", hour = "2") // los lunes, a las 2:00 AM
        weeklyProcessSchedule.hour = "2";
        weeklyProcessSchedule.dayOfWeek = "Mon";
//      @Schedule(dayOfMonth = "1", hour = "0") // los primeros de mes, a las 12:00 AM
        monthlyProcessSchedule.hour = "0";
        monthlyProcessSchedule.dayOfMonth = "1";
    }

    /**
     * @return the job schedule list
     */
    public List<JobSchedule> getJobScheduleList() {
        return _jobScheduleList;
    }

    private void addJobSchedule(JobSchedule jobSchedule) {
        _jobScheduleList.add(jobSchedule);
        _predefinedJobScheduleNames.add(jobSchedule.getJobScheduleName());
    }

    /**
     * El método addJobSchedule permite agregar horarios adicionales para que sean incluidos en la aplicación generada. Después de agregar un horario,
     * éste se puede configurar de la misma forma que los horarios predefinidos.
     *
     * El método addJobSchedule se debe ejecutar en el método configureGenerator del proyecto maestro.
     *
     * @param name nombre del horario; debe ser un identificador válido de Java y no puede ser el nombre de un horario predefinido. A partir del
     * nombre del horario se obtiene el nombre de la correspondiente clase generada.
     * @return el horario agregado
     */
    protected JobSchedule addJobSchedule(String name) {
        int size = 1 + _jobScheduleList.size();
        String scheduleName = "JobSchedule" + size;
        String remarks = "; the name of the added job schedule will be \"" + scheduleName + "\"";
        String givenName = StringUtils.trimToNull(name);
        if (givenName == null) {
            logger.warn("the argument to addJobSchedule is null" + remarks);
        } else if (!givenName.matches("^[a-zA-Z][a-zA-Z0-9]*$")) {
            logger.warn("\"" + givenName + "\" is an invalid job schedule name" + remarks);
        } else if (_predefinedJobScheduleNames.stream().anyMatch(givenName::equalsIgnoreCase)) {
            logger.warn("\"" + givenName + "\" is a predefined job schedule name" + remarks);
        } else {
            scheduleName = givenName;
        }
        String previousName;
        for (JobSchedule jobSchedule : _jobScheduleList) {
            previousName = jobSchedule.getJobScheduleName();
            if (scheduleName.equalsIgnoreCase(previousName)) {
                logger.warn("job schedule \"" + previousName + "\" has already been added; keeping the previously added one");
                return jobSchedule;
            }
        }
        JobSchedule jobSchedule = new JobSchedule(scheduleName);
        _jobScheduleList.add(jobSchedule);
        return jobSchedule;
    }

    @Override
    protected void finalizeParsing() {
        if (_e164RegionCode == null) {
            logger.error("E.164 region code was not specified; call setE164RegionCode(region code) inside configureBuilder()");
            increaseErrorCount();
        } else {
            logger.info("project E.164 region set to {} (country calling code +{})", _e164RegionCode, _e164CountryCallingCode);
        }
    }

    @Override
    public boolean analyze() {
        boolean analyzed = super.analyze();
        analyzed &= analyzePackages();
        return analyzed;
    }

    private String _addOnsProjectName;

    private String _earProjectName;

    private String _ejbProjectName;

    private String _libProjectName;

    private String _libDirProjectName;

    private String _resourcesProjectName;

    private String _webProjectName;

    private String _webApiProjectName;

    private String _rootPackageName;

    private String _persistenceRootPackageName;

    private String _googleCloudStorageBucket;

    private String _googleRecaptchaSiteKey;

    private String _googleRecaptchaSecretKey;

    private String _projectFilterSnippetPath;

    private String _e164RegionCode;

    int _e164CountryCallingCode;

    private int _projectChangeForgottenPasswordTimeout = 2;

    private int _twoFactorVerificationTimeout = 2;

    /* deprecated in favor of XlintSettings on 04/06/2024
    private boolean _showDeprecation;

    private boolean _lintDeprecation, _lintUnchecked;

    /**/
    private boolean _showWarnings = true;

    private boolean _multiApplication;

    private boolean _flushAfterEachInsert = true;

    private boolean _flushAfterEachUpdate = true;

    private boolean _flushAfterEachDelete = true;

    private boolean _anomalousAccessMonitoringEnabled = true;

    private boolean _internetAccessAllowed;

    private boolean _roleWebAppDissociationAllowed;

    private boolean _twoFactorAuthenticationEnabled;

    private boolean _googleAuthenticatorEnabled;

    private boolean _googleAuthenticatorRestfulEnabled;

    private boolean _googleFirebaseEnabled;

    private boolean _googleSignInEnabled;

    private boolean _googleCloudStorageEnabled;

    private boolean _webServicesEnabled;

    private boolean _plantUMLEnabled = true;

    private boolean _projectMailingEnabled;

    private boolean _projectMailDebuggingEnabled;

    private boolean _projectTextingEnabled;

    private boolean _projectTextDebuggingEnabled;

    private boolean _projectRecaptchaEnabled;

    private boolean _projectRecaptchaSiteVerificationEnabled;

    private boolean _projectAssignNewPasswordEnabled = true;

    private boolean _projectChangeOwnPasswordEnabled = true;

    private boolean _projectChangeForgottenPasswordEnabled = true;

    private boolean _projectChangeOwnEmailEnabled = true;

    private boolean _projectChangeOwnPhoneEnabled = true;

    private boolean _projectChangeOwnCalendarEnabled = true;

    private boolean _projectChangeOwn2FAMethodEnabled = true;

    private boolean _projectChangeOwnPasskeyEnabled = true;

    private boolean _projectPasskeyLoginEnabled = true;

    private boolean _exporterShellEnabled;

    private boolean _reporterShellEnabled;

    private boolean _sqlAgentShellEnabled = true;

    private Boolean _operatingSystemShellKeepTempFiles;

    private ShortMessageServiceProvider _defaultSMSProvider = ShortMessageServiceProvider.UNSPECIFIED;

    private ProjectStage _projectStage;

    private boolean _pdfElectronicSignatureEnabled = true;

    private boolean _urlHmacSignatureEnabled = true;

    private boolean _requestClientCertificateEnabled;

    private boolean _requireClientCertificateEnabled;

    private boolean _validClientCertificateSubFor2FAEnabled;

    private boolean _clientCertificateLoggingEnabled;

    private AutoComplete _loginPasswordAutoComplete = AutoComplete.CURRENT_PASSWORD;

    private GoogleSignInAccess _webGoogleSignIn = GoogleSignInAccess.GOOGLE_AND_LOCAL_USERS;

    private GoogleSignInAccess _webApiGoogleSignIn = GoogleSignInAccess.GOOGLE_AND_LOCAL_USERS;

    /* until 06/09/2026
    private WebLoginAuthMethod _webAuthMethod;

    private WebLoginAuthMethod _webApiAuthMethod;

    /**/
    private WebTokenAuthMethod _webTokenAuthMethod;

    private WebTokenAuthMethod _webApiTokenAuthMethod;

    private WebTransportGuarantee _webTransportGuarantee;

    private WebTransportGuarantee _webApiTransportGuarantee;

    private SecurityRealmType _securityRealmType = SecurityRealmType.JDBC;

    private String _securityRealmName;

    private String _roleBasedAccessControllerName;

    private String _webSecurityPrefix;

    private boolean _authenticatedUserAutomaticRegistrationEnabled = true; // enable by default for LDAP

    private boolean _authenticatedUserAutomaticSynchronizationEnabled = true; // enable by default for LDAP

    private boolean analyzePackages() {
        boolean ok = true;
        String alias, dotted;
        String[] words;
        TipoModuloBase tipo;
        Set<String> names, allNames;
        Set<String> aliases = new LinkedHashSet<>();
        Set<String> consultas = new LinkedHashSet<>();
        Set<String> procesos = new LinkedHashSet<>();
        Set<String> registros = new LinkedHashSet<>();
        List<? extends PaqueteBase> packages = getPackages();
        for (PaqueteBase paquete : packages) {
            alias = paquete.getAlias();
            if (StringUtils.isBlank(alias)) {
                logger.error(paquete + " is invalid; its alias is null");
                ok = false;
            } else if (aliases.add(alias)) {
                dotted = StrUtils.getLowerCaseIdentifier(alias, '.');
                words = StringUtils.split(dotted, '.');
                for (String word : words) {
                    for (String keyword : PAKS) {
                        if (keyword.equalsIgnoreCase(word)) {
                            logger.error(paquete + " is invalid; its alias contains keyword \"" + keyword + "\"");
                            ok = false;
                        }
                    }
                }
            } else {
                logger.error(paquete + " is invalid; duplicate alias \"" + alias + "\"");
                ok = false;
            }
            names = paquete.getLocallyDeclaredEntityClassSimpleNames();
            if (names.isEmpty()) {
                logger.error(paquete + " is invalid; it has no entities locally declared");
                ok = false;
            }
            allNames = null;
            tipo = paquete.getTipo();
            if (tipo == null) {
                logger.error(paquete + " is invalid; its type is null");
                ok = false;
            } else {
                switch (tipo) {
                    case CONSULTA ->
                        allNames = consultas;
                    case PROCESAMIENTO ->
                        allNames = procesos;
                    case REGISTRO ->
                        allNames = registros;
                    default -> {
                        logger.error(paquete + " is invalid; its type is " + tipo);
                        ok = false;
                    }
                }
            }
            if (allNames == null || names.isEmpty()) {
            } else {
                for (String name : names) {
                    if (allNames.add(name)) {
                    } else {
                        logger.error(name + " is declared in more than one package of type " + tipo);
                        ok = false;
                    }
                }
            }
        }
        return ok;
    }

    private List<? extends PaqueteBase> getPackages() {
        List<PaqueteBase> packages = new ArrayList<>();
        List<Project> modules = getModulesList();
        for (Project module : modules) {
            if (module instanceof PaqueteBase paquete) {
                packages.add(paquete);
            }
        }
        return packages;
    }

    public void addBeanAttribute(String classSimpleName) {
        addBeanAttribute(classSimpleName, null);
    }

    public void addBeanAttribute(String classSimpleName, String beanName) {
        final String key = "bean.name";
        if (StringUtils.isNotBlank(classSimpleName)) {
            String cn = StringUtils.capitalize(classSimpleName.trim());
            String bn = StringUtils.uncapitalize(StringUtils.defaultIfBlank(StringUtils.trim(beanName), cn));
            addAttribute(cn + "." + key, bn);
        }
    }

    /**
     * @return the add-ons project name
     */
    public String getAddOnsProjectName() {
        return StringUtils.defaultIfBlank(_addOnsProjectName, getDefaultAddOnsProjectName());
    }

    /**
     * @param addOnsProjectName the add-ons project name to set
     */
    public void setAddOnsProjectName(String addOnsProjectName) {
        _addOnsProjectName = StrUtils.getLowerCaseIdentifier(addOnsProjectName, '-');
    }

    /**
     * @return the ear project name
     */
    @Override
    public String getEarProjectName() {
        return StringUtils.defaultIfBlank(_earProjectName, getDefaultEarProjectName());
    }

    /**
     * @param earProjectName the ear project name to set
     */
    public void setEarProjectName(String earProjectName) {
        _earProjectName = StrUtils.getLowerCaseIdentifier(earProjectName, '-');
    }

    /**
     * @return the ejb project name
     */
    @Override
    public String getEjbProjectName() {
        return StringUtils.defaultIfBlank(_ejbProjectName, getDefaultEjbProjectName());
    }

    /**
     * @param ejbProjectName the ejb project name to set
     */
    public void setEjbProjectName(String ejbProjectName) {
        _ejbProjectName = StrUtils.getLowerCaseIdentifier(ejbProjectName, '-');
    }

    /**
     * @return the lib project name
     */
    public String getLibProjectName() {
        return StringUtils.defaultIfBlank(_libProjectName, getDefaultLibProjectName());
    }

    /**
     * @param libProjectName the lib project name to set
     */
    public void setLibProjectName(String libProjectName) {
        _libProjectName = StrUtils.getLowerCaseIdentifier(libProjectName, '-');
    }

    /**
     * @return the lib-dir project name
     */
    public String getLibDirProjectName() {
        return StringUtils.defaultIfBlank(_libDirProjectName, getDefaultLibDirProjectName());
    }

    /**
     * @param libDirProjectName the lib-dir project name to set
     */
    public void setLibDirProjectName(String libDirProjectName) {
        _libDirProjectName = StrUtils.getLowerCaseIdentifier(libDirProjectName, '-');
    }

    /**
     * @return the resources project name
     */
    public String getResourcesProjectName() {
        return StringUtils.defaultIfBlank(_resourcesProjectName, getDefaultResourcesProjectName());
    }

    /**
     * @param resourcesProjectName the resources project name to set
     */
    public void setResourcesProjectName(String resourcesProjectName) {
        _resourcesProjectName = StrUtils.getLowerCaseIdentifier(resourcesProjectName, '-');
    }

    /**
     * @return the web project name
     */
    @Override
    public String getWebProjectName() {
        return StringUtils.defaultIfBlank(_webProjectName, getDefaultWebProjectName());
    }

    /**
     * @param webProjectName the web project name to set
     */
    public void setWebProjectName(String webProjectName) {
        _webProjectName = StrUtils.getLowerCaseIdentifier(webProjectName, '-');
    }

    /**
     * @return the web-api project name
     */
    @Override
    public String getWebApiProjectName() {
        return StringUtils.defaultIfBlank(_webApiProjectName, getDefaultWebApiProjectName());
    }

    /**
     * @param webApiProjectName the web-api project name to set
     */
    public void setWebApiProjectName(String webApiProjectName) {
        _webApiProjectName = StrUtils.getLowerCaseIdentifier(webApiProjectName, '-');
    }

    /**
     * @return the web project pages extension
     */
    @Override
    public String getWebPageFileExtension() {
        return StringUtils.defaultIfBlank(getStringAttribute(ProjectAttributeKeys.WEB_PAGES_FILE_EXTENSION), "xhtml");
    }

    /**
     * @return the root package name
     */
    public String getRootPackageName() {
        return StringUtils.defaultIfBlank(_rootPackageName, getDefaultRootPackageName());
    }

    /**
     * @param packageName the root package name to set
     */
    public void setRootPackageName(String packageName) {
        _rootPackageName = StrUtils.getLowerCaseIdentifier(packageName, '.');
    }

    /**
     * @return the persistence root package name to set
     */
    public String getPersistenceRootPackageName() {
        return StringUtils.defaultIfBlank(_persistenceRootPackageName, getDefaultPersistenceRootPackageName());
    }

    /**
     * @param packageName the persistence root package name to set
     */
    public void setPersistenceRootPackageName(String packageName) {
        _persistenceRootPackageName = StrUtils.getLowerCaseIdentifier(packageName, '.');
    }

    /**
     * @return the Google Cloud Storage bucket name
     */
    public String getGoogleCloudStorageBucket() {
        return StringUtils.defaultIfBlank(_googleCloudStorageBucket, getDefaultGoogleCloudStorageBucket());
    }

    /**
     * El método setGoogleCloudStorageBucket se utiliza para especificar el nombre del bucket de Google Cloud Storage de su proyecto. Si no se
     * especifica, el nombre del bucket será generado, dando formato de UUID al hash MD5 del alias del proyecto. Si no existe el bucket con el nombre
     * especificado o generado, la aplicación lo creará cuando sea necesario. Sin embargo, para mayor control sobre su configuración, se recomienda
     * crear el bucket utilizando la consola de Google Cloud y especificar su nombre para generar la aplicación.
     *
     * @param bucketName nombre del bucket; debe cumplir los requisitos establecidos en la documentación de Google Cloud Storage.
     * @see <a href="https://cloud.google.com/storage/docs/buckets?hl=es-419">Acerca de los buckets de Cloud Storage</a>
     */
    public void setGoogleCloudStorageBucket(String bucketName) {
        _googleCloudStorageBucket = bucketName;
    }

    /**
     * @return the Google reCAPTCHA site key
     */
    public String getGoogleRecaptchaSiteKey() {
        return StringUtils.defaultIfBlank(_googleRecaptchaSiteKey, getDefaultGoogleRecaptchaSiteKey());
    }

    /**
     * @param key the Google reCAPTCHA site key to set
     */
    public void setGoogleRecaptchaSiteKey(String key) {
        _googleRecaptchaSiteKey = key;
    }

    /**
     * @return the Google reCAPTCHA secret key
     */
    public String getGoogleRecaptchaSecretKey() {
        return StringUtils.defaultIfBlank(_googleRecaptchaSecretKey, getDefaultGoogleRecaptchaSecretKey());
    }

    /**
     * @param key the Google reCAPTCHA secret key to set
     */
    public void setGoogleRecaptchaSecretKey(String key) {
        _googleRecaptchaSecretKey = key;
    }

    /**
     * @return the project filter snippet path
     */
    @Override
    public String getProjectFilterSnippetPath() {
        return _projectFilterSnippetPath;
    }

    /**
     * @param path the project filter snippet path to set
     */
    public void setProjectFilterSnippetPath(String path) {
        _projectFilterSnippetPath = StringUtils.trimToNull(path);
    }

    public String getE164RegionCode() {
        return _e164RegionCode;
    }

    /**
     * El método setE164RegionCode se utiliza para especificar la región que determina el plan nacional de numeración telefónica (E.164)
     * predeterminado del proyecto. En otras palabras, define la región predeterminada para validar, normalizar y formatear números telefónicos
     * internacionales y locales.
     *
     * @param region código de país de dos letras (ISO 3166-1 alfa-2) que represente una región telefónica válida conforme a la norma E.164.
     */
    public void setE164RegionCode(String region) {
        _e164RegionCode = StringUtils.trimToEmpty(region).toUpperCase(); // using empty to avoid the error at finalizeParsing()
        _e164CountryCallingCode = 0;
        if (_e164RegionCode.isEmpty()) {
            logger.error("setE164RegionCode: the region argument is null or blank");
            increaseErrorCount();
        } else {
            _e164CountryCallingCode = getE164CountryCallingCode(_e164RegionCode);
            if (_e164CountryCallingCode == 0) {
                logger.error("setE164RegionCode: the region argument ({}) is not E.164 compliant", region);
                increaseErrorCount();
            }
        }
    }

    private int getE164CountryCallingCode(String region) {
        return PHONE_UTIL.getSupportedRegions().contains(region) ? PHONE_UTIL.getCountryCodeForRegion(region) : 0;
    }

    public XlintSettings getXlintSettings() {
        return xlintSettings;
    }

    public boolean isShowWarnings() {
        return _showWarnings;
    }

    public void setShowWarnings(boolean show) {
        _showWarnings = show;
    }

    @Deprecated(since = "7.0", forRemoval = true)
    public boolean isShowDeprecation() {
        return xlintSettings.deprecation;
    }

    @Deprecated(since = "7.0", forRemoval = true)
    public void setShowDeprecation(boolean show) {
        xlintSettings.deprecation(show);
    }

    @Deprecated(since = "7.0", forRemoval = true)
    public boolean isLintDeprecation() {
        return xlintSettings.deprecation;
    }

    @Deprecated(since = "7.0", forRemoval = true)
    public void setLintDeprecation(boolean lint) {
        xlintSettings.deprecation(lint);
    }

    @Deprecated(since = "7.0", forRemoval = true)
    public boolean isLintUnchecked() {
        return xlintSettings.unchecked;
    }

    @Deprecated(since = "7.0", forRemoval = true)
    public void setLintUnchecked(boolean lint) {
        xlintSettings.unchecked(lint);
    }

    /**
     * @return the single-application project indicator
     */
//  @Override
    public boolean isSingleApplication() {
        return !isMultiApplication();
    }

    /**
     * @return the multi-application project indicator
     */
    @Override
    public boolean isMultiApplication() {
        return _multiApplication;
    }

    /**
     * El método setMultiApplication se utiliza para especificar si el proyecto generado puede utilizar, o no, vistas (páginas) de aplicaciones
     * empresariales de otros proyectos. Por lo general, el módulo Web de un proyecto contiene todas las vistas correspondientes a las entidades
     * referenciadas en el proyecto; pero también podría utilizar vistas que se encuentren en el módulo Web de la aplicación empresarial de otro
     * proyecto.
     *
     * @param multiple true para permitir el uso de vistas (páginas) de aplicaciones empresariales de otros proyectos
     */
    protected void setMultiApplication(boolean multiple) {
        _multiApplication = multiple;
    }

    /**
     * @return true if flush must be executed after each insert; false otherwise
     */
    public boolean isFlushAfterEachInsert() {
        return _flushAfterEachInsert;
    }

    /**
     * El método setFlushAfterEachInsert se utiliza para especificar si el proyecto generado debe sincronizar, o no, el contexto de persistencia
     * después de cada persist correspondiente al insert de una fila en una página de CRUD. El valor predeterminado de esta propiedad es true (se
     * sincroniza después de cada persist).
     *
     * @param enabled true, si el proyecto generado debe sincronizar el contexto de persistencia después de cada persist; de lo contrario false.
     */
    public void setFlushAfterEachInsert(boolean enabled) {
        _flushAfterEachInsert = enabled;
    }

    /**
     * @return true if flush must be executed after each update; false otherwise
     */
    public boolean isFlushAfterEachUpdate() {
        return _flushAfterEachUpdate;
    }

    /**
     * El método setFlushAfterEachUpdate se utiliza para especificar si el proyecto generado debe sincronizar, o no, el contexto de persistencia
     * después de cada merge correspondiente al update en una fila en una página de CRUD. El valor predeterminado de esta propiedad es true (se
     * sincroniza después de cada merge).
     *
     * @param enabled true, si el proyecto generado debe sincronizar el contexto de persistencia después de cada merge; de lo contrario false.
     */
    public void setFlushAfterEachUpdate(boolean enabled) {
        _flushAfterEachUpdate = enabled;
    }

    /**
     * @return true if flush must be executed after each delete; false otherwise
     */
    public boolean isFlushAfterEachDelete() {
        return _flushAfterEachDelete;
    }

    /**
     * El método setFlushAfterEachDelete se utiliza para especificar si el proyecto generado debe sincronizar, o no, el contexto de persistencia
     * después de cada remove correspondiente al delete de una fila en una página de CRUD. El valor predeterminado de esta propiedad es true (se
     * sincroniza después de cada remove).
     *
     * @param enabled true, si el proyecto generado debe sincronizar el contexto de persistencia después de cada remove; de lo contrario false.
     */
    public void setFlushAfterEachDelete(boolean enabled) {
        _flushAfterEachDelete = enabled;
    }

    /**
     * @return true if anomalous access monitoring should be enabled; false otherwise
     */
    public boolean isAnomalousAccessMonitoringEnabled() {
        return _anomalousAccessMonitoringEnabled;
    }

    /**
     * El método setAnomalousAccessMonitoringEnabled se utiliza para especificar si el proyecto generado tiene habilitado, o no, el monitoreo de
     * accesos anómalos. El valor predeterminado de esta propiedad es true (monitoreo habilitado).
     *
     * @param enabled true, si el proyecto generado debe tener habilitado el monitoreo de accesos anómalos ; de lo contrario false.
     */
    public void setAnomalousAccessMonitoringEnabled(boolean enabled) {
        _anomalousAccessMonitoringEnabled = enabled;
    }

    /**
     * @return true if internet access should be allowed; false otherwise
     */
    public boolean isInternetAccessAllowed() {
        return _internetAccessAllowed;
    }

    /**
     * El método setInternetAccessAllowed se utiliza para especificar si el proyecto generado incluye, o no, características que requieren acceso a
     * internet para su funcionamiento (por ejemplo, si la página Inicio de Sesión incluye, o no, un elemento Google reCAPTCHA). El valor
     * predeterminado de esta propiedad es false (no se incluyen características que requieren acceso a internet).
     *
     * @param allowed true, si el proyecto generado incluye características que requieren acceso a internet; de lo contrario false.
     */
    public void setInternetAccessAllowed(boolean allowed) {
        _internetAccessAllowed = allowed;
    }

    /**
     * @return true if role/web-application dissociations should be allowed; false otherwise
     */
    @Override
    public boolean isRoleWebAppDissociationAllowed() {
        return _roleWebAppDissociationAllowed;
    }

    /**
     * El método setRoleWebAppDissociationAllowed se utiliza para especificar si se deben incluir componentes que permitan disociar roles y
     * aplicaciones Web en el módulo de Control de Acceso del proyecto generado. De manera predeterminada, todos los roles están asociados con todas
     * las aplicaciones. Si hubiese roles que no deban ser utilizados por algunas aplicaciones, sería necesario disociar esos roles de esas
     * aplicaciones. Por lo general, este método se utiliza solamente en proyectos maestros que generan un módulo de Control de Acceso compartido por
     * múltiples aplicaciones.
     *
     * @param allowed true incluir componentes para disociar roles y aplicaciones Web; de lo contrario, false
     */
    public void setRoleWebAppDissociationAllowed(boolean allowed) {
        _roleWebAppDissociationAllowed = allowed;
    }

    /**
     * @return true if 2-Factor Authentication should be enabled; false otherwise
     */
    public boolean isTwoFactorAuthenticationEnabled() {
        return isRandomAuthenticatorEnabled() || isGoogleAuthenticatorEnabled();
    }

    /**
     * @return true if 2-Factor Authenticator should be disabled; false otherwise
     */
    public boolean isTwoFactorAuthenticationDisabled() {
        return !isTwoFactorAuthenticationEnabled();
    }

    /**
     * El método setTwoFactorAuthenticationEnabled se utiliza para especificar si el proyecto generado utiliza, o no, Autenticación de 2 Fases(2FA).
     * El valor predeterminado de esta propiedad es false (no utiliza Autenticación de 2 Fases).
     *
     * @param enabled true, si el proyecto generado utiliza Google Authenticator; de lo contrario false.
     */
    public void setTwoFactorAuthenticationEnabled(boolean enabled) {
        _twoFactorAuthenticationEnabled = enabled;
    }

    /**
     * @return true if Random Authenticator should be enabled; false otherwise
     */
    public boolean isRandomAuthenticatorEnabled() {
        return _twoFactorAuthenticationEnabled && (isProjectMailingEnabled() || isProjectTextingEnabled());
    }

    /**
     * @return true if Random Authenticator should be disabled; false otherwise
     */
    public boolean isRandomAuthenticatorDisabled() {
        return !isRandomAuthenticatorEnabled();
    }

    /**
     * @return true if Google Authenticator should be enabled; false otherwise
     */
    public boolean isGoogleAuthenticatorEnabled() {
        return _twoFactorAuthenticationEnabled && _googleAuthenticatorEnabled;
    }

    /**
     * @return true if Google Authenticator should be disabled; false otherwise
     */
    public boolean isGoogleAuthenticatorDisabled() {
        return !isGoogleAuthenticatorEnabled();
    }

    /**
     * El método setGoogleAuthenticatorEnabled se utiliza para especificar si el proyecto generado utiliza, o no, Google Authenticator. El valor
     * predeterminado de esta propiedad es false (no utiliza Google Authenticator).
     *
     * @param enabled true, si el proyecto generado utiliza Google Authenticator; de lo contrario false.
     */
    public void setGoogleAuthenticatorEnabled(boolean enabled) {
        _googleAuthenticatorEnabled = enabled;
        if (enabled) {
            _twoFactorAuthenticationEnabled = true;
        }
    }

    /**
     * @return true if Google Authenticator should be enabled for RESTful web services; false otherwise
     */
    public boolean isGoogleAuthenticatorRestfulEnabled() {
        return _webServicesEnabled && _twoFactorAuthenticationEnabled && _googleAuthenticatorRestfulEnabled;
    }

    /**
     * @return true if Google AuthenticatorRestful should be disabled for RESTful web services; false otherwise
     */
    public boolean isGoogleAuthenticatorRestfulDisabled() {
        return !isGoogleAuthenticatorRestfulEnabled();
    }

    /**
     * El método setGoogleAuthenticatorRestfulEnabled se utiliza para especificar si el proyecto generado utiliza, o no, Google Authenticator en los
     * servicios web RESTful. El valor predeterminado de esta propiedad es false (no utiliza Google Authenticator).
     *
     * @param enabled true, si el proyecto generado utiliza Google Authenticator en servicios web RESTful; de lo contrario false.
     */
    public void setGoogleAuthenticatorRestfulEnabled(boolean enabled) {
        _googleAuthenticatorRestfulEnabled = enabled;
        if (enabled) {
            _twoFactorAuthenticationEnabled = true;
        }
    }

    /**
     * @return true if Google Firebase should be enabled; false otherwise
     */
    public boolean isGoogleFirebaseEnabled() {
        return _internetAccessAllowed && _googleFirebaseEnabled;
    }

    /**
     * @return true if Google Firebase should be disabled; false otherwise
     */
    public boolean isGoogleFirebaseDisabled() {
        return !isGoogleFirebaseEnabled();
    }

    /**
     * El método setGoogleFirebaseEnabled se utiliza para especificar si el proyecto generado utiliza, o no, Google Firebase. El valor predeterminado
     * de esta propiedad es false (no se utiliza Google Firebase).
     *
     * @param enabled true, si el proyecto generado utiliza Google Firebase; de lo contrario false.
     */
    public void setGoogleFirebaseEnabled(boolean enabled) {
        _googleFirebaseEnabled = enabled;
    }

    /**
     * @return true if Google Sign-In should be enabled; false otherwise
     */
    public boolean isGoogleSignInEnabled() {
        return _internetAccessAllowed && _googleSignInEnabled; // until 03/09/2026: && SecurityRealmType.JDBC.equals(getSecurityRealmType());
    }

    /**
     * @return true if Google Sign-In should be disabled; false otherwise
     */
    public boolean isGoogleSignInDisabled() {
        return !isGoogleSignInEnabled();
    }

    /**
     * El método setGoogleSignInEnabled se utiliza para especificar si el proyecto generado permite, o no, el acceso con Google. El valor
     * predeterminado de esta propiedad es false (no se permite el acceso con Google). Este atributo es utilizado solo si el tipo de dominio de
     * seguridad del proyecto es JDBC.
     *
     * @param enabled true, si el proyecto generado permite el acceso con Google; de lo contrario false.
     */
    public void setGoogleSignInEnabled(boolean enabled) {
        _googleSignInEnabled = enabled;
    }

    /**
     * @return true if Google Sign-In should be enabled for the web module; false otherwise
     */
    public boolean isWebGoogleSignInEnabled() {
        GoogleSignInAccess policy = getWebGoogleSignIn();
        return policy != null && policy != GoogleSignInAccess.NOBODY;
    }

    /**
     * @return true if Google Sign-In should be disabled for the web module; false otherwise
     */
    public boolean isWebGoogleSignInDisabled() {
        return !isWebGoogleSignInEnabled();
    }

    /**
     * @return true if Google Sign-In should be enabled for the web api module; false otherwise
     */
    public boolean isWebApiGoogleSignInEnabled() {
        GoogleSignInAccess policy = getWebApiGoogleSignIn();
        return policy != null && policy != GoogleSignInAccess.NOBODY;
    }

    /**
     * @return true if Google Sign-In should be disabled for the web api module; false otherwise
     */
    public boolean isWebApiGoogleSignInDisabled() {
        return !isWebApiGoogleSignInEnabled();
    }

    /**
     * @return true if Google Cloud Storage should be enabled; false otherwise
     */
    public boolean isGoogleCloudStorageEnabled() {
        return _internetAccessAllowed && _googleCloudStorageEnabled;
    }

    /**
     * @return true if Google Cloud Storage should be disabled; false otherwise
     */
    public boolean isGoogleCloudStorageDisabled() {
        return !isGoogleCloudStorageEnabled();
    }

    /**
     * El método setGoogleCloudStorageEnabled se utiliza para especificar si el proyecto generado permite, o no, almacenar archivos en Google Cloud
     * Storage. El valor predeterminado de esta propiedad es false (no se permite almacenar archivos en Google Cloud Storage). Para utilizar Google
     * Cloud Storage en una aplicación generada con la plataforma jee2 de Adalid, es necesario obtener el archivo JSON de la clave de cuenta de
     * servicio para su proyecto y configurar el servidor de aplicaciones en el que se ejecuta la aplicación, como se explica en el capítulo <b>Uso de
     * Google Cloud Storage</b> del documento <b>Uso de Servicios en la Nube</b>.
     *
     * @param enabled true, si el proyecto generado permite almacenar archivos en Google Cloud Storage; de lo contrario false.
     */
    public void setGoogleCloudStorageEnabled(boolean enabled) {
        _googleCloudStorageEnabled = enabled;
    }

    /**
     * @return true if web services should be disabled; false otherwise
     */
    public boolean isWebServicesDisabled() {
        return !isWebServicesEnabled();
    }

    /**
     * @return true if web services should be enabled; false otherwise
     */
    public boolean isWebServicesEnabled() {
        return _internetAccessAllowed && _webServicesEnabled;
    }

    /**
     * El método setWebServicesEnabled se utiliza para especificar si el proyecto generado incluye, o no, servicios web. El valor predeterminado de
     * esta propiedad es false (no se incluyen servicios web). La generación de los servicios para ejecutar operaciones de negocio también depende del
     * elemento <b>bws</b> de la anotación <b>EntityCodeGen</b> de cada entidad, y del elemento <b>serviceable</b> de la anotación
     * <b>ProcessOperationClass</b> de cada operación. La generación de los servicios para ejecutar operaciones de consulta y registro (CRUD) también
     * depende del elemento <b>fws</b> de la anotación <b>EntityCodeGen</b> de cada entidad.
     *
     * @param enabled true, si el proyecto generado incluye servicios web; de lo contrario false.
     */
    public void setWebServicesEnabled(boolean enabled) {
        _webServicesEnabled = enabled;
    }

    /**
     * @return true if UML diagram generation should be disabled; false otherwise
     */
    public boolean isPlantUMLDisabled() {
        return !isPlantUMLEnabled();
    }

    /**
     * @return true if UML diagram generation should be enabled; false otherwise
     */
    public boolean isPlantUMLEnabled() {
        return _plantUMLEnabled;
    }

    /**
     * El método setPlantUMLEnabled se utiliza para especificar si el proyecto generado incluye, o no, componentes para generar diagramas UML. El
     * valor predeterminado de esta propiedad es true (si se incluyen componentes para generar diagramas UML).
     *
     * @param enabled true, si el proyecto generado incluye componentes para generar diagramas UML; de lo contrario false.
     */
    public void setPlantUMLEnabled(boolean enabled) {
        _plantUMLEnabled = enabled;
    }

    /**
     * @return true if project mailing should be enabled; false otherwise
     */
    public boolean isProjectMailingEnabled() {
        return _projectMailingEnabled;
    }

    /**
     * El método setProjectMailingEnabled se utiliza para especificar si el proyecto generado incluye, o no, características que requieren acceso a un
     * servidor de correo electrónico (e-mail) para su funcionamiento (por ejemplo, si las notificaciones de tareas se envían, o no, por e-mail). El
     * valor predeterminado de esta propiedad es false (no se incluyen características que requieren acceso a un servidor de e-mail).
     *
     * @param enabled true, si el proyecto generado incluye características que requieren acceso a un servidor de e-mail; de lo contrario false.
     */
    public void setProjectMailingEnabled(boolean enabled) {
        _projectMailingEnabled = enabled;
    }

    /**
     * @return true if project mail debugging should be enabled; false otherwise
     */
    public boolean isProjectMailDebuggingEnabled() {
        return _projectMailDebuggingEnabled;
    }

    /**
     * El método setProjectMailDebuggingEnabled se utiliza para especificar si el proyecto generado incluye, o no, los métodos de depuración de
     * características que requieren acceso a un servidor de correo electrónico (e-mail) para su funcionamiento (por ejemplo, si las notificaciones de
     * tareas se envían, o no, por e-mail). El valor predeterminado de esta propiedad es false (no se incluyen opciones de depuración).
     *
     * @param enabled true, si el proyecto generado incluye características que requieren acceso a un servidor de e-mail; de lo contrario false.
     */
    public void setProjectMailDebuggingEnabled(boolean enabled) {
        _projectMailDebuggingEnabled = enabled;
    }

    /**
     * @return true if project texting should be enabled; false otherwise
     */
    public boolean isProjectTextingEnabled() {
        return _projectTextingEnabled;
    }

    /**
     * El método setProjectTextingEnabled se utiliza para especificar si el proyecto generado incluye, o no, características que requieren acceso a un
     * servidor de mensajería de texto (SMS) para su funcionamiento (por ejemplo, si las notificaciones de tareas se envían, o no, por SMS). El valor
     * predeterminado de esta propiedad es false (no se incluyen características que requieren acceso a un servidor de SMS).
     *
     * @param enabled true, si el proyecto generado incluye características que requieren acceso a un servidor de SMS; de lo contrario false.
     */
    public void setProjectTextingEnabled(boolean enabled) {
        _projectTextingEnabled = enabled;
    }

    /**
     * @return true if project text debugging should be enabled; false otherwise
     */
    public boolean isProjectTextDebuggingEnabled() {
        return _projectTextDebuggingEnabled;
    }

    /**
     * El método setProjectTextDebuggingEnabled se utiliza para especificar si el proyecto generado incluye, o no, los métodos de depuración de
     * características que requieren acceso a un servidor de mensajería de texto (SMS) para su funcionamiento (por ejemplo, si las notificaciones de
     * tareas se envían, o no, por SMS). El valor predeterminado de esta propiedad es false (no se incluyen opciones de depuración).
     *
     * @param enabled true, si el proyecto generado incluye características que requieren acceso a un servidor de SMS; de lo contrario false.
     */
    public void setProjectTextDebuggingEnabled(boolean enabled) {
        _projectTextDebuggingEnabled = enabled;
    }

    /**
     * @return true if project recaptcha should be enabled; false otherwise
     */
    public boolean isProjectRecaptchaEnabled() {
        return _internetAccessAllowed && _projectRecaptchaEnabled;
    }

    /**
     * @return true if project recaptcha should be disabled; false otherwise
     */
    public boolean isProjectRecaptchaDisabled() {
        return !isProjectRecaptchaEnabled();
    }

    /**
     * El método setProjectRecaptchaEnabled se utiliza para especificar si el proyecto generado utiliza, o no, Google reCAPTCHA. El valor
     * predeterminado de esta propiedad es false (no se utiliza Google reCAPTCHA).
     *
     * @param enabled true, si el proyecto generado utiliza Google reCAPTCHA; de lo contrario false.
     */
    public void setProjectRecaptchaEnabled(boolean enabled) {
        _projectRecaptchaEnabled = enabled;
    }

    /**
     * @return true if project recaptcha site verification should be enabled; false otherwise
     */
    public boolean isProjectRecaptchaSiteVerificationEnabled() {
        return _internetAccessAllowed && _projectRecaptchaEnabled && _projectRecaptchaSiteVerificationEnabled;
    }

    /**
     * @return true if project recaptcha site verification should be disabled; false otherwise
     */
    public boolean isProjectRecaptchaSiteVerificationDisabled() {
        return !isProjectRecaptchaSiteVerificationEnabled();
    }

    /**
     * El método setProjectRecaptchaSiteVerificationEnabled se utiliza para especificar si el proyecto generado debe o no hacer la verificación del
     * servidor cuando utiliza Google reCAPTCHA. El valor predeterminado de esta propiedad es false (no se debe hacer la verificación del servidor).
     *
     * @param enabled true, si el proyecto generado debe hacer la verificación del servidor cuando utiliza Google reCAPTCHA; de lo contrario false.
     */
    public void setProjectRecaptchaSiteVerificationEnabled(boolean enabled) {
        _projectRecaptchaSiteVerificationEnabled = enabled;
    }

    /**
     * @return true if project assign new password feature should be enabled; false otherwise
     */
    public boolean isProjectAssignNewPasswordEnabled() {
        return _projectAssignNewPasswordEnabled && SecurityRealmType.JDBC.equals(getSecurityRealmType());
    }

    /**
     * El método setProjectAssignNewPasswordEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de
     * asignación de contraseñas de usuario. Esa función permite, a los usuarios debidamente autorizados, asignar una nueva contraseña a otro usuario,
     * sin tener que conocer la contraseña actual. Este atributo es utilizado solo si el tipo de dominio de seguridad del proyecto es JDBC, en cuyo
     * caso su valor predeterminado es true (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de asignación de contraseñas de usuario; de lo contrario false.
     */
    public void setProjectAssignNewPasswordEnabled(boolean enabled) {
        _projectAssignNewPasswordEnabled = enabled;
    }

    /**
     * @return true if project change own password feature should be enabled; false otherwise
     */
    public boolean isProjectChangeOwnPasswordEnabled() {
        return _projectChangeOwnPasswordEnabled && SecurityRealmType.JDBC.equals(getSecurityRealmType());
    }

    /**
     * El método setProjectChangeOwnPasswordEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de
     * cambio de contraseña del propio usuario. Esa función permite a cada usuario cambiar su propia contraseña, pero solo si recuerda su contraseña
     * actual. Este atributo es utilizado solo si el tipo de dominio de seguridad del proyecto es JDBC, en cuyo caso su valor predeterminado es true
     * (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de cambio de las propias contraseñas de usuario; de lo contrario
     * false.
     */
    public void setProjectChangeOwnPasswordEnabled(boolean enabled) {
        _projectChangeOwnPasswordEnabled = enabled;
    }

    /**
     * @return true if project change forgotten password feature should be enabled; false otherwise
     */
    public boolean isProjectChangeForgottenPasswordEnabled() {
        return _projectChangeForgottenPasswordEnabled && _internetAccessAllowed && _projectMailingEnabled && SecurityRealmType.JDBC.equals(getSecurityRealmType());
    }

    /**
     * El método setProjectChangeForgottenPasswordEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función
     * de cambio de contraseñas olvidadas. Esa función permite, a cada usuario que tenga registrada una cuenta de correo electrónico, cambiar su
     * propia contraseña, sin tener que recordar su contraseña actual; para ello requiere acceso a algún servidor de correo electrónico a través de
     * Internet. Este atributo es utilizado solo si el tipo de dominio de seguridad del proyecto es JDBC, en cuyo caso su valor predeterminado es true
     * (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de cambio de contraseñas olvidadas; de lo contrario false.
     */
    public void setProjectChangeForgottenPasswordEnabled(boolean enabled) {
        _projectChangeForgottenPasswordEnabled = enabled;
    }

    /**
     * @return change forgotten password timeout
     */
    public int getProjectChangeForgottenPasswordTimeout() {
        return _projectChangeForgottenPasswordTimeout;
    }

    /**
     * El método setProjectChangeForgottenPasswordTimeout se utiliza para especificar el tiempo de espera, expresado en minutos, de la función de
     * cambio de contraseñas olvidadas. El tiempo de espera predeterminado es de 2 minutos.
     *
     * @param timeout tiempo de espera, expresado en minutos. Debe ser un número entre 1 y 10. Si es menor que 1 se utiliza 1; si es mayor que 10 se
     * utiliza 10.
     */
    public void setProjectChangeForgottenPasswordTimeout(int timeout) {
        _projectChangeForgottenPasswordTimeout = timeout < 1 ? 1 : timeout > 10 ? 10 : timeout;
    }

    /**
     * @return the two-factor OTP verification timeout
     */
    public int getTwoFactorVerificationTimeout() {
        return _twoFactorVerificationTimeout;
    }

    /**
     * El método setTwoFactorVerificationTimeout se utiliza para especificar el tiempo de espera, expresado en minutos, de la función de verificación
     * del código enviado por correo o SMS. El tiempo de espera predeterminado es de 2 minutos.
     *
     * @param timeout tiempo de espera, expresado en minutos. Debe ser un número entre 1 y 10. Si es menor que 1 se utiliza 1; si es mayor que 10 se
     * utiliza 10.
     */
    public void setTwoFactorVerificationTimeout(int timeout) {
        _twoFactorVerificationTimeout = timeout < 1 ? 1 : timeout > 10 ? 10 : timeout;
    }

    /**
     * @return true if project change own email feature should be enabled; false otherwise
     */
    public boolean isProjectChangeOwnEmailEnabled() {
        return _projectChangeOwnEmailEnabled;
    }

    /**
     * El método setProjectChangeOwnEmailEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de cambio
     * de correos electrónicos del propio usuario. Esa función permite a cada usuario cambiar su propio correo electrónico. Su valor predeterminado es
     * true (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de cambio de correos electrónicos del propio usuario; de lo
     * contrario false.
     */
    public void setProjectChangeOwnEmailEnabled(boolean enabled) {
        _projectChangeOwnEmailEnabled = enabled;
    }

    /**
     * @return true if project change own phone feature should be enabled; false otherwise
     */
    public boolean isProjectChangeOwnPhoneEnabled() {
        return _projectChangeOwnPhoneEnabled;
    }

    /**
     * El método setProjectChangeOwnPhoneEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de cambio
     * de números telefónicos del propio usuario. Esa función permite a cada usuario cambiar sus propios números telefónicos. Su valor predeterminado
     * es true (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de cambio de números telefónicos del propio usuario; de lo
     * contrario false.
     */
    public void setProjectChangeOwnPhoneEnabled(boolean enabled) {
        _projectChangeOwnPhoneEnabled = enabled;
    }

    /**
     * @return true if project change own calendar feature should be enabled; false otherwise
     */
    public boolean isProjectChangeOwnCalendarEnabled() {
        return _projectChangeOwnCalendarEnabled;
    }

    /**
     * El método setProjectChangeOwnCalendarEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de
     * cambio de calendario del propio usuario. Esa función permite a cada usuario cambiar su calendario. Su valor predeterminado es true (función
     * habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de cambio de calendario del propio usuario; de lo contrario
     * false.
     */
    public void setProjectChangeOwnCalendarEnabled(boolean enabled) {
        _projectChangeOwnCalendarEnabled = enabled;
    }

    /**
     * @return true if project change own 2FA Method feature should be enabled; false otherwise
     */
    public boolean isProjectChangeOwn2FAMethodEnabled() {
        return _projectChangeOwn2FAMethodEnabled;
    }

    /**
     * El método setProjectChangeOwn2FAMethodEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de
     * registro del método de autenticación de dos factores (2FA) del propio usuario. Esa función permite a cada usuario cambiar su método 2FA. Su
     * valor predeterminado es true (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de registro del método 2FA del propio usuario; de lo contrario
     * false.
     */
    public void setProjectChangeOwn2FAMethodEnabled(boolean enabled) {
        _projectChangeOwn2FAMethodEnabled = enabled;
    }

    /**
     * @return true if project change own passkey feature should be enabled; false otherwise
     */
    public boolean isProjectChangeOwnPasskeyEnabled() {
        return _projectChangeOwnPasskeyEnabled && isProjectPasskeyLoginEnabled();
    }

    /**
     * El método setProjectChangeOwnPasskeyEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de
     * registro de passkeys del propio usuario. Esa función permite a cada usuario crear una passkey que le permita autenticación sin contraseña. Su
     * valor predeterminado es true (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de registro de passkeys del propio usuario; de lo contrario
     * false.
     */
    public void setProjectChangeOwnPasskeyEnabled(boolean enabled) {
        _projectChangeOwnPasskeyEnabled = enabled;
    }

    /**
     * @return true if project login with passkey feature should be enabled; false otherwise
     */
    public boolean isProjectPasskeyLoginEnabled() {
        return _projectPasskeyLoginEnabled; // until 03/09/2026: && SecurityRealmType.JDBC.equals(getSecurityRealmType());
    }

    /**
     * El método setProjectPasskeyLoginEnabled se utiliza para especificar si el proyecto generado debe tener habilitada, o no, la función de
     * autenticación con passkeys. Esa función permite a cada usuario utilizar una passkey para autenticación sin contraseña. Su valor predeterminado
     * es true (función habilitada).
     *
     * @param enabled true, si el proyecto generado debe tener habilitada la función de autenticación con passkeys; de lo contrario false.
     */
    public void setProjectPasskeyLoginEnabled(boolean enabled) {
        _projectPasskeyLoginEnabled = enabled;
    }

    /**
     * @return true if exporter shell should be enabled; false otherwise
     */
    public boolean isExporterShellEnabled() {
        return _exporterShellEnabled;
    }

    /**
     * El método setExporterShellEnabled se utiliza para especificar si el proyecto generado puede utilizar, o no, procesos nativos del sistema
     * operativo para exportar archivos. El valor predeterminado de esta propiedad es false (no se pueden utilizar procesos nativos).
     *
     * @param enabled true, si el proyecto generado utiliza procesos nativos del sistema operativo para exportar archivos; de lo contrario false.
     */
    public void setExporterShellEnabled(boolean enabled) {
        _exporterShellEnabled = enabled;
    }

    /**
     * @return true if reporter shell should be enabled; false otherwise
     */
    public boolean isReporterShellEnabled() {
        return _reporterShellEnabled;
    }

    /**
     * El método setReporterShellEnabled se utiliza para especificar si el proyecto generado puede utilizar, o no, procesos nativos del sistema
     * operativo para producir informes. El valor predeterminado de esta propiedad es false (no se pueden utilizar procesos nativos).
     *
     * @param enabled true, si el proyecto generado utiliza procesos nativos del sistema operativo para producir informes; de lo contrario false.
     */
    public void setReporterShellEnabled(boolean enabled) {
        _reporterShellEnabled = enabled;
    }

    /**
     * @return true if sql agent shell should be enabled; false otherwise
     */
    public boolean isSqlAgentShellEnabled() {
        return _sqlAgentShellEnabled;
    }

    /**
     * El método setSqlAgentShellEnabled se utiliza para especificar si el proyecto generado puede utilizar, o no, procesos nativos del sistema
     * operativo para ejecutar procedimientos almacenados en la base de datos. El valor predeterminado de esta propiedad es true (se pueden utilizar
     * procesos nativos).
     *
     * @param enabled true, si el proyecto generado utiliza procesos nativos del sistema operativo para ejecutar procedimientos almacenados en la base
     * de datos; de lo contrario false.
     */
    public void setSqlAgentShellEnabled(boolean enabled) {
        _sqlAgentShellEnabled = enabled;
    }

    /**
     * @return true if temporary files should be kept
     */
    public boolean getOperatingSystemShellKeepTempFiles() {
        return BitUtils.valueOf(_operatingSystemShellKeepTempFiles, getDefaultOperatingSystemShellKeepTempFiles());
    }

    /**
     * El método setOperatingSystemShellKeepTempFiles se utiliza para especificar si los procesos nativos del sistema operativo conservan o eliminan
     * sus archivos temporales al finalizar. El valor predeterminado de esta propiedad es true en ambientes de desarrollo y pruebas, y false en los
     * demás ambientes.
     *
     * @param keep true, si los procesos nativos del sistema operativo deben conservar sus archivos temporales al finalizar; de lo contrario false.
     */
    public void setOperatingSystemShellKeepTempFiles(Boolean keep) {
        _operatingSystemShellKeepTempFiles = keep;
    }

    /**
     * @return the default SMS provider
     */
    public ShortMessageServiceProvider getDefaultSMSProvider() {
        return specified(_defaultSMSProvider, getDefaultShortMessageServiceProvider());
    }

    public boolean defaultSMSProviderIs(String name) {
        return getDefaultSMSProvider().name().equals(name);
    }

    public boolean defaultSMSProviderIsNot(String name) {
        return !defaultSMSProviderIs(name);
    }

    public boolean defaultSMSProviderIsIn(String... names) {
        return names != null && ArrayUtils.contains(names, getDefaultSMSProvider().name());
    }

    public boolean defaultSMSProviderIsNotIn(String... names) {
        return !defaultSMSProviderIsIn(names);
    }

    /**
     * El método setDefaultSMSProvider se utiliza para especificar el proveedor de mensajería de texto predeterminado. El valor puede ser cualquiera
     * de los elementos de la enumeración ShortMessageServiceProvider, es decir: UNSPECIFIED, TELEMO_GROUP o TWILIO. El valor predeterminado de esta
     * propiedad es TWILIO.
     *
     * @param provider proveedor de mensajería de texto predeterminado.
     */
    public void setDefaultSMSProvider(ShortMessageServiceProvider provider) {
        _defaultSMSProvider = provider != null ? provider : ShortMessageServiceProvider.UNSPECIFIED;
    }

    /**
     * @return the project stage
     */
    public ProjectStage getProjectStage() {
        return _projectStage == null ? getDefaultProjectStage() : _projectStage;
    }

    /**
     * El método setProjectStage se utiliza para especificar la etapa en la que se encuentra el proyecto generado. El valor puede ser cualquiera de
     * los elementos de la enumeración ProjectStage, es decir: DEVELOPMENT, TESTING, ACCEPTANCE, o PRODUCTION. El valor predeterminado de esta
     * propiedad es DEVELOPMENT.
     *
     * @param stage etapa en la que se encuentra el proyecto generado; especifique DEVELOPMENT, TESTING, ACCEPTANCE, o PRODUCTION si el proyecto está
     * en Desarrollo, Pruebas, Pruebas de Aceptación o Producción, respectivamente.
     */
    public void setProjectStage(ProjectStage stage) {
        _projectStage = stage;
    }

    /**
     * @return true if an electronic signature should be added to PDF files generated by the application; false otherwise
     */
    public boolean isPdfElectronicSignatureEnabled() {
        return _pdfElectronicSignatureEnabled;
    }

    /**
     * El método setPdfElectronicSignatureEnabled se utiliza para especificar si se debe agregar, o no, una firma electrónica a los archivos PDF que
     * producen las operaciones de negocio para generar informes; para que la aplicación generada pueda firmar electrónicamente los archivos PDF que
     * produce es necesario configurar el servidor de aplicaciones en el que se ejecuta.
     *
     * @param enabled true, si se agrega, o no, una firma electrónica a los archivos PDF que producen las operaciones de negocio para generar
     * informes; de lo contrario false
     */
    public void setPdfElectronicSignatureEnabled(boolean enabled) {
        _pdfElectronicSignatureEnabled = enabled;
    }

    /**
     * @return true if an HMAC signature should be added to URL shared by the application; false otherwise
     */
    public boolean isUrlHmacSignatureEnabled() {
        return _urlHmacSignatureEnabled;
    }

    /**
     * El método setUrlHmacSignatureEnabled se utiliza para especificar si se debe agregar, o no, una firma HMAC a las URL para compartir los informes
     * que producen las operaciones de negocio; para que la aplicación generada pueda firmar las URL es necesario configurar el servidor de
     * aplicaciones en el que se ejecuta.
     *
     * @param enabled true, si se agrega, o no, una firma HMAC a las URL para compartir los informes que producen las operaciones de negocio; de lo
     * contrario false
     */
    public void setUrlHmacSignatureEnabled(boolean enabled) {
        _urlHmacSignatureEnabled = enabled;
    }

    /**
     * @return true if the server requests (but does not require) a client certificate in the SSL/TLS protocol; false otherwise
     */
    public boolean isRequestClientCertificateEnabled() {
        return _requestClientCertificateEnabled;
    }

    /**
     * El método setRequestClientCertificateEnabled se utiliza para especificar si el servidor solicita (pero no exige) un certificado de cliente en
     * el protocolo SSL/TLS y, en consecuencia, habilitar el Gestor Contextual de Certificados de Cliente; la respuesta del método debe reflejar la
     * configuración del servidor de aplicaciones, de modo que la aplicación se comporte de manera coherente con la política de autenticación del
     * servidor.
     *
     * @param enabled true, si el servidor solicita (pero no exige) un certificado de cliente en el protocolo SSL/TLS; de lo contrario false
     */
    public void setRequestClientCertificateEnabled(boolean enabled) {
        _requestClientCertificateEnabled = enabled;
    }

    /**
     * @return true if the server requires a client certificate in the SSL/TLS protocol; false otherwise
     */
    public boolean isRequireClientCertificateEnabled() {
        return _requireClientCertificateEnabled;
    }

    /**
     * El método setRequireClientCertificateEnabled se utiliza para especificar si el servidor exige un certificado de cliente en el protocolo SSL/TLS
     * y, en consecuencia, habilitar el Gestor Contextual de Certificados de Cliente; la respuesta del método debe reflejar la configuración del
     * servidor de aplicaciones, de modo que la aplicación se comporte de manera coherente con la política de autenticación del servidor.
     *
     * @param enabled true, si el servidor exige un certificado de cliente en el protocolo SSL/TLS; de lo contrario false
     */
    public void setRequireClientCertificateEnabled(boolean enabled) {
        _requireClientCertificateEnabled = enabled;
    }

    /**
     * @return true if the application can bypass the second phase of authentication (2FA) when a valid client certificate is presented; false
     * otherwise
     */
    public boolean isValidClientCertificateSubFor2FAEnabled() {
        return _validClientCertificateSubFor2FAEnabled;
    }

    /**
     * El método setValidClientCertificateSubFor2FAEnabled se utiliza para especificar si la aplicación puede omitir la segunda fase de autenticación
     * (2FA) cuando se presenta un certificado de cliente válido.
     *
     * @param enabled true, si la aplicación puede omitir la segunda fase de autenticación (2FA) cuando se presenta un certificado de cliente válido;
     * de lo contrario false
     */
    public void setValidClientCertificateSubFor2FAEnabled(boolean enabled) {
        _validClientCertificateSubFor2FAEnabled = enabled;
    }

    /**
     * @return true if the application can write traces of client certificates in the application server log.
     */
    public boolean isClientCertificateLoggingEnabled() {
        return _clientCertificateLoggingEnabled;
    }

    /**
     * El método setClientCertificateLoggingEnabled se utiliza para especificar si la aplicación puede escribir trazas de certificados de cliente en
     * el log del servidor de aplicaciones.
     *
     * @param enabled true, si la aplicación puede escribir trazas de certificados de cliente en el log del servidor de aplicaciones; de lo contrario
     * false
     */
    public void setClientCertificateLoggingEnabled(boolean enabled) {
        _clientCertificateLoggingEnabled = enabled;
    }

    /**
     * @return the login password autocomplete attribute
     */
    public AutoComplete getLoginPasswordAutoComplete() {
        return _loginPasswordAutoComplete;
    }

    /**
     * El método setLoginPasswordAutoComplete se utiliza para especificar el valor del atributo autocomplete del password en la página de login.
     *
     * @param autoComplete elemento de la enumeración AutoComplete. Puede ser: OFF, ON, CURRENT_PASSWORD, NEW_PASSWORD o ONE_TIME_CODE. Su valor
     * predeterminado es CURRENT_PASSWORD.
     */
    public void setLoginPasswordAutoComplete(AutoComplete autoComplete) {
        if (autoComplete != null && autoComplete != AutoComplete.UNSPECIFIED && autoComplete.isForPassword()) {
            _loginPasswordAutoComplete = autoComplete;
        }
    }

    /**
     * @return the Web module Google Sign-In access policy
     */
    public GoogleSignInAccess getWebGoogleSignIn() {
        return isGoogleSignInEnabled() ? _webGoogleSignIn : GoogleSignInAccess.NOBODY;
    }

    /**
     * El método setWebGoogleSignIn se utiliza para especificar la política de acceso con Google del módulo Web del proyecto generado. Esta política
     * define si el acceso está deshabilitado o permitido para usuarios locales y/o de tipo Google. Este atributo solo se utiliza si el proyecto
     * generado permite el acceso con Google.
     *
     * @param policy elemento de la enumeración GoogleSignInAccess. Especifique NOBODY para que el módulo no permita acceso con Google. Especifique
     * GOOGLE_USERS_ONLY para que solo lo permita a usuarios de tipo Google. Especifique LOCAL_USERS_ONLY para que solo lo permita a usuarios locales
     * que tengan una cuenta Google asociada. Especifique GOOGLE_AND_LOCAL_USERS para que lo permita a usuarios de tipo Google y a usuarios locales
     * que tengan una cuenta Google asociada. El valor predeterminado es GOOGLE_AND_LOCAL_USERS.
     */
    public void setWebGoogleSignIn(GoogleSignInAccess policy) {
        _webGoogleSignIn = policy;
    }

    /**
     * @return the Web API module Google Sign-In access policy
     */
    public GoogleSignInAccess getWebApiGoogleSignIn() {
        return isGoogleSignInEnabled() ? _webApiGoogleSignIn : GoogleSignInAccess.NOBODY;
    }

    /**
     * El método setWebApiGoogleSignIn se utiliza para especificar la política de acceso con Google del módulo Web API del proyecto generado. Esta
     * política define si el acceso está deshabilitado o permitido para usuarios locales y/o de tipo Google. Este atributo solo se utiliza si el
     * proyecto generado permite el acceso con Google.
     *
     * @param policy elemento de la enumeración GoogleSignInAccess. Especifique NOBODY para que el módulo no permita acceso con Google. Especifique
     * GOOGLE_USERS_ONLY para que solo lo permita a usuarios de tipo Google. Especifique LOCAL_USERS_ONLY para que solo lo permita a usuarios locales
     * que tengan una cuenta Google asociada. Especifique GOOGLE_AND_LOCAL_USERS para que lo permita a usuarios de tipo Google y a usuarios locales
     * que tengan una cuenta Google asociada. El valor predeterminado es GOOGLE_AND_LOCAL_USERS.
     */
    public void setWebApiGoogleSignIn(GoogleSignInAccess policy) {
        _webApiGoogleSignIn = policy;
    }

    /**
     * @param server application server name (GlassFish, JBoss or WildFly)
     * @return the Web module authentication mechanism
     */
    public String getWebAuthMethod(String server) {
        return getWebAuthMethod().getMethod();
    }

    /**
     * @return the Web module authentication mechanism
     */
    public WebLoginAuthMethod getWebAuthMethod() {
        /* until 06/09/2026
        return _webAuthMethod != null && ArrayUtils.contains(SUPPORTED_WEB_AUTH_METHODS, _webAuthMethod) ? _webAuthMethod
            : getDefaultWebAuthMethod();
        /**/
        return getDefaultWebAuthMethod();
    }

    /**
     * El método setWebAuthMethod se utiliza para establecer el mecanismo de autenticación del módulo Web del proyecto. El valor predeterminado de
     * esta propiedad es FORM.
     *
     * @param method elemento de la enumeración WebAppAuthMethod que corresponde al mecanismo de autenticación del módulo Web del proyecto.
     * @see <a href="https://javaee.github.io/tutorial/security-webtier002.html#specifying-authentication-mechanisms">Authentication Mechanisms</a>
     */
    @Deprecated(since = "7.0", forRemoval = true)
    public void setWebAuthMethod(WebLoginAuthMethod method) {
        /* until 06/09/2026
        _webAuthMethod = method;
        /**/
    }

    /**
     * @param server application server name (GlassFish, JBoss or WildFly)
     * @return the Web module authentication mechanism
     */
    public String getWebApiAuthMethod(String server) {
        return getWebApiAuthMethod().getMethod();
    }

    /**
     * @return the Web API module authentication mechanism
     */
    public WebLoginAuthMethod getWebApiAuthMethod() {
        /* until 06/09/2026
        return _webApiAuthMethod != null && ArrayUtils.contains(SUPPORTED_WEB_API_AUTH_METHODS, _webApiAuthMethod) ? _webApiAuthMethod
            : getDefaultWebApiAuthMethod();
        /**/
        return getDefaultWebApiAuthMethod();
    }

    /**
     * El método setWebApiAuthMethod se utiliza para establecer el mecanismo de autenticación del módulo Web API del proyecto. El valor predeterminado
     * de esta propiedad es NONE.
     *
     * @param method elemento de la enumeración WebAppAuthMethod que corresponde al mecanismo de autenticación del módulo Web API del proyecto.
     * @see <a href="https://javaee.github.io/tutorial/security-webtier002.html#specifying-authentication-mechanisms">Authentication Mechanisms</a>
     */
    @Deprecated(since = "7.0", forRemoval = true)
    public void setWebApiAuthMethod(WebLoginAuthMethod method) {
        /* until 06/09/2026
        _webApiAuthMethod = method;
        /**/
    }

    /**
     * @return the Web module get token authentication mechanism
     */
    public WebTokenAuthMethod getWebTokenAuthMethod() {
        return _webTokenAuthMethod == null ? getDefaultWebTokenAuthMethod()
            : (_webTokenAuthMethod == WebTokenAuthMethod.GOOGLE && isWebGoogleSignInDisabled()) ? WebTokenAuthMethod.BASIC : _webTokenAuthMethod;
    }

    /**
     * El método setWebAuthMethod se utiliza para establecer el mecanismo de autenticación que el módulo Web del proyecto utiliza para generar tokens
     * JWT. El valor predeterminado de esta propiedad es NONE.
     *
     * @param method elemento de la enumeración WebTokenAuthMethod que corresponde al mecanismo de autenticación que el módulo Web del proyecto
     * utiliza para generar tokens JWT.
     */
    public void setWebTokenAuthMethod(WebTokenAuthMethod method) {
        _webTokenAuthMethod = method;
    }

    /**
     * @return the Web API module get token authentication mechanism
     */
    public WebTokenAuthMethod getWebApiTokenAuthMethod() {
        return _webApiTokenAuthMethod == null ? getDefaultWebApiTokenAuthMethod()
            : (_webApiTokenAuthMethod == WebTokenAuthMethod.GOOGLE && isWebApiGoogleSignInDisabled()) ? WebTokenAuthMethod.BASIC : _webApiTokenAuthMethod;
    }

    /**
     * El método setWebApiAuthMethod se utiliza para establecer el mecanismo de autenticación que el módulo Web API del proyecto utiliza para generar
     * tokens JWT. El valor predeterminado de esta propiedad es NONE.
     *
     * @param method elemento de la enumeración WebTokenAuthMethod que corresponde al mecanismo de autenticación que el módulo Web API del proyecto
     * utiliza para generar tokens JWT.
     */
    public void setWebApiTokenAuthMethod(WebTokenAuthMethod method) {
        _webApiTokenAuthMethod = method;
    }

    /**
     * @return the Web module transport guarantee
     */
    public WebTransportGuarantee getWebTransportGuarantee() {
        return _webTransportGuarantee == null ? getDefaultWebTransportGuarantee() : _webTransportGuarantee;
    }

    /**
     * El método setWebTransportGuarantee se utiliza para establecer el nivel de protección requerido para los datos durante la transmisión entre
     * cliente y servidor que debe utilizar el módulo Web del proyecto. El valor predeterminado de esta propiedad es CONFIDENTIAL si el servidor
     * solicita o exige un certificado de cliente en el protocolo SSL/TLS; de lo contrario, NONE.
     *
     * @param guarantee elemento de la enumeración WebAppTransportGuarantee que corresponde al nivel de protección requerido para los datos durante la
     * transmisión entre cliente y servidor.
     */
    public void setWebTransportGuarantee(WebTransportGuarantee guarantee) {
        _webTransportGuarantee = guarantee;
    }

    /**
     * @return the Web API module transport guarantee
     */
    public WebTransportGuarantee getWebApiTransportGuarantee() {
        return _webApiTransportGuarantee == null ? getDefaultWebApiTransportGuarantee() : _webApiTransportGuarantee;
    }

    /**
     * El método setWebApiTransportGuarantee se utiliza para establecer el nivel de protección requerido para los datos durante la transmisión entre
     * cliente y servidor que debe utilizar el módulo Web API del proyecto. El valor predeterminado de esta propiedad es CONFIDENTIAL si si el
     * servidor solicita o exige un certificado de cliente en el protocolo SSL/TLS; de lo contrario, NONE.
     *
     * @param guarantee elemento de la enumeración WebAppTransportGuarantee que corresponde al nivel de protección requerido para los datos durante la
     * transmisión entre cliente y servidor.
     */
    public void setWebApiTransportGuarantee(WebTransportGuarantee guarantee) {
        _webApiTransportGuarantee = guarantee;
    }

    /**
     * @return the security realm type
     */
    public SecurityRealmType getSecurityRealmType() {
        return _securityRealmType == null ? getDefaultSecurityRealmType() : _securityRealmType;
    }

    /**
     * El método setSecurityRealmType se utiliza para establecer el tipo de dominio de seguridad del proyecto. El valor predeterminado de esta
     * propiedad es JDBC.
     *
     * @param securityRealmType elemento de la enumeración SecurityRealmType que corresponde al tipo de dominio de seguridad del proyecto. Especifique
     * JDBC si el controlador de seguridad del proyecto es un controlador de base de datos. Especifique LDAP si el controlador de seguridad del
     * proyecto cumple el protocolo LDAP.
     */
    public void setSecurityRealmType(SecurityRealmType securityRealmType) {
        _securityRealmType = securityRealmType;
        /* no ejecutar setRoleBasedAccessControllerName para que, por default, la aplicación controle la asignación de los roles de los usuarios
        if (StringUtils.isBlank(_roleBasedAccessControllerName)) {
            setRoleBasedAccessControllerName(securityRealmType);
        }
        /**/
    }

    /**
     * @return the security realm name
     */
    public String getSecurityRealmName() {
        return StringUtils.defaultIfBlank(_securityRealmName, getDefaultSecurityRealmName());
    }

    /**
     * @param securityRealmName the security realm name to set
     */
    public void setSecurityRealmName(String securityRealmName) {
        _securityRealmName = StrUtils.getLowerCaseIdentifier(securityRealmName, '-');
    }

    /**
     * @return the role-based-access-controller (RBAC) name
     */
    public String getRoleBasedAccessControllerName() {
        return StringUtils.defaultIfBlank(_roleBasedAccessControllerName, getDefaultRoleBasedAccessControllerName());
    }

    /**
     * El método setRoleBasedAccessControllerName se utiliza para establecer el nombre del controlador de seguridad del proyecto. El valor
     * predeterminado de esta propiedad es el alias del proyecto.
     *
     * @param roleBasedAccessControllerName nombre del controlador de seguridad del proyecto. Especifique LDAP si el controlador de seguridad del
     * proyecto es LDAP y desea que el controlador, además de la autenticación, también controle la asignación de los roles de los usuarios; si desea
     * que el controlador solo controle la autenticación y la aplicación controle la asignación de los roles de los usuarios, entonces especifique el
     * alias del proyecto.
     */
    public void setRoleBasedAccessControllerName(String roleBasedAccessControllerName) {
        _roleBasedAccessControllerName = StrUtils.getIdentifier(roleBasedAccessControllerName);
    }

    /**
     * El método setRoleBasedAccessControllerName se utiliza para establecer el nombre del controlador de seguridad del proyecto. El valor
     * predeterminado de esta propiedad es el alias del proyecto.
     *
     * @param securityRealmType elemento de la enumeración SecurityRealmType que corresponde al tipo de dominio de seguridad del proyecto. Especifique
     * LDAP si el controlador de seguridad del proyecto es LDAP y desea que el controlador, además de la autenticación, también controle la asignación
     * de los roles de los usuarios; si desea que el controlador solo controle la autenticación y la aplicación controle la asignación de los roles de
     * los usuarios, entonces especifique JDBC.
     */
    public void setRoleBasedAccessControllerName(SecurityRealmType securityRealmType) {
        String name = SecurityRealmType.JDBC.equals(securityRealmType) ? getAlias() : securityRealmType.name();
        setRoleBasedAccessControllerName(name);
    }

    /**
     * @return the web project security prefix
     */
    public String getWebSecurityPrefix() {
        return StringUtils.defaultIfBlank(_webSecurityPrefix, getWebProjectName());
    }

    /**
     * @param prefix the web project security prefix to set
     */
    public void setWebSecurityPrefix(String prefix) {
        _webSecurityPrefix = StrUtils.getLowerCaseIdentifier(prefix, '-');
    }

    /**
     * @return true if authenticated users automatic registration should be enabled; false otherwise
     */
    public boolean isAuthenticatedUserAutomaticRegistrationEnabled() {
        return _authenticatedUserAutomaticRegistrationEnabled && !SecurityRealmType.JDBC.equals(getSecurityRealmType());
    }

    /**
     * El método setAuthenticatedUserAutomaticRegistrationEnabled se utiliza para especificar si el proyecto generado debe registrar automáticamente,
     * o no, los usuarios que se conectan y no están registrados en la base de datos. Un usuario se puede conectar sin estar registrado en la base de
     * datos si el tipo de dominio de seguridad del proyecto no es JDBC.
     *
     * @param enabled true, si el proyecto generado debe registrar automáticamente, o no, los usuarios que se conectan y no están registrados en la
     * base de datos; de lo contrario false.
     */
    public void setAuthenticatedUserAutomaticRegistrationEnabled(boolean enabled) {
        _authenticatedUserAutomaticRegistrationEnabled = enabled;
    }

    /**
     * @return true if authenticated users automatic synchronization should be enabled; false otherwise
     */
    public boolean isAuthenticatedUserAutomaticSynchronizationEnabled() {
        return _authenticatedUserAutomaticSynchronizationEnabled && !SecurityRealmType.JDBC.equals(getSecurityRealmType());
    }

    /**
     * El método setAuthenticatedUserAutomaticSynchronizationEnabled se utiliza para especificar si el proyecto generado debe sincronizar
     * automáticamente, o no, los roles de los usuarios cuando se conectan. Este atributo es utilizado solo si el tipo de dominio de seguridad del
     * proyecto no es JDBC.
     *
     * @param enabled true, si el proyecto generado debe sincronizar automáticamente, o no, los roles de los usuarios cuando se conectan; de lo
     * contrario false.
     */
    public void setAuthenticatedUserAutomaticSynchronizationEnabled(boolean enabled) {
        _authenticatedUserAutomaticSynchronizationEnabled = enabled;
    }

    @Override
    public AutoPreserve getAutoPreserve() {
        return autoPreserve;
    }

    protected String getDefaultAddOnsProjectName() {
        return getAlias() + "-add-ons";
    }

    protected String getDefaultEarProjectName() {
        return getAlias();
    }

    protected String getDefaultEjbProjectName() {
        return getAlias() + "-ejb";
    }

    protected String getDefaultLibProjectName() {
        return getAlias() + "-lib";
    }

    protected String getDefaultLibDirProjectName() {
        return getAlias() + "-lib-dir";
    }

    protected String getDefaultResourcesProjectName() {
        return getAlias() + "-resources";
    }

    protected String getDefaultWebProjectName() {
        return getAlias() + "-war";
    }

    protected String getDefaultWebApiProjectName() {
        return getAlias() + "-war-api";
    }

    protected String getDefaultRootPackageName() {
        return getAlias();
    }

    protected String getDefaultPersistenceRootPackageName() {
        return getRootPackageName();
    }

    protected String getDefaultGoogleCloudStorageBucket() {
        return StrUtils.format(StrUtils.digest(getAlias()), "XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX");
    }

    protected String getDefaultGoogleRecaptchaSiteKey() {
        return "6LeIxAcTAAAAAJcZVRqyHh71UMIEGNQ_MXjiZKhI";
    }

    protected String getDefaultGoogleRecaptchaSecretKey() {
        return "6LeIxAcTAAAAAGG-vFI1TnRWxMZNFuojJ4WifJWe";
    }

    protected boolean getDefaultOperatingSystemShellKeepTempFiles() {
        ProjectStage stage = getProjectStage();
        return ProjectStage.DEVELOPMENT.equals(stage) || ProjectStage.TESTING.equals(stage);
    }

    protected ShortMessageServiceProvider getDefaultShortMessageServiceProvider() {
        return _projectTextingEnabled || _projectTextDebuggingEnabled ? ShortMessageServiceProvider.TWILIO : ShortMessageServiceProvider.UNSPECIFIED;
    }

    protected ProjectStage getDefaultProjectStage() {
        return ProjectStage.DEVELOPMENT;
    }

    protected WebLoginAuthMethod getDefaultWebAuthMethod() {
        return WebLoginAuthMethod.FORM;
    }

    protected WebLoginAuthMethod getDefaultWebApiAuthMethod() {
        return WebLoginAuthMethod.NONE;
    }

    protected WebTokenAuthMethod getDefaultWebTokenAuthMethod() {
        return isWebGoogleSignInEnabled() ? WebTokenAuthMethod.GOOGLE : WebTokenAuthMethod.BASIC;
    }

    protected WebTokenAuthMethod getDefaultWebApiTokenAuthMethod() {
        return isWebApiGoogleSignInEnabled() ? WebTokenAuthMethod.GOOGLE : WebTokenAuthMethod.BASIC;
    }

    protected SecurityRealmType getDefaultSecurityRealmType() {
        return SecurityRealmType.JDBC;
    }

    protected WebTransportGuarantee getDefaultWebTransportGuarantee() {
        return _requestClientCertificateEnabled || _requireClientCertificateEnabled ? WebTransportGuarantee.CONFIDENTIAL : WebTransportGuarantee.NONE;
    }

    protected WebTransportGuarantee getDefaultWebApiTransportGuarantee() {
        return _requestClientCertificateEnabled || _requireClientCertificateEnabled ? WebTransportGuarantee.CONFIDENTIAL : WebTransportGuarantee.NONE;
    }

    protected String getDefaultSecurityRealmName() {
        return getAlias() + "-" + (TYPELESS_REALM_NAME ? "auth" : getSecurityRealmType().name().toLowerCase()) + "-" + "realm";
    }

    protected String getDefaultRoleBasedAccessControllerName() {
        /*
        El valor predeterminado de esta propiedad es el nombre del tipo de dominio de seguridad del proyecto (vea Método setSecurityRealmType).
        return getSecurityRealmType().name();
        **/
        return getAlias();
    }

}
