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
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import org.apache.commons.lang.StringUtils;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.X500NameBuilder;
import org.bouncycastle.asn1.x500.style.BCStyle;

/**
 * Configuración maestra para la generación de certificados.
 */
public class KeyData {

    // <editor-fold defaultstate="collapsed" desc="private final fields">
    private final KeyType type;

    private final KeySubtype subtype;

    private final KeyData issuer;

    private final String alias;

    private final String directory;

    private final String fileType;

    private final String fileName;

    private final String filePath;

    private final String temporalName;

    private final String temporalPath;

    private final String certificatePath;

    private final String jsonPath;

    private final String pemPath;

    private final String signingRequestPath;

    private final String signatoryPath;

    private final String storeType;

    private final String keyAlg;

    private final String sigAlg;

    private final int keySize;

    private final int validityDays;

    private final Date notBefore;

    private final Date notAfter;

    private final String expiry;

    private final char[] storePass;

    private final char[] keyPass;

    private final String commonName;

    private final List<String> domainComponents;

    private final List<String> organizationalUnits;

    private final String organization;

    private final String street;

    private final String locality;

    private final String state;

    private final String postalCode;

    private final String country;

    private final String title;

    private final String givenName;

    private final String surname;

    private final String userID;

    private final List<String> emails;

    private final List<String> extensions;

    private final long serialNumber;
    // </editor-fold>

    KeyData(KeyDataBuilder<?> builder) {
        this.type = builder.getType();
        this.subtype = builder.getSubtype();
        this.issuer = builder.getIssuer();
        this.alias = builder.getAlias();
        this.directory = builder.getDirectory();
        this.fileType = builder.getFileType();
        this.fileName = builder.getFileName();
        this.filePath = resolve(fileName);
        this.temporalName = alias + "." + fileType;
        this.temporalPath = temporalName.equalsIgnoreCase(fileName) ? resolve(alias + ".temporal." + fileType) : resolve(temporalName);
        this.certificatePath = resolve(alias + ".cer");
        this.jsonPath = resolve(alias + ".json");
        this.pemPath = resolve(alias + ".pem");
        this.signingRequestPath = resolve(alias + ".csr");
        this.signatoryPath = type == KeyType.RCA ? temporalPath : filePath;
        this.storeType = builder.getStoreType();
        this.keyAlg = builder.getKeyAlg();
        this.sigAlg = builder.getSigAlg();
        this.keySize = builder.getKeySize();
        this.validityDays = builder.getValidityDays();
        this.notBefore = builder.getNotBefore();
        this.notAfter = builder.getNotAfter();
        this.expiry = builder.getExpiry();
        this.storePass = builder.getStorePass().clone();
        this.keyPass = builder.getKeyPass().clone();
        this.commonName = builder.getCommonName();
        this.domainComponents = List.copyOf(builder.getDomainComponents());
        this.organizationalUnits = List.copyOf(builder.getOrganizationalUnits());
        this.organization = builder.getOrganization();
        this.street = builder.getStreet();
        this.locality = builder.getLocality();
        this.state = builder.getState();
        this.postalCode = builder.getPostalCode();
        this.country = builder.getCountry();
        this.title = builder.getTitle();
        this.givenName = builder.getGivenName();
        this.surname = builder.getSurname();
        this.userID = builder.getUserID();
        this.emails = List.copyOf(builder.getEmails());
        this.extensions = List.copyOf(builder.getExtensions());
        this.serialNumber = builder.getSerialNumber();
    }

    private String resolve(String name) {
        return Paths.get(directory).resolve(name).toString();
    }

    // <editor-fold defaultstate="collapsed" desc="instance field getters">
    public KeyType getType() {
        return type;
    }

    public KeySubtype getSubtype() {
        return subtype;
    }

    public KeyData getIssuer() {
        return issuer;
    }

    public String getAlias() {
        return alias;
    }

    public String getDirectory() {
        return directory;
    }

    public String getFileType() {
        return fileType;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public String getTemporalName() {
        return temporalName;
    }

    public String getTemporalPath() {
        return temporalPath;
    }

    public String getCertificatePath() {
        return certificatePath;
    }

    public String getJsonPath() {
        return jsonPath;
    }

    public String getPemPath() {
        return pemPath;
    }

    public String getSigningRequestPath() {
        return signingRequestPath;
    }

    public String getSignatoryPath() {
        return signatoryPath;
    }

    public String getStoreType() {
        return storeType;
    }

    public String getKeyAlg() {
        return keyAlg;
    }

    public String getSigAlg() {
        return sigAlg;
    }

    public int getKeySize() {
        return keySize;
    }

    public int getValidityDays() {
        return validityDays;
    }

    public Date getNotBefore() {
        return notBefore;
    }

    public Date getNotAfter() {
        return notAfter;
    }

    public String getExpiry() {
        return expiry;
    }

    public char[] getStorePass() {
        return storePass.clone();
    }

    public char[] getKeyPass() {
        return keyPass.clone();
    }

    public String getCommonName() {
        return commonName;
    }

    public List<String> getDomainComponents() {
        return domainComponents;
    }

    public List<String> getOrganizationalUnits() {
        return organizationalUnits;
    }

    public String getOrganization() {
        return organization;
    }

    public String getStreet() {
        return street;
    }

    public String getLocality() {
        return locality;
    }

    public String getState() {
        return state;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    public String getTitle() {
        return title;
    }

    public String getGivenName() {
        return givenName;
    }

    public String getSurname() {
        return surname;
    }

    public String getUserID() {
        return userID;
    }

    public List<String> getEmails() {
        return emails;
    }

    public List<String> getExtensions() {
        return extensions;
    }

    public long getSerialNumber() {
        return serialNumber;
    }

    private boolean dnq = false;

    public X500Name getX500Name() {
        X500NameBuilder builder = new X500NameBuilder(BCStyle.INSTANCE);
        addRDN(builder, BCStyle.SERIALNUMBER, "" + serialNumber);
        if (dnq) {
            addRDN(builder, BCStyle.DN_QUALIFIER, dnq());
        }
        for (String e : emails) {
            addRDN(builder, BCStyle.EmailAddress, e);
        }
        addRDN(builder, BCStyle.UID, userID);
        addRDN(builder, BCStyle.SURNAME, surname);
        addRDN(builder, BCStyle.GIVENNAME, givenName);
        addRDN(builder, BCStyle.T, title);
        addRDN(builder, BCStyle.C, country);
        addRDN(builder, BCStyle.POSTAL_CODE, postalCode);
        addRDN(builder, BCStyle.ST, state);
        addRDN(builder, BCStyle.L, locality);
        addRDN(builder, BCStyle.STREET, street);
        addRDN(builder, BCStyle.O, organization);
        for (String ou : organizationalUnits) {
            addRDN(builder, BCStyle.OU, ou);
        }
        for (String dc : domainComponents) {
            addRDN(builder, BCStyle.DC, dc);
        }
        addRDN(builder, BCStyle.CN, StringUtils.defaultIfBlank(commonName, alias));
        return builder.build();
    }

    private void addRDN(X500NameBuilder builder, org.bouncycastle.asn1.ASN1ObjectIdentifier style, String value) {
        if (value != null) {
            builder.addRDN(style, value);
        }
    }

    private String dnq() {
        String f = "%04d-%02d%02d-%02d%02d-%04d";
        LocalDateTime n = LocalDateTime.now();
        return String.format(f, n.getYear(), n.getMonthValue(), n.getDayOfMonth(), n.getHour(), n.getMinute(), random(10000));
    }

    private int random(int bound) {
        return new Random().nextInt(bound);
    }
    // </editor-fold>

    public enum Disposition {

        UNSET, KEEP, GENERATE

    }

    private Disposition disposition = Disposition.UNSET;

    public Disposition getDisposition() {
        return disposition != Disposition.UNSET || issuer == null ? disposition : issuer.getDisposition();
    }

    public void setDisposition(Disposition disposition) {
        this.disposition = disposition == null ? Disposition.UNSET : disposition;
    }

    public boolean isIssuedBy(KeyData ancestor) {
        if (issuer == null || ancestor == null) {
            return false;
        }
        return issuer.equals(ancestor) || issuer.isIssuedBy(ancestor);
    }

    public List<String> getAliases() throws Exception {
        List<String> aliases = new ArrayList<>();
        aliases.add(alias);
        if (issuer != null) {
            aliases.addAll(issuer.getAliases());
        }
        return aliases;
    }

    public List<KeyData> getIssuers() throws Exception {
        List<KeyData> issuers = new ArrayList<>();
        issuers.add(this);
        if (issuer != null) {
            issuers.addAll(issuer.getIssuers());
        }
        return issuers;
    }

    public void checkSignatureChain() throws Exception {
        checkSignatureChain(0);
    }

    private void checkSignatureChain(int depth) throws Exception {
        if (depth > 0) {
            Path p = Paths.get(signatoryPath);
            if (!(Files.isRegularFile(p) && Files.isReadable(p))) {
                throw new Exception("el archivo " + p.getFileName() + " no ha sido generado o no permite lectura");
            }
        }
        if (issuer != null) {
            issuer.checkSignatureChain(depth + 1);
        }
    }

    /**
     * Genera una representación JSON del objeto.
     *
     * @return String en formato JSON
     */
    public String toJson() {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        // Datos básicos
        json.addProperty("alias", alias);
        json.addProperty("type", type != null ? type.toString() : null);
        json.addProperty("subtype", subtype != null ? subtype.toString() : null);
        json.addProperty("issuer", issuer == null ? null : issuer.alias);
        // Rutas
        json.addProperty("filePath", filePath);
        json.addProperty("tempPath", temporalPath);
        json.addProperty("cerPath", certificatePath);
        json.addProperty("pemPath", pemPath);
        json.addProperty("csrPath", signingRequestPath);
        json.addProperty("sigPath", signatoryPath);
        // Configuración técnica
        json.addProperty("storeType", storeType);
        json.addProperty("keyAlg", keyAlg);
        json.addProperty("sigAlg", sigAlg);
        json.addProperty("keySize", keySize);
        json.addProperty("validity", validityDays);
        json.addProperty("notBefore", notBefore != null ? notBefore.toString() : null);
        json.addProperty("notAfter", notAfter != null ? notAfter.toString() : null);
        json.addProperty("expiry", expiry);
        // Campos organizacionales y de identidad
        json.addProperty("commonName", commonName);
        // Colecciones (solo si no están vacías, similar a la lógica de append en toString)
        if (!domainComponents.isEmpty()) {
            json.add("domainComponents", KeyUtils.GSON.toJsonTree(domainComponents));
        }
        if (!organizationalUnits.isEmpty()) {
            json.add("organizationalUnits", KeyUtils.GSON.toJsonTree(organizationalUnits));
        }
        json.addProperty("organization", organization);
        json.addProperty("street", street);
        json.addProperty("locality", locality);
        json.addProperty("state", state);
        json.addProperty("postalCode", postalCode);
        json.addProperty("country", country);
        json.addProperty("title", title);
        json.addProperty("givenName", givenName);
        json.addProperty("surname", surname);
        json.addProperty("userID", userID);
        if (!emails.isEmpty()) {
            json.add("emails", KeyUtils.GSON.toJsonTree(emails));
        }
        if (!extensions.isEmpty()) {
            json.add("extensions", KeyUtils.GSON.toJsonTree(extensions));
        }
        json.addProperty("serialNumber", serialNumber);
        return KeyUtils.GSON.toJson(json);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        append(sb, "alias", alias);
        append(sb, "type", type);
        append(sb, "subtype", subtype);
        append(sb, "issuer", issuer == null ? null : issuer.alias);
        append(sb, "filePath", filePath);
        append(sb, "tempPath", temporalPath);
        append(sb, "cerPath", certificatePath);
        append(sb, "pemPath", pemPath);
        append(sb, "csrPath", signingRequestPath);
        append(sb, "sigPath", signatoryPath);
        append(sb, "storeType", storeType);
        append(sb, "keyAlg", keyAlg);
        append(sb, "sigAlg", sigAlg);
        append(sb, "keySize", keySize);
        append(sb, "validity", validityDays);
        append(sb, "notBefore", notBefore);
        append(sb, "notAfter", notAfter);
        append(sb, "expiry", expiry);
        append(sb, "commonName", commonName);
        append(sb, "domainComponents", domainComponents);
        append(sb, "organizationalUnits", organizationalUnits);
        append(sb, "organization", organization);
        append(sb, "street", street);
        append(sb, "locality", locality);
        append(sb, "state", state);
        append(sb, "postalCode", postalCode);
        append(sb, "country", country);
        append(sb, "title", title);
        append(sb, "givenName", givenName);
        append(sb, "surname", surname);
        append(sb, "userID", userID);
        append(sb, "emails", emails);
        append(sb, "extensions", extensions);
        append(sb, "serialNumber", serialNumber);
        append(sb, "X500Name", getX500Name());
        return sb.toString();
    }

    private void append(StringBuilder sb, String label, Object value) {
        if (!(value == null || (value instanceof List list && list.isEmpty()))) {
            sb.append(KeyUtils.pad(label)).append(value).append("\n");
        }
    }

    /**
     * Crea los directorios de salida necesarios.
     *
     * @throws Exception Si no se tienen permisos o falla el sistema de archivos.
     */
    public void createDirectory() throws Exception {
        Files.createDirectories(Path.of(directory)).normalize().toString();
    }

    public static KeyDataBuilder<?> builder() {
        return new Builder();
    }

    private static class Builder extends KeyDataBuilder<Builder> {

        @Override
        protected Builder self() {
            return this;
        }

    }

}
