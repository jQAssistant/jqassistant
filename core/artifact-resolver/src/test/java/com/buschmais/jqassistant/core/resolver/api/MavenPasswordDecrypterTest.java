package com.buschmais.jqassistant.core.resolver.api;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import org.codehaus.plexus.components.secdispatcher.MasterSource;
import org.codehaus.plexus.components.secdispatcher.SecDispatcherException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.mockito.Mockito.*;

class MavenPasswordDecrypterTest {

    private static final String MAVEN3_PASSWORD = "{ZOTFNolwAQIHGx5s1+DNoHKeqEZY2wKE1dKF1CB/C3A=}";

    /**
     * Created using <code>mvnenc encrypt</code> of Maven 4.0.0-rc-7.
     */
    private static final String MAVEN4_PASSWORD = "{[name=master,cipher=AES/GCM/NoPadding,version=4.2]gUQBs062lnkXyaFi8AvWd1iBWcdIyg4to9cZMszTUwEJxEz9+Idz0fxcqpzxR7O2vqVCxUCr3rhF60OCQg==}";

    private static final String MAVEN4_MASTER_PASSWORD = "jqa-master-password-4";

    private static final File SETTINGS_SECURITY = new File(MavenPasswordDecrypterTest.class.getResource("/userhome-encrypted/.m2/settings-security.xml")
        .getFile());

    @TempDir
    private Path directory;

    private File settingsSecurity4;

    @BeforeEach
    void setUp() {
        settingsSecurity4 = directory.resolve("settings-security4.xml")
            .toFile();
    }

    @Test
    void maven3() {
        assertThat(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4).decrypt(MAVEN3_PASSWORD)).isEqualTo("repo-top-secret");
    }

    @Test
    void maven3WithDescription() {
        assertThat(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4).decrypt("changed in 2026 " + MAVEN3_PASSWORD)).isEqualTo(
            "repo-top-secret");
    }

    @Test
    void maven3Relocation() throws IOException {
        File relocating = write("relocating.xml", "<settingsSecurity><relocation>" + SETTINGS_SECURITY.getAbsolutePath() + "</relocation></settingsSecurity>");

        assertThat(new MavenPasswordDecrypter(relocating, settingsSecurity4).decrypt(MAVEN3_PASSWORD)).isEqualTo("repo-top-secret");
    }

    @Test
    void maven3RelocationByUrl() throws IOException {
        File relocating = write("relocating.xml", "<settingsSecurity><relocation>file://" + SETTINGS_SECURITY.toURI()
            .getPath() + "</relocation></settingsSecurity>");

        assertThat(new MavenPasswordDecrypter(relocating, settingsSecurity4).decrypt(MAVEN3_PASSWORD)).isEqualTo("repo-top-secret");
    }

    @Test
    void maven3CyclicRelocation() throws IOException {
        File relocating = directory.resolve("relocating.xml")
            .toFile();
        write("relocating.xml", "<settingsSecurity><relocation>" + relocating.getPath() + "</relocation></settingsSecurity>");

        assertFailure(new MavenPasswordDecrypter(relocating, settingsSecurity4), MAVEN3_PASSWORD, "cyclic relocation");
    }

    @Test
    void maven3MissingSettingsSecurity() {
        File missing = directory.resolve("missing.xml")
            .toFile();

        assertFailure(new MavenPasswordDecrypter(missing, settingsSecurity4), MAVEN3_PASSWORD, missing.getPath());
    }

    @Test
    void maven3WithoutMaster() throws IOException {
        File empty = write("empty.xml", "<settingsSecurity/>");

        assertFailure(new MavenPasswordDecrypter(empty, settingsSecurity4), MAVEN3_PASSWORD, "does not contain a master password");
    }

    @Test
    void maven3InvalidValue() {
        assertFailure(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4), "{secret}", "cannot be decrypted");
    }

    @Test
    void maven4() throws IOException {
        File master = write("master.txt", MAVEN4_MASTER_PASSWORD);
        writeSettingsSecurity4("file:" + master.getAbsolutePath());

        assertThat(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4).decrypt(MAVEN4_PASSWORD)).isEqualTo("repo-top-secret-4");
    }

    @Test
    void maven4WrongMasterPassword() throws IOException {
        File master = write("master.txt", "wrong");
        writeSettingsSecurity4("file:" + master.getAbsolutePath());

        assertThatExceptionOfType(SecDispatcherException.class).isThrownBy(
            () -> new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4).decrypt(MAVEN4_PASSWORD));
    }

    @Test
    void maven4MissingSettingsSecurity() {
        assertFailure(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4), MAVEN4_PASSWORD, "'" + settingsSecurity4 + "' does not exist");
    }

    @Test
    void maven4InvalidSettingsSecurity() throws IOException {
        write("settings-security4.xml", "invalid");

        assertFailure(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4), MAVEN4_PASSWORD, "Cannot read '" + settingsSecurity4 + "'");
    }

    @Test
    void maven4SettingsSecurityIsDirectory() {
        assertFailure(new MavenPasswordDecrypter(SETTINGS_SECURITY, directory.toFile()), MAVEN4_PASSWORD, "is a directory");
    }

    @Test
    void maven4MissingMasterPassword() throws IOException {
        writeSettingsSecurity4("system-property:jqassistant.test.undefined");

        assertFailure(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4), MAVEN4_PASSWORD, "jqassistant.test.undefined");
    }

    @Test
    void maven4MasterPasswordIsRequestedOnce() throws IOException {
        writeSettingsSecurity4("test:master");
        MasterSource masterSource = mock(MasterSource.class);
        doReturn(MAVEN4_MASTER_PASSWORD).when(masterSource)
            .handle("test:master");
        MavenPasswordDecrypter decrypter = new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4, Map.of("test", masterSource));

        assertThat(decrypter.decrypt(MAVEN4_PASSWORD)).isEqualTo("repo-top-secret-4");
        assertThat(decrypter.decrypt(MAVEN4_PASSWORD)).isEqualTo("repo-top-secret-4");

        verify(masterSource, times(1)).handle("test:master");
    }

    @Test
    void maven4FailingMasterSourceIsRequestedOnce() throws IOException {
        writeSettingsSecurity4("test:master");
        MasterSource masterSource = mock(MasterSource.class);
        doThrow(new SecDispatcherException("canceled")).when(masterSource)
            .handle("test:master");
        MavenPasswordDecrypter decrypter = new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4, Map.of("test", masterSource));

        assertFailure(decrypter, MAVEN4_PASSWORD, "canceled");
        assertFailure(decrypter, MAVEN4_PASSWORD, "canceled");

        verify(masterSource, times(1)).handle("test:master");
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = { "", "secret", "{secret", "secret}" })
    void plainText(String value) {
        assertThat(new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4).decrypt(value)).isEqualTo(value);
    }

    @ParameterizedTest
    @ValueSource(strings = { "a{b[secret]c}", "{[]secret}", "{[secret]a}" })
    void malformedAttributes(String value) {
        assertThatExceptionOfType(SecDispatcherException.class).isThrownBy(
                () -> new MavenPasswordDecrypter(SETTINGS_SECURITY, settingsSecurity4).decrypt(value))
            .withMessageContaining("malformed")
            .withMessageNotContaining("secret")
            .withNoCause();
    }

    private static void assertFailure(MavenPasswordDecrypter decrypter, String value, String expectedMessage) {
        assertThatExceptionOfType(SecDispatcherException.class).isThrownBy(() -> decrypter.decrypt(value))
            .withMessageContaining(expectedMessage);
    }

    private void writeSettingsSecurity4(String source) throws IOException {
        write("settings-security4.xml", "<settingsSecurity><configurations><configuration><name>master</name><properties>" //
            + "<property><name>source</name><value>" + source + "</value></property>" //
            + "<property><name>cipher</name><value>AES/GCM/NoPadding</value></property>" //
            + "</properties></configuration></configurations></settingsSecurity>");
    }

    private File write(String name, String content) throws IOException {
        return Files.writeString(directory.resolve(name), content)
            .toFile();
    }
}
