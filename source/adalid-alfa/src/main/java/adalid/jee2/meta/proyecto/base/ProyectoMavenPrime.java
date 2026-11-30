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
import meta.psm.PrimeFacesThemes;
import org.apache.commons.collections.ExtendedProperties;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;

/**
 * @author Jorge Campins
 */
public abstract class ProyectoMavenPrime extends ProyectoMaven {

    private static final Logger logger = LogManager.getLogger(ProyectoMavenPrime.class);

    protected static final String PRIMEFACES_THEME = "primefaces.theme";

    protected static final String PRIMEFACES_THEME_GROUP_ID = "primefaces.theme.groupId";

    protected static final String PRIMEFACES_THEME_ARTIFACT_ID = "primefaces.theme.artifactId";

    protected static final String PRIMEFACES_THEME_VERSION = "primefaces.theme.version";

    protected static final String PRIMEFACES_THEME_SWITCHING_ENABLED = "primefaces.theme.switching.enabled";

    protected static final String PRIMEFACES_VERSION = "primefaces.version";

    protected static final String VERSION_PRIMEFACES = PRIMEFACES_VERSION;

    protected static final String GOOGLE_CLOUD_VERSION = "google.cloud.version";

    protected static final String VERSION_GOOGLE_CLOUD = GOOGLE_CLOUD_VERSION;

    protected static final String GOOGLE_GSON_VERSION = "google.gson.version";

    protected static final String VERSION_GOOGLE_GSON = GOOGLE_GSON_VERSION;

    protected static final String APACHE_COMMONS_CODEC_VERSION = "apache.commons.codec.version";

    protected static final String VERSION_APACHE_COMMONS_CODEC = APACHE_COMMONS_CODEC_VERSION;

    protected static final String APACHE_PDFBOX_VERSION = "apache.pdfbox.version";

    protected static final String VERSION_APACHE_PDFBOX = APACHE_PDFBOX_VERSION;

    protected static final String APACHE_TIKA_VERSION = "apache.tika.version";

    protected static final String VERSION_APACHE_TIKA = APACHE_TIKA_VERSION;

    protected static final String APACHE_VELOCITY_VERSION = "apache.velocity.version";

    protected static final String VERSION_APACHE_VELOCITY = APACHE_VELOCITY_VERSION;

    protected static final String BOUNCYCASTLE_PKIX_VERSION = "bouncycastle.pkix.version";

    protected static final String VERSION_BOUNCYCASTLE_PKIX = BOUNCYCASTLE_PKIX_VERSION;

    protected static final String BOUNCYCASTLE_PROV_VERSION = "bouncycastle.prov.version";

    protected static final String VERSION_BOUNCYCASTLE_PROV = BOUNCYCASTLE_PROV_VERSION;

    protected static final String CHARTJS_JAVA_MODEL_VERSION = "chartjs.java.model.version";

    protected static final String VERSION_CHARTJS_JAVA_MODEL = CHARTJS_JAVA_MODEL_VERSION;

    protected static final String GOOGLE_ZXING_VERSION = "com.google.zxing.version";

    protected static final String VERSION_GOOGLE_ZXING = GOOGLE_ZXING_VERSION;

    protected static final String GOOGLE_GUAVA_VERSION = "google.guava.version";

    protected static final String VERSION_GOOGLE_GUAVA = GOOGLE_GUAVA_VERSION;

    protected static final String JACKSON_BOM_VERSION = "jackson.bom.version";

    protected static final String VERSION_JACKSON_BOM = JACKSON_BOM_VERSION;

    protected static final String GOOGLE_AUTHENTICATOR_VERSION = "warrenstrange.googleauth.version";

    protected static final String VERSION_GOOGLE_AUTHENTICATOR = GOOGLE_AUTHENTICATOR_VERSION;

    protected static final String JSQLPARSER_VERSION = "jsqlparser.version";

    protected static final String VERSION_JSQLPARSER = JSQLPARSER_VERSION;

    protected static final String LOG4J_VERSION = "log4j.version";

    protected static final String VERSION_LOG4J = LOG4J_VERSION;

    protected static final String LOG4J1_COMPATIBILITY = "log4j1.compatibility";

    protected static final String COMPATIBILIDAD_LOG4J1 = LOG4J1_COMPATIBILITY;

    protected static final String CRYPTACULAR_VERSION = "cryptacular.version";

    protected static final String VERSION_CRYPTACULAR = CRYPTACULAR_VERSION;

    protected static final String PASSAY_VERSION = "passay.version";

    protected static final String VERSION_PASSAY = PASSAY_VERSION;

    protected static final String PLANTUML_VERSION = "plantuml.version";

    protected static final String VERSION_PLANTUML = PLANTUML_VERSION;

    protected static final String TWILIO_VERSION = "twilio.version";

    protected static final String VERSION_TWILIO = TWILIO_VERSION;

    protected static final String WEBAUTHN4J_VERSION = "webauthn4j.version";

    protected static final String VERSION_WEBAUTHN4J = WEBAUTHN4J_VERSION;

    protected static final String ECLIPSELINK_VERSION = "eclipselink.version";

    protected static final String VERSION_ECLIPSELINK = ECLIPSELINK_VERSION;

    protected static final String DEFAULT_THEME = PrimeFacesThemes.SAGA;

    protected static final String DEFAULT_THEME_GROUP_ID = "org.primefaces.themes";

    private String _theme;

    private String _themeGroupId;

    private String _themeArtifactId;

    private String _themeVersion;

    private Boolean _themeSwitchingEnabled;

    private int _themeDialogWidthSubtrahend = 32; // 64;

    private int _themeDialogHeightSubtrahend = 40; // 80;

    private DialogPosition _themeDialogPosition = DialogPosition.CENTER;

    protected enum DialogPosition {

        CENTER, LEFT, RIGHT, TOP, BOTTOM, LEFT_TOP, LEFT_BOTTOM, RIGHT_TOP, RIGHT_BOTTOM

    }

    @Override
    protected void loadPrivateProperties(Level level, ExtendedProperties properties) {
        super.loadPrivateProperties(level, properties);
        if (_themeSwitchingEnabled == null) {
            String s = properties.getString(PRIMEFACES_THEME_SWITCHING_ENABLED);
            if (s != null) {
                setThemeSwitchingEnabled(BitUtils.valueOf(s));
                logger.log(level, PRIMEFACES_THEME_SWITCHING_ENABLED + "=" + isThemeSwitchingEnabled());
            }
        }
        if (_theme == null) {
            String s = properties.getString(PRIMEFACES_THEME);
            if (s != null) {
                setTheme(s);
                logger.log(level, PRIMEFACES_THEME + "=" + getTheme());
            }
        }
        if (_themeGroupId == null) {
            String s = properties.getString(PRIMEFACES_THEME_GROUP_ID);
            if (s != null) {
                setThemeGroupId(s);
                logger.log(level, PRIMEFACES_THEME_GROUP_ID + "=" + getThemeGroupId());
            }
        }
        if (_themeArtifactId == null) {
            String s = properties.getString(PRIMEFACES_THEME_ARTIFACT_ID);
            if (s != null) {
                setThemeArtifactId(s);
                logger.log(level, PRIMEFACES_THEME_ARTIFACT_ID + "=" + getThemeArtifactId());
            }
        }
        if (_themeVersion == null) {
            String s = properties.getString(PRIMEFACES_THEME_VERSION);
            if (s != null) {
                setThemeVersion(s);
                logger.log(level, PRIMEFACES_THEME_VERSION + "=" + getThemeVersion());
            }
        }
    }

    /**
     * Returns {@code true} if PrimeFaces jar of the specified major version (from 11 onwards) contains the specified theme.
     *
     * @param version PrimeFaces major version, from 11 onwards
     * @param theme theme whose presence is to be tested
     * @return {@code true} if PrimeFaces jar of the specified major version (from 11 onwards) contains the specified theme
     */
    public boolean primefacesJarContains(String version, String theme) {
        return PrimeFacesThemes.primefacesJarContains(version, theme);
    }

    /**
     * @return the theme
     */
    public String getTheme() {
        return StringUtils.defaultIfBlank(_theme, getDefaultTheme());
    }

    /**
     * El método setTheme se utiliza para especificar el nombre del tema de interfaz gráfica del proyecto generado. El valor predeterminado de esta
     * propiedad es <b>saga</b> (campo SAGA de la clase PrimeFacesThemes).
     *
     * @param theme nombre del tema de interfaz gráfica del proyecto generado; si el proyecto generado permite cambiar el tema, este será el nombre
     * del tema inicial. Puede utilizar como argumento los campos definidos en la clase PrimeFacesThemes.
     */
    public void setTheme(String theme) {
        _theme = StrUtils.getMavenIdentifier(theme);
    }

    protected String getDefaultTheme() {
        String version = getEnvironmentVariable(PRIMEFACES_VERSION);
        if (version != null && version.matches("^\\d+(\\.\\d+)+")) {
            ArtifactVersion artifactVersion = new DefaultArtifactVersion(version);
            if (artifactVersion.getMajorVersion() > 14) {
                return PrimeFacesThemes.SAGA_BLUE;
            }
        }
        return DEFAULT_THEME;
    }

    public int getThemeDialogWidthSubtrahend() {
        return _themeDialogWidthSubtrahend;
    }

    /**
     * El método setThemeDialogWidthSubtrahend se utiliza para especificar la cantidad de pixeles para ajustar el ancho de diálogos dinámicos.
     *
     * @param subtrahend cantidad de pixeles; debe ser un numero entre 0 y 320. El valor predeterminado es 32.
     */
    public void setThemeDialogWidthSubtrahend(int subtrahend) {
        _themeDialogWidthSubtrahend = subtrahend < 0 ? 0 : subtrahend > 320 ? 320 : subtrahend;
    }

    public int getThemeDialogHeightSubtrahend() {
        return _themeDialogHeightSubtrahend;
    }

    /**
     * El método setThemeDialogHeightSubtrahend se utiliza para especificar la cantidad de pixeles para ajustar el alto de diálogos dinámicos.
     *
     * @param subtrahend cantidad de pixeles; debe ser un numero entre 0 y 240. El valor predeterminado es 40.
     */
    public void setThemeDialogHeightSubtrahend(int subtrahend) {
        _themeDialogHeightSubtrahend = subtrahend < 0 ? 0 : subtrahend > 240 ? 240 : subtrahend;
    }

    public DialogPosition getThemeDialogPosition() {
        return _themeDialogPosition;
    }

    /**
     * El método setThemeDialogPosition se utiliza para especificar la posición inicial de diálogos dinámicos.
     *
     * @param position elemento de la enumeración ProyectoMavenPrime.DialogPosition. El valor predeterminado es DialogPosition.CENTER.
     */
    public void setThemeDialogPosition(DialogPosition position) {
        _themeDialogPosition = position == null ? DialogPosition.CENTER : position;
    }

    /**
     * @return the theme group id
     */
    public String getThemeGroupId() {
        return StringUtils.defaultIfBlank(_themeGroupId, getDefaultThemeGroupId());
    }

    /**
     * El método setThemeGroupId se utiliza para especificar el grupo del artefacto Maven del tema de interfaz gráfica del proyecto generado. El valor
     * predeterminado de esta propiedad es <b>org.primefaces.themes</b>.
     *
     * @param groupId grupo del artefacto Maven del tema de la interfaz gráfica del proyecto generado.
     */
    public void setThemeGroupId(String groupId) {
        _themeGroupId = StrUtils.getMavenIdentifier(groupId);
    }

    protected String getDefaultThemeGroupId() {
        return DEFAULT_THEME_GROUP_ID;
    }

    /**
     * @return the theme artifact id
     */
    public String getThemeArtifactId() {
        return StringUtils.defaultIfBlank(_themeArtifactId, getDefaultThemeArtifactId());
    }

    /**
     * El método setThemeArtifactId se utiliza para especificar el nombre del artefacto Maven del tema de interfaz gráfica del proyecto generado.
     *
     * @param artifactId nombre del artefacto Maven del tema de la interfaz gráfica del proyecto generado.
     */
    public void setThemeArtifactId(String artifactId) {
        _themeArtifactId = StrUtils.getMavenIdentifier(artifactId);
    }

    protected String getDefaultThemeArtifactId() {
        return null; // isThemeSwitchingEnabled() ? DEFAULT_ALL_THEMES_ARTIFACT_ID : getTheme();
    }

    /**
     * @return the theme version
     */
    public String getThemeVersion() {
        return StringUtils.defaultIfBlank(_themeVersion, getDefaultThemeVersion());
    }

    /**
     * El método setThemeVersion se utiliza para especificar la versión del artefacto Maven del tema de interfaz gráfica del proyecto generado.
     *
     * @param version versión del artefacto Maven del tema de la interfaz gráfica del proyecto generado.
     */
    public void setThemeVersion(String version) {
        _themeVersion = StrUtils.getMavenVersion(version);
    }

    protected String getDefaultThemeVersion() {
        return null; // DEFAULT_ALL_THEMES_VERSION;
    }

    /**
     * @return true if the theme switching is enabled; false otherwise
     */
    public boolean isThemeSwitchingEnabled() {
        return _themeSwitchingEnabled == null || BitUtils.valueOf(_themeSwitchingEnabled);
    }

    /**
     * El método setThemeSwitchingEnabled se utiliza para especificar si el proyecto generado permite, o no, cambiar el tema de la interfaz gráfica.
     * El valor predeterminado de esta propiedad es <b>true</b> (permite cambiar el tema).
     *
     * @param enabled true, si el proyecto generado permite cambiar el tema de la interfaz gráfica; de lo contrario false.
     */
    public void setThemeSwitchingEnabled(boolean enabled) {
        _themeSwitchingEnabled = enabled;
    }

}
