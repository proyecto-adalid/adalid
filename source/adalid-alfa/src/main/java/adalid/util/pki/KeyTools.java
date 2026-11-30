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

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import javax.swing.JOptionPane;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.pkcs.Attribute;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.ExtendedKeyUsage;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.KeyPurposeId;
import org.bouncycastle.asn1.x509.KeyUsage;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509ExtensionUtils;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import org.bouncycastle.pkcs.PKCSException;
import org.bouncycastle.pkcs.jcajce.JcaPKCS10CertificationRequest;
import org.bouncycastle.pkcs.jcajce.JcaPKCS10CertificationRequestBuilder;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;

/**
 * Utilidades para la gestión de infraestructura de clave pública (PKI). Permite la generación de CAs, certificados de servidor, certificados
 * personales y la manipulación de almacenes de claves (KeyStores) y confianza (TrustStores).
 *
 * @author Jorge Campins
 */
public class KeyTools {

    static {
        if (Security.getProvider("BC") == null) {
            Security.addProvider(new BouncyCastleProvider());
        }
    }

    private static final Logger logger = LogManager.getLogger(KeyTools.class);

    /**
     * Construye el TrustStore de la aplicación incluyendo la entidad certificadora (CA).
     *
     * @param data Objeto KeyData con la configuración de la CA emisor.
     * @throws Exception Si ocurre un error en la generación, exportación o almacenamiento.
     */
    public static void buildApplicationTrustStore(KeyData data) throws Exception {
        logger.info(pad("certificateChain") + StringUtils.join(data.getAliases(), ", "));
        data.createDirectory();
        if (confirmGeneration(data)) {
            buildRootCertificateAuthority(data);
            exportCertificateAuthority(data);
            buildTrustStore(data);
            writeJsonFile(data);
        }
    }

    /**
     * Genera el par de claves para la Autoridad Certificadora.
     *
     * @param data Datos de la CA para la generación de claves.
     * @throws Exception Si falla la generación criptográfica o el guardado del almacén.
     */
    private static void buildRootCertificateAuthority(KeyData data) throws Exception {
        String keyFile = data.getFilePath();
        logger.trace(pad("buildRootCertificateAuthority") + keyFile);
        KeyStore keyStore = generateKeyPair(data);
        String temFile = data.getTemporalPath();
        listKeyStore(temFile, keyStore, data.getKeyPass());
    }

    /**
     * Exporta el certificado de la CA a un archivo físico .cer.
     *
     * @param data Datos de la CA que contiene las rutas de origen y destino.
     * @throws Exception Si hay errores al cargar el KeyStore o exportar el certificado.
     */
    private static void exportCertificateAuthority(KeyData data) throws Exception {
        String alias = data.getAlias();
        String temFile = data.getTemporalPath();
        String cerFile = data.getCertificatePath();
        logger.trace(pad("exportCertificateAuthority") + temFile + " -> " + cerFile);
        exportCertificate(loadKeyStore(temFile, data), alias, cerFile);
        printCertificate(cerFile);
    }

    /**
     * Crea un archivo TrustStore e importa el certificado público de la CA.
     *
     * @param data Datos de la CA para obtener el certificado y configurar el TrustStore.
     * @throws Exception Si falla la creación del archivo o la importación del certificado.
     */
    private static void buildTrustStore(KeyData data) throws Exception {
        String alias = data.getAlias();
        String cerFile = data.getCertificatePath();
        String keyFile = data.getFilePath();
        deleteFile(keyFile);
        logger.trace(pad("buildTrustStore") + keyFile);
        KeyStore keyStore = KeyStore.getInstance(data.getStoreType());
        keyStore.load(null, null); // KeyStore vacío
        importCertificate(keyFile, keyStore, alias, cerFile);
        try (FileOutputStream fos = new FileOutputStream(keyFile)) {
            keyStore.store(fos, data.getStorePass());
        }
        listKeyStore(keyFile, keyStore, data.getKeyPass());
    }

    /**
     * Construye un certificado personal (para cliente) firmado por la CA.
     *
     * @param data Datos del usuario o identidad personal.
     * @throws Exception Si falla la generación, firma o guardado del archivo .p12.
     */
    public static void buildSubordinateCertificate(KeyData data) throws Exception {
        logger.info(pad("certificateChain") + StringUtils.join(data.getAliases(), ", "));
        data.createDirectory();
        checkSignatureChain(data);
        if (confirmGeneration(data)) {
            buildKeyStore(data);
            buildCertificateSigningRequest(data);
            signCertificate(data);
            chainCertificates(data);
            buildFinalKeyStore(data);
            writeJsonFile(data);
        }
    }

    private static void checkSignatureChain(KeyData data) throws Exception {
        data.checkSignatureChain();
    }

    /**
     * Crea un almacén temporal con un par de claves recién generado.
     *
     * @param data Configuración para la generación de claves.
     * @throws Exception Si falla la generación o el guardado.
     */
    private static void buildKeyStore(KeyData data) throws Exception {
        String temFile = data.getTemporalPath();
        logger.trace(pad("buildKeyStore") + temFile);
        KeyStore keyStore = generateKeyPair(data);
        listKeyStore(temFile, keyStore, data.getKeyPass());
    }

    /**
     * Genera una solicitud de firma de certificado (CSR) a partir del KeyStore temporal.
     *
     * @param data Datos de la identidad.
     * @return El objeto de la solicitud PKCS10.
     * @throws Exception Si falla la extracción de claves o codificación del CSR.
     */
    private static PKCS10CertificationRequest buildCertificateSigningRequest(KeyData data) throws Exception {
        String temFile = data.getTemporalPath();
        String csrFile = data.getSigningRequestPath();
        logger.info(pad("buildCertificateSigningRequest") + temFile + " -> " + csrFile);
        PKCS10CertificationRequest csr = buildCertificateSigningRequest(data, loadKeyStore(temFile, data));
        try (FileOutputStream fos = new FileOutputStream(csrFile)) {
            fos.write(csr.getEncoded());
        }
        printCertificateSigningRequest(csrFile);
        return csr;
    }

    /**
     * Construye técnicamente el objeto CSR incorporando las extensiones del certificado original.
     *
     * @param cerData Datos de configuración.
     * @param keyStore KeyStore de donde se extrae la clave privada.
     * @return Objeto CSR estructurado.
     * @throws Exception Si falla la firma o el manejo de ASN1.
     */
    private static PKCS10CertificationRequest buildCertificateSigningRequest(KeyData cerData, KeyStore keyStore) throws Exception {
        String alias = cerData.getAlias();
        char[] password = cerData.getKeyPass();
        // 1. Recuperar llave privada y el certificado temporal del KeyStore
        PrivateKey privateKey = (PrivateKey) keyStore.getKey(alias, password);
        X509Certificate cert = (X509Certificate) keyStore.getCertificate(alias);
        X500Name subject = X500Name.getInstance(cert.getSubjectX500Principal().getEncoded());
        JcaPKCS10CertificationRequestBuilder csrBuilder = new JcaPKCS10CertificationRequestBuilder(subject, cert.getPublicKey());
        // 2. Crear un generador de extensiones para incluirlas en el CSR
        ExtensionsGenerator extGen = new ExtensionsGenerator();
        // 3. Obtener los OIDs de todas las extensiones (críticas y no críticas)
        Set<String> criticalOids = cert.getCriticalExtensionOIDs();
        Set<String> nonCriticalOids = cert.getNonCriticalExtensionOIDs();
        Set<String> allOids = new HashSet<>();
        if (criticalOids != null) {
            allOids.addAll(criticalOids);
        }
        if (nonCriticalOids != null) {
            allOids.addAll(nonCriticalOids);
        }
        // 4. Migrar cada extensión del certificado al generador del CSR
        for (String oid : allOids) {
            logger.debug("Extensión agregada al CSR: " + oid);
            byte[] extensionValue = cert.getExtensionValue(oid);
            if (extensionValue != null) {
                // El valor de la extensión está envuelto en un OCTET STRING, hay que parsearlo
                ASN1Primitive asn1Primitive = JcaX509ExtensionUtils.parseExtensionValue(extensionValue);
                boolean isCritical = (criticalOids != null && criticalOids.contains(oid));
                extGen.addExtension(new ASN1ObjectIdentifier(oid), isCritical, asn1Primitive);
            }
        }
        // 5. Añadir el bloque de extensiones como un atributo PKCS#9 'extensionRequest'
        // Esto es lo que le dice al firmante: "Por favor, pon esto en mi certificado final"
        csrBuilder.addAttribute(PKCSObjectIdentifiers.pkcs_9_at_extensionRequest, extGen.generate());
        // 6. Firmar el CSR con la llave privada del propio sujeto
        ContentSigner signer = new JcaContentSignerBuilder(cerData.getSigAlg()).setProvider("BC").build(privateKey);
        return csrBuilder.build(signer);
    }

    /**
     * Firma un CSR utilizando la clave privada de la CA.
     *
     * @param csrData Datos del sujeto que solicita la firma.
     * @return El certificado X509 firmado.
     * @throws Exception Si falla la carga de la CA o la firma del certificado.
     */
    private static X509Certificate signCertificate(KeyData csrData) throws Exception {
        String csrFile = csrData.getSigningRequestPath();
        String cerFile = csrData.getCertificatePath();
        logger.info(pad("signCertificate") + csrFile + " -> " + cerFile);
        // 1. Cargar el CSR generado previamente
        PKCS10CertificationRequest csr;
        try (FileInputStream fis = new FileInputStream(csrFile)) {
            csr = new JcaPKCS10CertificationRequest(fis.readAllBytes());
        }
        // 2. Cargar los datos de la CA (el emisor)
        KeyData caData = csrData.getIssuer();
        String caAlias = caData.getAlias();
        KeyStore keyStore = loadKeyStore(caData.getSignatoryPath(), caData);
        PrivateKey caKey = (PrivateKey) keyStore.getKey(caAlias, caData.getKeyPass());
        X509Certificate caCert = (X509Certificate) keyStore.getCertificate(caAlias);
        // 3. Preparar la identidad del Emisor y del Sujeto
        X500Name issuer = X500Name.getInstance(caCert.getSubjectX500Principal().getEncoded());
        X500Name subject = csr.getSubject();
        PublicKey subjectPublicKey = new JcaPKCS10CertificationRequest(csr.getEncoded()).getPublicKey();
        // 4. Parámetros básicos del certificado
        BigInteger serial = new BigInteger(64, new SecureRandom());
        Date notBefore = csrData.getNotBefore();
        Date notAfter = csrData.getNotAfter();
        JcaX509v3CertificateBuilder certBuilder = new JcaX509v3CertificateBuilder(
            issuer, serial, notBefore, notAfter, subject, subjectPublicKey
        );
        JcaX509ExtensionUtils extUtils = new JcaX509ExtensionUtils();
        // 5. Extensiones obligatorias del LADO DEL EMISOR
        // Vincula este certificado con la llave de la CA que lo firma
        certBuilder.addExtension(Extension.authorityKeyIdentifier, false, extUtils.createAuthorityKeyIdentifier(caCert.getPublicKey()));
        // 6. PROCESO CRÍTICO: Copiar TODAS las extensiones solicitadas en el CSR
        // Aquí es donde se recuperan BasicConstraints, KeyUsage, SAN, etc., configurados en el Builder
        Attribute[] certAttributes = csr.getAttributes(PKCSObjectIdentifiers.pkcs_9_at_extensionRequest);
        if (certAttributes != null && certAttributes.length > 0) {
            // Obtenemos el set de extensiones del atributo del CSR
            Extensions requestedExtensions = Extensions.getInstance(certAttributes[0].getAttrValues().getObjectAt(0));
            for (ASN1ObjectIdentifier oid : requestedExtensions.getExtensionOIDs()) {
                logger.debug("Extensión copiada del CSR: " + oid.getId());
                Extension ext = requestedExtensions.getExtension(oid);
                // Inyectamos la extensión tal cual viene en la solicitud
                certBuilder.addExtension(ext);
            }
        }
        // 7. Firma final con el algoritmo especificado (SHA384withRSA o similar)
        ContentSigner signer = new JcaContentSignerBuilder(csrData.getSigAlg()).setProvider("BC").build(caKey);
        X509Certificate cert = new JcaX509CertificateConverter().setProvider("BC").getCertificate(certBuilder.build(signer));
        // 8. Persistencia y log
        try (FileOutputStream fos = new FileOutputStream(cerFile)) {
            fos.write(cert.getEncoded());
        }
        String pemFile = csrData.getPemPath();
        try (PemWriter pemWriter = new PemWriter(new FileWriter(pemFile))) {
            pemWriter.writeObject(new PemObject("CERTIFICATE", cert.getEncoded()));
        }
        printCertificate(cerFile);
        return cert;
    }

    /**
     * Importa y vincula (bind) el certificado firmado por la CA junto con el certificado de la CA en el almacén de claves temporal, formando una
     * cadena de certificación completa.
     *
     * @param data Datos de la identidad.
     * @throws KeyStoreException Si no se encuentra la clave privada o falla la manipulación del keystore.
     * @throws Exception Si hay errores de lectura de archivos o algoritmos criptográficos.
     */
    private static void chainCertificates(KeyData data) throws Exception {
        String alias = data.getAlias();
        String temFile = data.getTemporalPath();
        char[] storePass = data.getStorePass();
        char[] keyPass = data.getKeyPass();
        // 1. Cargar el almacén temporal que ya contiene la clave privada
        KeyStore keyStore = KeyStore.getInstance(data.getStoreType());
        try (FileInputStream fis = new FileInputStream(temFile)) {
            keyStore.load(fis, storePass);
        }
        // 2. Recuperar la clave privada original (el "pegamento")
        // Usamos el password del almacén ya que buildKeyStore usa el mismo para la llave
        Key privateKey = keyStore.getKey(alias, keyPass);
        if (privateKey == null) {
            throw new KeyStoreException("No se encontró la clave privada para el alias: " + alias);
        }
        // 3. Leer los certificados desde los archivos .cer
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        Certificate eeCert;
        try (FileInputStream fis = new FileInputStream(data.getCertificatePath())) {
            eeCert = cf.generateCertificate(fis);
        }
        List<Certificate> certs = new ArrayList<>();
        certs.add(eeCert);
        addCert(alias, temFile, cf, data.getIssuer(), certs);
        // 4. Crear el array de la cadena (El "engrapado")
        // 5. Reemplazar la entrada temporal con la clave privada y su cadena completa
        // PRIMERO: Borramos la entrada vieja para evitar conflictos de tipos de entrada
        if (keyStore.containsAlias(alias)) {
            keyStore.deleteEntry(alias);
        }
        // SEGUNDO: Insertamos la llave con la cadena completa
        // Asegúrate de que 'chain' sea Certificate[] {userCert, caCert}
        // El orden es vital: [0] es el certificado final, [1] es el emisor (CA)
        Certificate[] chain = certs.toArray(Certificate[]::new);
        keyStore.setKeyEntry(alias, privateKey, keyPass, chain);
        // 6. Guardar los cambios en el archivo temporal
        try (FileOutputStream fos = new FileOutputStream(temFile)) {
            keyStore.store(fos, storePass);
        }
    }

    private static void addCert(String alias, String temFile, CertificateFactory cf, KeyData data, List<Certificate> certs) throws Exception {
        if (data == null) {
            return;
        }
        try (FileInputStream fis = new FileInputStream(data.getCertificatePath())) {
            certs.add(cf.generateCertificate(fis));
        }
        logger.info(pad("chainCertificates") + data.getAlias() + " ha sido encadenado a " + alias + " en " + temFile);
        addCert(alias, temFile, cf, data.getIssuer(), certs);
    }

    /**
     * Exporta la entrada de clave del almacén temporal al almacén final de la aplicación.
     *
     * @param data Datos de la identidad.
     * @throws Exception Si falla la transferencia de entradas o el guardado del archivo final.
     */
    private static void buildFinalKeyStore(KeyData data) throws Exception {
        String temFile = data.getTemporalPath();
        String finFile = data.getFilePath();
        deleteFile(finFile);
        logger.info(pad("buildFinalKeyStore") + temFile + " -> " + finFile);
        KeyStore temporal = loadKeyStore(temFile, data);
        KeyStore keyStore = KeyStore.getInstance(data.getStoreType());
        keyStore.load(null, null);
        importKeyStoreEntry(temporal, data.getKeyPass(), data.getAlias(), keyStore);
        try (FileOutputStream fos = new FileOutputStream(finFile)) {
            keyStore.store(fos, data.getStorePass());
        }
        listKeyStore(finFile, keyStore, data.getKeyPass());
        deleteFile(temFile);
        deleteFile(log(temFile));
    }

    private static void writeJsonFile(KeyData data) throws Exception {
        String jsonFile = data.getJsonPath();
        logger.trace(pad("writeJsonFile") + jsonFile);
        String jsonString = data.toJson();
        Files.writeString(Path.of(jsonFile), jsonString);
    }

    private static boolean confirmGeneration(KeyData data) throws Exception {
        KeyData.Disposition disposition;
        String keyFile = data.getFilePath();
        File f = new File(keyFile);
        if (f.exists()) {
            KeyData issuer = data.getIssuer();
            KeyData.Disposition issuerDisposition = issuer == null ? KeyData.Disposition.UNSET : issuer.getDisposition();
            if (issuerDisposition != KeyData.Disposition.UNSET) {
                disposition = issuerDisposition;
                logger.trace(pad(disposition + " file") + keyFile);
            } else if (confirmGeneration(keyFile) == JOptionPane.YES_OPTION) {
                disposition = KeyData.Disposition.KEEP;
                logger.info(pad("keeping file") + keyFile);
            } else {
                disposition = KeyData.Disposition.GENERATE;
                logger.trace(pad("regenerating file") + keyFile);
            }
        } else {
            disposition = KeyData.Disposition.GENERATE;
            logger.trace(pad("generating file") + keyFile);
        }
        data.setDisposition(disposition);
        return disposition == KeyData.Disposition.GENERATE;
    }

    private static int confirmGeneration(String keyFile) {
        logger.info(pad("confirmGeneration") + keyFile);
        String title = "Confirmar regeneración";
        String message = "KeyStore " + keyFile + " ya existe.\n\n¿Desea conservarlo o regenerarlo?"
            + "\n\nADVERTENCIA: si se regenera, también se regenerarán los KeyStore que dependan, directa o indirectamente, de él.";
        Object[] options = {"Conservarlo", "Regenerarlo"};
        return JOptionPane.showOptionDialog(
            null,
            message,
            title,
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0] // el botón por defecto: Conservarlo
        );
    }

    /**
     * Genera un nuevo par de claves RSA y crea un certificado autofirmado con extensiones.
     *
     * @param data Datos técnicos (keysize, validez, extensiones, sujetos).
     * @return KeyStore con la nueva clave privada y certificado.
     * @throws Exception Si falla la generación del par de claves o el formato del certificado.
     */
    private static KeyStore generateKeyPair(KeyData data) throws Exception {
        String keyFile = data.getTemporalPath();
        deleteFile(keyFile);
        logger.info(pad("generateKeyPair") + keyFile);
        String alias = data.getAlias();
        String keyAlg = data.getKeyAlg();
        int keysize = data.getKeySize();
        char[] storepass = data.getStorePass();
        char[] keypass = data.getKeyPass();
        X500Name subject = data.getX500Name();
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance(keyAlg);
        keyGen.initialize(keysize);
        KeyPair keyPair = keyGen.generateKeyPair();
        Date notBefore = data.getNotBefore();
        Date notAfter = data.getNotAfter();
        BigInteger serial = new BigInteger(64, new SecureRandom());
        JcaX509v3CertificateBuilder certBuilder = new JcaX509v3CertificateBuilder(subject, serial, notBefore, notAfter, subject, keyPair.getPublic());
        JcaX509ExtensionUtils extUtils = new JcaX509ExtensionUtils();
        certBuilder.addExtension(Extension.subjectKeyIdentifier, false, extUtils.createSubjectKeyIdentifier(keyPair.getPublic()));
        certBuilder.addExtension(Extension.basicConstraints, true, getBasicConstraints(data));
        certBuilder.addExtension(Extension.keyUsage, true, getKeyUsage(data));
        KeyPurposeId[] purposes = getKeyPurposes(data);
        if (purposes != null) {
            certBuilder.addExtension(Extension.extendedKeyUsage, false, new ExtendedKeyUsage(purposes));
        }
        addExtensions(data, certBuilder);
        ContentSigner signer = new JcaContentSignerBuilder(data.getSigAlg()).build(keyPair.getPrivate());
        X509CertificateHolder holder = certBuilder.build(signer);
        X509Certificate cert = new JcaX509CertificateConverter().getCertificate(holder);
        KeyStore keyStore = KeyStore.getInstance(data.getStoreType());
        keyStore.load(null, null);
        keyStore.setKeyEntry(alias, keyPair.getPrivate(), keypass, new Certificate[]{cert});
        try (FileOutputStream fos = new FileOutputStream(keyFile)) {
            keyStore.store(fos, storepass);
        }
        return keyStore;
    }

    private static BasicConstraints getBasicConstraints(KeyData data) {
        KeyType keyType = data.getType();
        return new BasicConstraints(keyType != KeyType.EEC);
    }

    private static KeyUsage getKeyUsage(KeyData data) {
        KeyType keyType = data.getType();
        KeySubtype keySubtype = data.getSubtype();
        return switch (keyType) {
            case EEC ->
                keySubtype == KeySubtype.APPLICATION || keySubtype == KeySubtype.PERSONAL
                ? new KeyUsage(KeyUsage.digitalSignature | KeyUsage.keyEncipherment | KeyUsage.nonRepudiation)
                : new KeyUsage(KeyUsage.digitalSignature | KeyUsage.keyEncipherment);
            default ->
                new KeyUsage(KeyUsage.keyCertSign | KeyUsage.cRLSign);
        };
    }

    private static final KeyPurposeId pdfSigning = KeyPurposeId.getInstance(new ASN1ObjectIdentifier("1.2.840.113583.1.1.5"));

    private static KeyPurposeId[] getKeyPurposes(KeyData data) {
        List<KeyPurposeId> purposes = new ArrayList<>();
        KeyType keyType = data.getType();
        switch (keyType) {
            case EEC -> {
                KeySubtype keySubtype = data.getSubtype();
                switch (keySubtype) {
                    case null -> {
                    }
                    case APPLICATION -> {
                        purposes.add(KeyPurposeId.id_kp_emailProtection);
                        purposes.add(pdfSigning);
                    }
                    case DEVICE -> {
                        purposes.add(KeyPurposeId.id_kp_clientAuth);
                    }
                    case PERSONAL -> {
                        purposes.add(KeyPurposeId.id_kp_clientAuth);
                        purposes.add(KeyPurposeId.id_kp_emailProtection);
                        purposes.add(pdfSigning);
                    }
                    case SERVER -> {
                        purposes.add(KeyPurposeId.id_kp_clientAuth);
                        purposes.add(KeyPurposeId.id_kp_serverAuth);
                    }
                }
            }
        }
        return purposes.isEmpty() ? null : purposes.toArray(KeyPurposeId[]::new);
    }

    private static void addExtensions(KeyData data, JcaX509v3CertificateBuilder certBuilder) throws Exception {
        List<String> extensions = data.getExtensions();
        if (extensions.isEmpty()) {
            return;
        }
        String low, san, type, value;
        String[] entries, kvp;
        GeneralName[] names;
        for (String ext : extensions) {
            low = ext.toLowerCase();
            if (StringUtils.startsWith(low, "san=")) {
                san = ext.substring(4);
                entries = san.split(",");
                names = new GeneralName[entries.length];
                for (int i = 0; i < entries.length; i++) {
                    kvp = entries[i].split(":");
                    type = kvp[0].trim().toLowerCase();
                    value = kvp[1].trim();
                    switch (type) {
                        case "dns" ->
                            names[i] = new GeneralName(GeneralName.dNSName, value);
                        case "ip" ->
                            names[i] = new GeneralName(GeneralName.iPAddress, value);
                    }
                }
                certBuilder.addExtension(Extension.subjectAlternativeName, false, new GeneralNames(names));
            }
        }
    }

    /**
     * Carga un KeyStore desde una ruta física.
     *
     * @param data Datos para el tipo de almacén y contraseñas.
     * @return KeyStore cargado (vacío si el archivo no existe).
     * @throws Exception Si falla la carga.
     */
    private static KeyStore loadKeyStore(String keyFile, KeyData data) throws Exception {
        KeyStore keyStore = KeyStore.getInstance(data.getStoreType());
        File file = new File(keyFile);
        if (file.exists()) {
            logger.trace(pad("loadKeyStore") + keyFile);
            try (FileInputStream fis = new FileInputStream(file)) {
                keyStore.load(fis, data.getStorePass());
            }
        } else {
            logger.info(pad("loadKeyStore") + keyFile + " NO EXISTE ");
            keyStore.load(null, null); // KeyStore vacío
        }
        return keyStore;
    }

    /**
     * Exporta el certificado público de un alias a un archivo físico.
     *
     * @param keyStore Almacén de origen.
     * @param alias Alias del certificado.
     * @param outputFile Ruta de destino.
     * @throws Exception Si falla la exportación binaria.
     */
    private static void exportCertificate(KeyStore keyStore, String alias, String outputFile) throws Exception {
        logger.info(pad("exportCertificate") + outputFile);
        Certificate cert = keyStore.getCertificate(alias);
        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            fos.write(cert.getEncoded());
        }
    }

    /**
     * Importa un certificado físico en un almacén bajo el alias indicado.
     *
     * @param keyFile Nombre del archivo del KeyStore (para log).
     * @param keyStore Objeto KeyStore donde importar.
     * @param alias Alias destino.
     * @param cerFile Ruta al archivo .cer de origen.
     * @throws Exception Si el certificado es inválido o falla la importación.
     */
    private static void importCertificate(String keyFile, KeyStore keyStore, String alias, String cerFile) throws Exception {
        logger.info(pad("importCertificate") + keyFile + " <- " + cerFile);
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        try (FileInputStream fis = new FileInputStream(cerFile)) {
            Certificate cert = cf.generateCertificate(fis);
            logger.info(pad("setCertificateEntry") + alias);
            keyStore.setCertificateEntry(alias, cert);
        }
    }

    /**
     * Importa una entrada completa (Clave privada y cadena) desde un KeyStore a otro.
     *
     * @param temporal KeyStore de origen.
     * @param srcKeyPass Contraseña de la clave de origen.
     * @param alias Alias de la entrada.
     * @param keyStore KeyStore de destino.
     * @throws Exception Si falla el acceso a la clave o la inserción en el destino.
     */
    private static void importKeyStoreEntry(KeyStore temporal, char[] srcKeyPass, String alias, KeyStore keyStore) throws Exception {
        logger.info(pad("importKeyStoreEntry") + alias);
        Key key = temporal.getKey(alias, srcKeyPass);
        Certificate[] chain = temporal.getCertificateChain(alias);
        keyStore.setKeyEntry(alias, key, srcKeyPass, chain);
    }

    /**
     * Genera un log descriptivo del contenido del KeyStore y valida el acceso a las entradas.
     *
     * @param keyFile Nombre del archivo físico.
     * @param keyStore Objeto KeyStore a listar.
     * @param keyPass Contraseña para probar el acceso a las claves.
     * @throws Exception Si falla la escritura del archivo de log.
     */
    private static void listKeyStore(String keyFile, KeyStore keyStore, char[] keyPass) throws Exception {
        String log = log(keyFile);
        logger.trace(pad("listKeyStore") + log);
        int size = keyStore.size();
        String hyphens = "-".repeat(150);
        File logFile = new File(log);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile))) {
            writer.write("Logger: " + logger.getName());
            writer.newLine();
            writer.write("Source: " + keyFile);
            writer.newLine();
            writer.newLine();
            writer.write("Keystore type: " + keyStore.getType());
            writer.newLine();
            writer.write("Keystore provider: " + keyStore.getProvider().getName());
            writer.newLine();
            writer.write("Keystore contains: " + size + " " + (size == 1 ? "entry" : "entries"));
            writer.newLine();
            writer.newLine();
            Enumeration<String> aliases = keyStore.aliases();
            while (aliases.hasMoreElements()) {
                String alias = aliases.nextElement();
                writer.write("Alias: " + alias);
                writer.newLine();
                String entryType = keyStore.isKeyEntry(alias) ? "PrivateKeyEntry" : keyStore.isCertificateEntry(alias) ? "TrustedCertEntry" : "UnknownEntry";
                writer.write("Entry type: " + entryType);
                writer.newLine();
                if (validKeyPass(keyStore, keyPass, alias)) {
                    Certificate[] chain = keyStore.getCertificateChain(alias);
                    if (chain == null) {
                        writer.write("Entry contains: 1 certificate");
                        writer.newLine();
                        writer.newLine();
                        Certificate cert = keyStore.getCertificate(alias);
                        if (cert instanceof X509Certificate x509) {
                            writer.write(toString(x509));
                            writer.newLine();
                        }
                    } else {
                        int i = 0;
                        int n = chain.length;
                        writer.write("Entry contains: " + n + " " + (n == 1 ? "certificate" : "certificates"));
                        writer.newLine();
                        for (Certificate c : chain) {
                            if (c instanceof X509Certificate x509) {
                                writeCertificateChain(writer, x509, 2, i++);
                            }
                        }
                        writer.newLine();
                        i = 0;
                        for (Certificate c : chain) {
                            if (c instanceof X509Certificate x509) {
                                writer.write(hyphens);
                                writer.newLine();
                                writer.write("Certificate[" + i++ + "]");
                                writer.newLine();
                                writer.write(hyphens);
                                writer.newLine();
                                writer.write(toString(x509));
                                writer.newLine();
                            }
                        }
                    }
                }
            }
            writer.newLine();
            writer.write("*** END OF FILE ***");
            writer.newLine();
            writer.flush();
        }
    }

    /**
     * Valida si el acceso a una clave es correcto basándose en el tipo de entrada.
     *
     * @param keyStore KeyStore a validar.
     * @param keyPass Contraseña de la clave.
     * @param alias Alias de la entrada.
     * @return true si es accesible (o si es certificado de confianza); false si falla.
     */
    private static boolean validKeyPass(KeyStore keyStore, char[] keyPass, String alias) {
        boolean success = false;
        Level level = Level.DEBUG;
        String message;
        try {
            if (keyStore.isKeyEntry(alias)) {
                // Es una entrada de clave (Identidad)
                Key key = keyStore.getKey(alias, keyPass);
                if (key != null) {
                    message = "Private Key accessible";
                    success = true;
                } else {
                    message = "Entry is KeyEntry but key is null";
                    level = Level.ERROR;
                }
            } else if (keyStore.isCertificateEntry(alias)) {
                // Es una entrada de certificado de confianza (Trust)
                message = "Password not needed for Trusted Certificates";
                success = true;
            } else {
                message = "Unexpected entry type";
                level = Level.WARN;
            }
        } catch (UnrecoverableKeyException e) {
            message = "Incorrect password for this key";
            level = Level.ERROR;
        } catch (KeyStoreException | NoSuchAlgorithmException e) {
            message = e.getMessage();
            level = Level.FATAL;
        }
        // Imprimir el mensaje con el formato que ya usas
        String outcome = success ? "SUCCESS" : "FAILED";
        logger.log(level, pad("KeyPass Validation: " + outcome) + alias + " -> " + message);
        return success;
    }

    private static void writeCertificateChain(BufferedWriter writer, X509Certificate x509, int tab, int i) throws Exception {
        writer.write(" ".repeat(tab) + "[" + i + "] " + distinguishedName(x509));
        writer.newLine();
        tab += 4;
        String ski = keyIdentifier(x509, "2.5.29.14");
        if (ski != null) {
            writer.write(" ".repeat(tab) + "SKI=" + ski);
            writer.newLine();
        }
        String aki = keyIdentifier(x509, "2.5.29.35");
        if (aki != null) {
            writer.write(" ".repeat(tab) + "AKI=" + aki);
            writer.newLine();
        }
    }

    private static String distinguishedName(X509Certificate x509) throws Exception {
        String rfc1779DN = x509.getSubjectX500Principal().getName(X500Principal.RFC1779);
        if (rfc1779DN == null) {
            return null;
        }
        String[] parts = rfc1779DN.split(", ");
        List<String> rdns = new ArrayList<>();
        for (String part : parts) {
            if (part.contains("=")) {
                String[] kv = part.split("=", 2);
                String key = kv[0].trim();
                String value = kv[1].trim();
                String label;
                if (key.startsWith("OID.")) {
                    RDN rdn = RDN.get(key.substring(4));
                    label = rdn == null ? key : rdn.getKeyword();
                    /*
                    if (label.startsWith("OID.")) {
                        label += "(" + rdn.name().replace("_", "") + ")";
                    }
                    /**/
                } else {
                    label = key;
                }
                rdns.add(label + "=" + value);
            } else {
                rdns.add(part);
            }
        }
        return StringUtils.join(rdns, ", ");
    }

    private static String keyIdentifier(X509Certificate x509, String oid) throws Exception {
        byte[] value = x509.getExtensionValue(oid);
        if (value == null) {
            return null;
        }
        // Buscamos el inicio de la data real (el Key Identifier)
        // El ID real suele ser un hash de 20 bytes (40 caracteres hex)
        int offset = 0;
        // Saltamos los tags de secuencia y octet string hasta encontrar el inicio del hash
        // Típicamente: SKI empieza con 04 14... y AKI con 30 16 80 14...
        for (int i = 0; i < value.length - 1; i++) {
            int tag = value[i] & 0xFF;
            int len = value[i + 1] & 0xFF;
            if ((tag == 0x04 || tag == 0x80) && len == 20) {
                offset = i + 2;
                break;
            }
        }
        String kid = "";
        for (int j = offset; j < value.length; j++) {
            int b = value[j] & 0xFF;
            kid += (b < 16 ? "0" : "") + Integer.toHexString(b).toUpperCase();
        }
        return StringUtils.trimToNull(kid);
    }

    /**
     * Genera un volcado legible de un certificado X509 en un archivo log.
     *
     * @param cerFile Ruta al archivo .cer.
     * @throws Exception Si falla la lectura o interpretación del certificado.
     */
    private static void printCertificate(String cerFile) throws Exception {
        String log = log(cerFile);
        logger.trace(pad("printCertificate") + log);
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        Certificate cert;
        try (FileInputStream fis = new FileInputStream(cerFile)) {
            cert = cf.generateCertificate(fis);
        }
        File logFile = new File(log);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile))) {
            writer.write("Logger: " + logger.getName());
            writer.newLine();
            writer.write("Source: " + cerFile);
            writer.newLine();
            writer.newLine();
            writer.write("Certificate type: " + cert.getType());
            writer.newLine();
            writer.newLine();
            if (cert instanceof X509Certificate x509) {
                writer.write(toString(x509));
                writer.newLine();
            }
            writer.newLine();
            writer.write("*** END OF FILE ***");
            writer.newLine();
            writer.flush();
        }
    }

    /**
     * Convierte un certificado X509 en una representación de texto optimizada para logs de auditoría.
     * <p>
     * A diferencia del método {@code toString()} nativo, esta implementación realiza una limpieza quirúrgica para mejorar la legibilidad y reducir el
     * ruido visual:
     * <ul>
     * <li><b>Ocultación de Modulus:</b> Sustituye el valor decimal infinito del módulo RSA por un marcador descriptivo.</li>
     * <li><b>Omitir Firma:</b> Elimina el volcado hexadecimal de la firma al final del certificado para ahorrar espacio.</li>
     * <li><b>Compactación Estructural:</b> Elimina saltos de línea innecesarios entre corchetes consecutivos (e.g., {@code [[} o {@code ]]]}),
     * haciendo que los bloques de extensiones y metadatos sean más densos.</li>
     * </ul>
     *
     * @param x509 El certificado X509 que se desea procesar.
     * @return Una cadena de texto formateada, libre de datos criptográficos redundantes y con estructura compacta.
     */
    private static String toString(X509Certificate x509) {
        return x509.toString()
            .replaceAll("(?m)^\\s+modulus:.*\\r?\\n?", "  modulus: <hidden>\n")
            .replaceAll("(?s)Signature:.*\\z", "Signature: <hidden>")
            .replaceAll("([\\[])\\s*\\r?\\n\\s*(?=[\\[])", "$1")
            .replaceAll("([\\]])\\s*\\r?\\n\\s*(?=[\\]])", "$1");
    }

    /**
     * Analiza una solicitud de firma (CSR) y genera un log con sus atributos y extensiones.
     *
     * @param csrFile Ruta al archivo .csr.
     * @throws Exception Si falla el parseo de ASN1 o la lectura del archivo.
     */
    private static void printCertificateSigningRequest(String csrFile) throws Exception {
        PKCS10CertificationRequest csr;
        try (FileInputStream fis = new FileInputStream(csrFile)) {
            csr = new JcaPKCS10CertificationRequest(fis.readAllBytes());
        }
        String logPath = log(csrFile);
        logger.trace(pad("printCertificateSigningRequest") + logPath);
        File logFile = new File(logPath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile))) {
            writer.write("Logger: " + logger.getName());
            writer.newLine();
            writer.write("Source: " + csrFile);
            writer.newLine();
            writer.newLine();
            writer.write("Subject: " + csr.getSubject());
            writer.newLine();
            PublicKey pubKey = new JcaPEMKeyConverter().getPublicKey(csr.getSubjectPublicKeyInfo());
            writer.write("Public Key Algorithm: " + pubKey.getAlgorithm());
            writer.newLine();
            writer.write("Public Key Format: " + pubKey.getFormat());
            writer.newLine();
            int keySize = (pubKey instanceof RSAKey rsa) ? rsa.getModulus().bitLength() : (pubKey instanceof ECKey ec) ? ec.getParams().getOrder().bitLength() : -1;
            writer.write("Public Key Size: " + keySize + " bits");
            writer.newLine();
            writer.write("Signature Algorithm OID: " + csr.getSignatureAlgorithm().getAlgorithm());
            writer.newLine();
            boolean sigValid = false;
            try {
                sigValid = csr.isSignatureValid(new JcaContentVerifierProviderBuilder().build(pubKey));
            } catch (OperatorCreationException | PKCSException ignored) {
            }
            writer.write("Signature Valid: " + sigValid);
            writer.newLine();
            writer.newLine();
            writer.write("Attributes:");
            writer.newLine();
            boolean hasAttrs = false;
            var attrs = csr.getAttributes();
            if (attrs != null) {
                for (var attr : attrs) {
                    var oid = attr.getAttrType();
                    if (oid.equals(PKCSObjectIdentifiers.pkcs_9_at_extensionRequest)) {
                        continue;
                    }
                    hasAttrs = true;
                    if (oid.equals(PKCSObjectIdentifiers.pkcs_9_at_challengePassword)) {
                        writer.write("\tType: Challenge Password (PKCS#9)");
                        writer.newLine();
                        writer.write("\t\tValue: [PROTECTED]");
                    } else {
                        writer.write("\tType OID: " + oid);
                        writer.newLine();
                        var values = attr.getAttrValues();
                        for (int i = 0; i < values.size(); i++) {
                            writer.write("\t\tValue[" + i + "]: " + values.getObjectAt(i));
                        }
                    }
                    writer.newLine();
                }
            }
            if (!hasAttrs) {
                writer.write("\t<none>");
                writer.newLine();
            }
            writer.newLine();
            writer.write("Requested Extensions:");
            writer.newLine();
            Extensions extensions = csr.getRequestedExtensions();
            if (extensions != null) {
                for (var extId : extensions.getExtensionOIDs()) {
                    Extension ext = extensions.getExtension(extId);
                    writer.write("\tExtension OID: " + extId + (ext.isCritical() ? " (Critical)" : ""));
                    writer.newLine();
                    var parsedValue = ext.getParsedValue();
                    if (extId.equals(Extension.subjectAlternativeName)) {
                        for (GeneralName name : GeneralNames.getInstance(parsedValue).getNames()) {
                            writer.write("\t\tSAN: " + name);
                            writer.newLine();
                        }
                    } else if (extId.equals(Extension.keyUsage)) {
                        writer.write("\t\tKeyUsage: " + KeyUsage.getInstance(parsedValue));
                        writer.newLine();
                    } else if (extId.equals(Extension.extendedKeyUsage)) {
                        for (var usage : ExtendedKeyUsage.getInstance(parsedValue).getUsages()) {
                            writer.write("\t\tEKU: " + usage);
                            writer.newLine();
                        }
                    } else if (extId.equals(Extension.basicConstraints)) {
                        writer.write("\t\tBasicConstraints CA: " + BasicConstraints.getInstance(parsedValue).isCA());
                        writer.newLine();
                    } else {
                        writer.write("\t\tRaw value: " + parsedValue);
                        writer.newLine();
                    }
                }
            } else {
                writer.write("\t<none>");
                writer.newLine();
            }
            writer.newLine();
            writer.write("*** END OF REPORT ***");
            writer.newLine();
            writer.flush();
        }
    }

    /**
     * Elimina un archivo físico.
     *
     * @param pathname Ruta completa al archivo.
     */
    private static void deleteFile(String pathname) {
        File file = new File(pathname);
        if (file.exists()) {
            logger.trace(pad("deleteFile") + pathname);
            file.delete();
        } else {
            logger.trace(pad("deleteFile") + pathname + " did not exist");
        }
    }

    /**
     * Genera un relleno visual para alinear los logs.
     *
     * @param label Texto de la etiqueta.
     * @return Texto formateado con puntos y ancho de 30 caracteres.
     */
    private static String pad(String label) {
        return StringUtils.rightPad(label, 30, '.') + ": ";
    }

    private static String log(String path) {
        return path + ".log";
    }

}
