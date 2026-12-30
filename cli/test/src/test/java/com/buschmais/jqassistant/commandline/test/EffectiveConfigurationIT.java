package com.buschmais.jqassistant.commandline.test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.io.TempDir;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies command line listing of effective config.
 */
class EffectiveConfigurationIT extends AbstractCLIIT {

    @DistributionTest
    void effectiveConfiguration() {
        String[] args = new String[] { "effective-configuration", "-D", "jqassistant.scan.continue-on-error=true"};
        ExecutionResult executionResult = execute(args);
        assertThat(executionResult.getExitCode()).isZero();
        List<String> console = executionResult.getErrorConsole();
        assertThat(console).anyMatch(item -> item.contains("    continue-on-error: true"));
    }

    @DistributionTest
    void userProfile() {
        String[] args = new String[] { "effective-configuration", "-D", "%user-profile.jqassistant.scan.continue-on-error=true", "-P", "user-profile"};
        ExecutionResult executionResult = execute(args);
        assertThat(executionResult.getExitCode()).isZero();
        List<String> console = executionResult.getErrorConsole();
        assertThat(console).anyMatch(item -> item.contains("    continue-on-error: true"));
    }

    @DistributionTest
    void mavenSettingsSecurity() {
        File mavenSettings = new File(EffectiveConfigurationIT.class.getResource("/userhome/encrypted-maven-settings.xml")
            .getFile());
        File mavenSettingsSecurity = new File(EffectiveConfigurationIT.class.getResource("/userhome/custom-maven-settings-security.xml")
            .getFile());
        String[] args = new String[] { "effective-configuration", "-mavenSettings", mavenSettings.getAbsolutePath(), "-mavenSettingsSecurity",
            mavenSettingsSecurity.getAbsolutePath() };
        ExecutionResult executionResult = execute(args);
        assertThat(executionResult.getExitCode()).isZero();
        List<String> console = executionResult.getErrorConsole();
        assertThat(console).anyMatch(item -> item.contains("password: mirror-top-secret"));
    }

    @DistributionTest
    void mavenSettingsSecurity4(@TempDir Path directory) throws IOException {
        File mavenSettings = new File(EffectiveConfigurationIT.class.getResource("/userhome/encrypted-maven4-settings.xml")
            .getFile());
        Path master = Files.writeString(directory.resolve("master.txt"), "jqa-master-password-4");
        Path mavenSettingsSecurity4 = Files.writeString(directory.resolve("custom-maven-settings-security4.xml"),
            "<settingsSecurity><configurations><configuration><name>master</name><properties><property><name>source</name><value>file:"
                + master.toAbsolutePath() + "</value></property></properties></configuration></configurations></settingsSecurity>");
        String[] args = new String[] { "effective-configuration", "-mavenSettings", mavenSettings.getAbsolutePath(), "-mavenSettingsSecurity4",
            mavenSettingsSecurity4.toString() };
        ExecutionResult executionResult = execute(args);
        assertThat(executionResult.getExitCode()).isZero();
        List<String> console = executionResult.getErrorConsole();
        assertThat(console).anyMatch(item -> item.contains("password: mirror-top-secret-4"));
    }
}
