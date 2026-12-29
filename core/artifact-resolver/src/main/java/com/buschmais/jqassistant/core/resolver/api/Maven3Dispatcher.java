package com.buschmais.jqassistant.core.resolver.api;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import lombok.RequiredArgsConstructor;
import org.codehaus.plexus.components.secdispatcher.Dispatcher;
import org.codehaus.plexus.components.secdispatcher.SecDispatcher;
import org.codehaus.plexus.components.secdispatcher.SecDispatcherException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 * {@link Dispatcher} for decrypting Maven 3 passwords (see <a href="https://maven.apache.org/guides/mini/guide-encryption.html">Password Encryption</a>).
 * <p>
 * The <code>LegacyDispatcher</code> provided by <code>plexus-sec-dispatcher</code> is not used as the location of the settings security file can only be
 * changed by a system property and relocations are not supported.
 */
@RequiredArgsConstructor
class Maven3Dispatcher implements Dispatcher {

    /**
     * The fixed passphrase used by Maven 3 for encrypting the master password.
     */
    private static final String MASTER_PASSWORD_PASSPHRASE = "settings.security";

    private static final int SALT_SIZE = 8;

    private static final int KEY_SIZE = 16;

    private final File settingsSecurityFile;

    @Override
    public String decrypt(String value, Map<String, String> attributes, Map<String, String> config) {
        String masterPassword = getMasterPassword();
        try {
            return decrypt(value, masterPassword);
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            throw new SecDispatcherException("The value cannot be decrypted using the master password from '" + settingsSecurityFile + "'", e);
        }
    }

    @Override
    public EncryptPayload encrypt(String value, Map<String, String> attributes, Map<String, String> config) {
        throw new UnsupportedOperationException("Encryption is not supported.");
    }

    @Override
    public SecDispatcher.ValidationResponse validateConfiguration(Map<String, String> config) {
        throw new UnsupportedOperationException("Validation is not supported.");
    }

    private String getMasterPassword() {
        String master = readMaster();
        int start = master.indexOf('{');
        int end = master.indexOf('}', start + 1);
        String encrypted = start >= 0 && end > start ? master.substring(start + 1, end) : master;
        try {
            return decrypt(encrypted, MASTER_PASSWORD_PASSPHRASE);
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            throw new SecDispatcherException("Cannot decrypt master password from '" + settingsSecurityFile + "'", e);
        }
    }

    /**
     * Read the encrypted master password, follows relocations.
     *
     * @return The encrypted master password.
     */
    private String readMaster() {
        Set<String> visitedLocations = new HashSet<>();
        String location = settingsSecurityFile.getPath();
        while (visitedLocations.add(location)) {
            Element settingsSecurity = readSettingsSecurity(location);
            String relocation = getValue(settingsSecurity, "relocation");
            if (relocation == null) {
                String master = getValue(settingsSecurity, "master");
                if (master == null) {
                    throw new SecDispatcherException("Maven 3 settings security file '" + location + "' does not contain a master password.");
                }
                return master;
            }
            location = relocation;
        }
        throw new SecDispatcherException("Maven 3 settings security file '" + settingsSecurityFile + "' contains a cyclic relocation.");
    }

    private static Element readSettingsSecurity(String location) {
        try (InputStream inputStream = location.contains("://") ? new URL(location).openStream() : new FileInputStream(location)) {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            return factory.newDocumentBuilder()
                .parse(inputStream)
                .getDocumentElement();
        } catch (IOException | SAXException | ParserConfigurationException e) {
            throw new SecDispatcherException("Cannot read Maven 3 settings security file '" + location + "'", e);
        }
    }

    private static String getValue(Element settingsSecurity, String name) {
        NodeList elements = settingsSecurity.getElementsByTagName(name);
        if (elements.getLength() == 0) {
            return null;
        }
        String value = elements.item(0)
            .getTextContent()
            .trim();
        return value.isEmpty() ? null : value;
    }

    /**
     * Decrypts a value that has been encrypted by Maven 3.
     * <p>
     * The decoded value consists of the salt (8 bytes), the length of the padding (1 byte), the encrypted text and the padding.
     */
    private static String decrypt(String value, String password) throws GeneralSecurityException {
        byte[] bytes = Base64.getDecoder()
            .decode(value);
        int offset = SALT_SIZE + 1;
        int length = bytes.length < offset ? -1 : bytes.length - offset - bytes[SALT_SIZE];
        if (length < 0 || length > bytes.length - offset) {
            throw new IllegalArgumentException("Invalid length of encrypted value.");
        }
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        digest.update(password.getBytes(StandardCharsets.UTF_8));
        digest.update(bytes, 0, SALT_SIZE);
        byte[] keyAndIv = digest.digest();
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(Arrays.copyOf(keyAndIv, KEY_SIZE), "AES"),
            new IvParameterSpec(keyAndIv, KEY_SIZE, KEY_SIZE));
        return new String(cipher.doFinal(bytes, offset, length), StandardCharsets.UTF_8);
    }
}
