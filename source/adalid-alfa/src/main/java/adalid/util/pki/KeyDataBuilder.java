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
package adalid.util.pki;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * KeyData builder.
 *
 * @param <T> builder type
 * @author Jorge Campins
 */
public abstract class KeyDataBuilder<T extends KeyDataBuilder<T>> {

    private static final Logger logger = LogManager.getLogger(KeyDataBuilder.class);

    // <editor-fold defaultstate="collapsed" desc="private instance fields">
    private KeyType type;

    private KeySubtype subtype;

    private KeyEntry entry;

    private KeyData issuer;

    private String alias;

    private String label = "<unknown alias> ";

    private String directory;

    private String fileType;

    private String fileName;

    private String storeType;

    private String keyAlg;

    private String sigAlg;

    private int keySize = 0;

    private int validityDays = 365;

    private Date notBefore;

    private Date notAfter;

    private String expiry;

    private char[] storePass;

    private char[] keyPass;

    private String commonName;

    private final List<String> domainComponents = new ArrayList<>();

    private final List<String> organizationalUnits = new ArrayList<>();

    private String organization;

    private String street;

    private String locality;

    private String state;

    private String postalCode;

    private String country;

    private String title;

    private String givenName;

    private String surname;

    private String userID;

    private final List<String> emails = new ArrayList<>();

    private final List<String> extensions = new ArrayList<>();

    private long serialNumber;
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="instance field getters">
    /**
     * @return the type
     */
    KeyType getType() {
        return type;
    }

    /**
     * @return the subtype
     */
    KeySubtype getSubtype() {
        return subtype;
    }

    /**
     * @return the issuer
     */
    KeyData getIssuer() {
        return issuer;
    }

    /**
     * @return the alias
     */
    String getAlias() {
        return alias;
    }

    /**
     * @return the directory
     */
    String getDirectory() {
        return directory;
    }

    /**
     * @return the fileType
     */
    String getFileType() {
        return fileType;
    }

    /**
     * @return the fileName
     */
    String getFileName() {
        return fileName;
    }

    /**
     * @return the storeType
     */
    String getStoreType() {
        return storeType;
    }

    /**
     * @return the keyAlg
     */
    String getKeyAlg() {
        return keyAlg;
    }

    /**
     * @return the sigAlg
     */
    String getSigAlg() {
        return sigAlg;
    }

    /**
     * @return the keySize
     */
    int getKeySize() {
        return keySize;
    }

    /**
     * @return the validityDays
     */
    int getValidityDays() {
        return validityDays;
    }

    /**
     * @return the notBefore
     */
    Date getNotBefore() {
        return notBefore;
    }

    /**
     * @return the notAfter
     */
    Date getNotAfter() {
        return notAfter;
    }

    /**
     * @return the expiry
     */
    String getExpiry() {
        return expiry;
    }

    /**
     * @return the storePass
     */
    char[] getStorePass() {
        return storePass;
    }

    /**
     * @return the keyPass
     */
    char[] getKeyPass() {
        return keyPass;
    }

    /**
     * @return the commonName
     */
    String getCommonName() {
        return commonName;
    }

    /**
     * @return the domainComponents
     */
    List<String> getDomainComponents() {
        return domainComponents;
    }

    /**
     * @return the organizationalUnits
     */
    List<String> getOrganizationalUnits() {
        return organizationalUnits;
    }

    /**
     * @return the organization
     */
    String getOrganization() {
        return organization;
    }

    /**
     * @return the street
     */
    String getStreet() {
        return street;
    }

    /**
     * @return the locality
     */
    String getLocality() {
        return locality;
    }

    /**
     * @return the state
     */
    String getState() {
        return state;
    }

    /**
     * @return the postalCode
     */
    String getPostalCode() {
        return postalCode;
    }

    /**
     * @return the country
     */
    String getCountry() {
        return country;
    }

    /**
     * @return the title
     */
    String getTitle() {
        return title;
    }

    /**
     * @return the givenName
     */
    String getGivenName() {
        return givenName;
    }

    /**
     * @return the surname
     */
    String getSurname() {
        return surname;
    }

    /**
     * @return the userID
     */
    String getUserID() {
        return userID;
    }

    /**
     * @return the emails
     */
    List<String> getEmails() {
        return emails;
    }

    /**
     * @return the extensions
     */
    List<String> getExtensions() {
        return extensions;
    }

    /**
     * @return the serialNumber
     */
    long getSerialNumber() {
        return serialNumber;
    }
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="instance fluent setters">
    public T withType(KeyType type) {
        this.type = type;
        return self();
    }

    public T withSubtype(KeySubtype subtype) {
        this.subtype = subtype;
        return self();
    }

    public T withEntry(KeyEntry entry) {
        this.entry = entry;
        return self();
    }

    public T withIssuer(KeyData issuer) {
        this.issuer = issuer;
        return self();
    }

    public T withAlias(String alias) {
        this.alias = StringUtils.trimToNull(alias);
        if (this.alias != null) {
            label = "[" + this.alias + "] ";
        }
        return self();
    }

    public T withDirectory(String dir) {
        this.directory = StringUtils.trimToNull(dir);
        return self();
    }

    public T withFileName(String fileName) {
        this.fileName = StringUtils.trimToNull(fileName);
        return self();
    }

    public T withStoreType(String storeType) {
        this.storeType = StringUtils.trimToNull(storeType);
        return self();
    }

    public T withKeyAlg(String keyAlg) {
        this.keyAlg = StringUtils.trimToNull(keyAlg);
        return self();
    }

    public T withSigAlg(String sigAlg) {
        this.sigAlg = StringUtils.trimToNull(sigAlg);
        return self();
    }

    public T withKeySize(int size) {
        this.keySize = size;
        return self();
    }

    public T withValidityDays(int days) {
        this.validityDays = days;
        return self();
    }

    public T withPassword(String password) {
        this.storePass = StringUtils.isNotBlank(password) ? password.trim().toCharArray() : null;
        this.keyPass = this.storePass;
        return self();
    }

    public T withCommonName(String cn) {
        this.commonName = StringUtils.trimToNull(cn);
        return self();
    }

    public T withDomainComponents(String... strings) {
        if (strings != null && strings.length > 0) {
            for (String string : strings) {
                if (StringUtils.trimToNull(string) instanceof String dc) {
                    this.domainComponents.add(dc);
                }
            }
        }
        return self();
    }

    public T withOrganizationalUnit(String... strings) {
        if (strings != null && strings.length > 0) {
            for (String string : strings) {
                if (StringUtils.trimToNull(string) instanceof String ou) {
                    this.organizationalUnits.add(ou);
                }
            }
        }
        return self();
    }

    public T withOrganization(String o) {
        this.organization = StringUtils.trimToNull(o);
        return self();
    }

    public T withStreet(String street) {
        this.street = StringUtils.trimToNull(street);
        return self();
    }

    public T withLocality(String l) {
        this.locality = StringUtils.trimToNull(l);
        return self();
    }

    public T withState(String st) {
        this.state = StringUtils.trimToNull(st);
        return self();
    }

    public T withPostalCode(String pc) {
        this.postalCode = StringUtils.trimToNull(pc);
        return self();
    }

    public T withCountry(String c) {
        this.country = StringUtils.trimToNull(c);
        return self();
    }

    public T withTitle(String c) {
        this.title = StringUtils.trimToNull(c);
        return self();
    }

    public T withGivenName(String c) {
        this.givenName = StringUtils.trimToNull(c);
        return self();
    }

    public T withSurname(String c) {
        this.surname = StringUtils.trimToNull(c);
        return self();
    }

    public T withUserID(String c) {
        this.userID = StringUtils.trimToNull(c);
        return self();
    }

    public T withEmails(String... strings) {
        if (strings != null && strings.length > 0) {
            for (String string : strings) {
                if (StringUtils.trimToNull(string) instanceof String email) {
                    this.emails.add(email);
                }
            }
        }
        return self();
    }

    public T withExtensions(String... strings) {
        if (strings != null && strings.length > 0) {
            for (String string : strings) {
                if (StringUtils.trimToNull(string) instanceof String ext) {
                    this.extensions.add(ext);
                }
            }
        }
        return self();
    }
    // </editor-fold>

    protected abstract T self();

    public KeyData build() throws Exception {
        validate();
        finalise();
        return new KeyData(this);
    }

    private void validate() {
        validateType();
        validateSubype();
        validateIssuer();
        validateAlias();
        validateDirectory();
        validateStoreType();
        validateKeyAlg();
        validateSigAlg();
        validateKeySize();
        validateValidityDays();
        validatePassword();
        validateString(commonName, "commonName", false, 64);
        validateDomainComponents();
        validateOrganizationalUnits();
        validateString(organization, "organization", type == KeyType.RCA, 64);
        validateString(street, "street", false, 128);
        validateString(locality, "locality", false, 128);
        validateString(state, "state", false, 64);
        validateString(postalCode, "postalCode", false, 16);
        validateString(country, "country", type == KeyType.RCA, 2, 2, "debe ser un código de país conforme a la norma ISO 3166-1 alfa-2");
        validateString(title, "title", false, 64);
        validateString(givenName, "givenName", false, 64);
        validateString(surname, "surname", false, 64);
        validateString(userID, "userID", false, 64);
        validateEmails();
        validateExtensions();
    }

    private void validateType() {
        if (type == null) {
            throw new IllegalArgumentException(label + "type es obligatorio");
        }
    }

    private void validateSubype() {
        if (subtype == null && type == KeyType.EEC) {
            throw new IllegalArgumentException(label + "subtype es obligatorio si type es EEC");
        }
        if (subtype != null && type == KeyType.RCA) {
            throw new IllegalArgumentException(label + "subtype no se debe especificar si type es RCA");
        }
    }

    private void validateIssuer() {
        if (issuer == null && type != KeyType.RCA && entry != null) {
            inferIssuer();
        }
        if (issuer == null && type != KeyType.RCA) {
            throw new IllegalArgumentException(label + "issuer es obligatorio si type no es RCA");
        }
        if (issuer != null && type == KeyType.RCA) {
            throw new IllegalArgumentException(label + "issuer no se debe especificar si type es RCA");
        }
        if (issuer != null) {
            if (issuer.getType() == KeyType.EEC) {
                throw new IllegalArgumentException(label + "el type del issuer no puede ser EEC");
            }
            KeySubtype issuerSubtype = issuer.getSubtype();
            if (issuerSubtype != null && issuerSubtype != subtype) {
                throw new IllegalArgumentException(label + "el subtype del issuer no es igual a subtype");
            }
        }
    }

    private void inferIssuer() {
        String packageName = entry.getClass().getPackageName();
        while (packageName.contains(".")) {
            packageName = packageName.substring(0, packageName.lastIndexOf('.'));
            String caClassName = packageName + ".CA";
            try {
                Class<?> c = Class.forName(caClassName);
                if (KeyEntry.class.isAssignableFrom(c)) {
                    @SuppressWarnings("unchecked")
                    Class<? extends KeyEntry> clazz = (Class<? extends KeyEntry>) c;
                    KeyEntry instance = KeyEntry.getInstance(clazz);
                    KeyData data = instance.getKeyData();
                    issuer = data != null ? data : instance.build();
                    logger.trace(KeyUtils.pad("inferIssuer") + entry.getClass().getCanonicalName() + ".inferred-issuer = " + instance.getClass().getCanonicalName());
                    break;
                }
            } catch (ClassNotFoundException e) {
                // Se continúa la búsqueda recursiva hacia el paquete padre
            } catch (Exception e) {
                throw new RuntimeException("Error al inferir el emisor de " + entry.getClass().getCanonicalName(), e);
            }
        }
    }

    private static final Pattern ALIAS_PATTERN = Pattern.compile("^[a-zA-Z][\\w\\-]{2,49}$");

    private void validateAlias() {
        if (alias == null) {
            throw new IllegalArgumentException(this + ": alias es obligatorio");
        }
        if (!ALIAS_PATTERN.matcher(alias).matches()) {
            throw new IllegalArgumentException(label + "alias \"" + alias + "\" no es válido"
                + "; debe tener entre 3 y 50 caracteres"
                + ", debe comenzar por una letra y solo puede contener letras, numeros, guiones y guiones bajos");
        }
    }

    private void validateDirectory() {
        if (directory != null) {
            try {
                Path p = Paths.get(directory);
                if (type == KeyType.RCA) {
                    if (!(Files.isDirectory(p) && Files.isWritable(p))) {
                        throw new Exception("directory no existe o no es un directorio que permita escritura");
                    }
                } else if (p.isAbsolute()) {
                    throw new Exception("directory debe ser un relativo (al directory del RCA) si type no es RCA");
                }
            } catch (Exception e) {
                throw new IllegalArgumentException(label + "directory no es válido"
                    + "; motivo: " + KeyUtils.getString(e));
            }
        }
    }

    private void validateStoreType() {
        if (!(storeType == null || storeType.equals("PKCS11") || storeType.equals("PKCS12") || storeType.equals("JKS"))) {
            throw new IllegalArgumentException(label + "storeType debe ser PKCS11, PKCS12 o JKS");
        }
    }

    private void validateKeyAlg() {
        if (!(keyAlg == null || keyAlg.equals("EC") || keyAlg.equals("RSA"))) {
            throw new IllegalArgumentException(label + "keyAlg debe ser EC o RSA");
        }
    }

    private void validateSigAlg() {
        if (sigAlg == null) {
            // se usará el valor por omisión
        } else if ("EC".equals(keyAlg)) {
            if (!sigAlg.equals("SHA256withECDSA")) {
                throw new IllegalArgumentException(label + "sigAlg debe ser SHA256withECDSA cuando keyAlg es EC");
            }
        } else if ("RSA".equals(keyAlg)) {
            if (!sigAlg.equals("SHA256withRSA") && !sigAlg.equals("SHA384withRSA")) {
                throw new IllegalArgumentException(label + "sigAlg debe ser SHA256withRSA o SHA384withRSA cuando keyAlg es RSA");
            }
        }
    }

    private void validateKeySize() {
        if (keySize == 0) {
            // se usará el valor por omisión
        } else if ("EC".equals(keyAlg)) {
            if (keySize != 256 && keySize != 384) {
                throw new IllegalArgumentException(label + "keySize debe ser 256 o 384 cuando keyAlg es EC");
            }
        } else if ("RSA".equals(keyAlg)) {
            if (keySize != 2048 && keySize != 3072 && keySize != 4096) {
                throw new IllegalArgumentException(label + "keySize debe ser 2048, 3072 o 4096 cuando keyAlg es RSA");
            }
        }
    }

    private void validateValidityDays() {
        if (validityDays < 1 || validityDays > 7305) {
            throw new IllegalArgumentException(label + "validityDays debe ser mayor que 0 y menor o igual a 7305");
        }
    }

    private void validatePassword() {
        if (storePass == null) {
            throw new IllegalArgumentException(label + "password es obligatorio");
        }
        if (storePass.length < 6 || storePass.length > 256) {
            throw new IllegalArgumentException(label + "password debe tener entre 6 y 256 caracteres");
        }
    }

    private void validateDomainComponents() {
        if (domainComponents.isEmpty()) {
            return;
        }
        for (String dc : domainComponents) {
            validateString(dc, "DC", true, 64);
        }
    }

    private void validateOrganizationalUnits() {
        if (organizationalUnits.isEmpty()) {
            return;
        }
        for (String ou : organizationalUnits) {
            validateString(ou, "OU", true, 64);
        }
    }

    /**
     * Java email validation using regex. https://howtodoinjava.com/regex/java-regex-validate-email-address/
     */
    private static final String EMAIL_REGEX = "^[\\p{L}0-9_!#$%&'*+/=?`{|}~^-]+(?:\\.[\\p{L}0-9_!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    private void validateEmails() {
        if (emails.isEmpty()) {
            return;
        }
        for (String email : emails) {
            validateString(email, "email", true, 128, 6);
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                throw new IllegalArgumentException(label + "email \"" + email + "\" no cumple con el patrón de dirección de correo electrónico");
            }
        }
    }

    private void validateExtensions() {
        if (extensions.isEmpty()) {
            return;
        }
        String san = null;
        List<String> others = new ArrayList<>();
        for (String ext : extensions) {
            String low = ext.toLowerCase();
            if (low.startsWith("san=")) {
                if (type != KeyType.EEC) {
                    throw new IllegalArgumentException(label + "extensions puede contener la extensión SAN solo si type es EEC");
                } else if (san == null) {
                    san = StringUtils.trimToNull(ext.substring(4));
                    if (san == null) {
                        throw new IllegalArgumentException(label + "falta el valor de la extensión SAN");
                    }
                } else {
                    throw new IllegalArgumentException(label + "extensions puede contener una sola extensión SAN");
                }
            } else {
                others.add(ext);
            }
        }
        if (others.isEmpty()) {
            validateSAN(san);
        } else {
            throw new IllegalArgumentException(label + "extensions no puede contener: " + others);
        }
    }

    private static final String[] SAN = {"dns", "ip"};

    private void validateSAN(String san) {
        if (san != null) {
            String[] entries = san.split(",");
            for (String e : entries) {
                if (e.isBlank()) {
                    throw new IllegalArgumentException(label + "el valor de la extensión SAN no es válido");
                }
                String[] kvp = e.split(":");
                String k = kvp[0].trim().toLowerCase();
                if (k.isBlank()) {
                    throw new IllegalArgumentException(label + "el valor de la extensión SAN no es válido");
                }
                if (ArrayUtils.contains(SAN, k)) {
                    if (kvp.length != 2 || kvp[1].trim().isBlank()) {
                        throw new IllegalArgumentException(label + "falta el valor de " + k + " en la extensión SAN");
                    }
                } else {
                    throw new IllegalArgumentException(label + "SAN no soportado: " + k + "; solo se permiten " + ArrayUtils.toString(SAN));
                }
            }
        }
    }

    private static final Pattern VALID_STRING_PATTERN = Pattern.compile("^[\\p{L}0-9 .,\\-_/@#=+]+$");

    private void validateString(String string, String field, boolean required, int max) {
        validateString(string, field, required, max, 0);
    }

    private void validateString(String string, String field, boolean required, int max, int min) {
        validateString(string, field, required, max, min, null);
    }

    private void validateString(String string, String field, boolean required, int max, int min, String reason) {
        String value = StringUtils.trimToNull(string);
        if (value == null) {
            if (required) {
                throw new IllegalArgumentException(label + field + " es requerido");
            }
            return;
        }
        int l = value.length();
        boolean b1 = max > 0 && l > max;
        boolean b2 = min > 0 && l < min;
        boolean b3 = !VALID_STRING_PATTERN.matcher(value).matches();
        if (b1 || b2 || b3) {
            String str = label + field + " \"" + value + "\" no es válido; " + field + " ";
            if (StringUtils.isNotBlank(reason)) {
                str += reason.trim() + "; ";
            }
            String and = " y ";
            if (b1 && b2) {
                if (max == min) {
                    str += "debe tener exactamente " + max + " caracteres";
                } else {
                    str += "debe tener entre " + min + " y " + max + " caracteres";
                }
            } else if (b1) {
                str += "debe tener máximo " + max + " caracteres";
            } else if (b2) {
                str += "debe tener mínimo " + min + " caracteres";
            } else {
                and = "";
            }
            if (b3) {
                str += and + "solo puede contener letras, numeros, espacios, arrobas, puntos, guiones y guiones bajos";
            }
            throw new IllegalArgumentException(str);
        }
    }

    private static final String USER_DIR = System.getProperty("user.dir");

    private void finalise() {
        Path p;
        if (directory == null && issuer == null) {
            p = Paths.get(USER_DIR);
        } else if (directory == null && issuer != null) {
            p = Paths.get(issuer.getDirectory());
        } else if (issuer == null) {
            p = Paths.get(directory);
        } else {
            p = Paths.get(issuer.getDirectory(), directory);
        }
        directory = p.resolve(alias).normalize().toString();
        if (fileType == null) {
            fileType = "p12";
        }
        if (fileName == null) {
            fileName = alias + "." + fileType;
        }
        if (fileName.endsWith("." + fileType) && type == KeyType.RCA) {
            fileName = StringUtils.substringBeforeLast(fileName, ".") + ".truststore";
        }
        if (storeType == null) {
            storeType = issuer != null ? issuer.getStoreType() : "PKCS12";
        }
        if (keyAlg == null) {
            keyAlg = issuer != null ? issuer.getKeyAlg() : "RSA";
        }
        if (sigAlg == null) {
            sigAlg = issuer != null ? issuer.getSigAlg() : "EC".equals(keyAlg) ? "SHA256withECDSA" : "SHA384withRSA";
        }
        if (keySize == 0) {
            keySize = issuer != null ? issuer.getKeySize() : "EC".equals(keyAlg) ? 384 : 4096;
        }
        ZonedDateTime since = ZonedDateTime.now().with(LocalTime.MIN);
        ZonedDateTime until = since.plusDays(validityDays);
        notBefore = Date.from(since.toInstant());
        notAfter = Date.from(until.toInstant());
        expiry = until.withZoneSameInstant(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyMMddHHmmss'Z'"));
        if (commonName == null) {
            commonName = alias;
        }
        if (issuer != null) {
            if (organization == null) {
                organization = issuer.getOrganization();
            }
            if (country == null) {
                country = issuer.getCountry();
            }
            if (state == null && StringUtils.equalsIgnoreCase(country, issuer.getCountry())) {
                state = issuer.getState();
            }
            if (locality == null && StringUtils.equalsIgnoreCase(state, issuer.getState())) {
                locality = issuer.getLocality();
            }
        }
        serialNumber = KeyUtils.getNextSerialNumber();
    }

    @Override
    public String toString() {
        List<String> sb = new ArrayList<>();
        append(sb, "alias", alias);
        append(sb, "type", type);
        append(sb, "subtype", subtype);
        append(sb, "issuer", issuer == null ? null : issuer.getAlias());
        append(sb, "commonName", commonName);
        append(sb, "userID", userID);
        return getClass().getSimpleName() + "=" + sb;
    }

    private void append(List<String> sb, String label, Object value) {
        if (!(value == null || (value instanceof List list && list.isEmpty()))) {
            sb.add(label + ": " + value);
        }
    }

}
