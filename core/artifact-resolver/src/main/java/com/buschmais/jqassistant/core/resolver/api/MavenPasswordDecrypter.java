package com.buschmais.jqassistant.core.resolver.api;

import java.io.File;
import java.io.IOException;
import java.util.*;

import org.codehaus.plexus.components.secdispatcher.Dispatcher;
import org.codehaus.plexus.components.secdispatcher.MasterSource;
import org.codehaus.plexus.components.secdispatcher.SecDispatcher;
import org.codehaus.plexus.components.secdispatcher.SecDispatcherException;
import org.codehaus.plexus.components.secdispatcher.internal.DefaultSecDispatcher;
import org.codehaus.plexus.components.secdispatcher.internal.cipher.AESGCMNoPadding;
import org.codehaus.plexus.components.secdispatcher.internal.dispatchers.LegacyDispatcher;
import org.codehaus.plexus.components.secdispatcher.internal.dispatchers.MasterDispatcher;
import org.codehaus.plexus.components.secdispatcher.internal.dispatchers.MasterSourceLookupDispatcher;
import org.codehaus.plexus.components.secdispatcher.internal.sources.EnvMasterSource;
import org.codehaus.plexus.components.secdispatcher.internal.sources.FileMasterSource;
import org.codehaus.plexus.components.secdispatcher.internal.sources.GpgAgentMasterSource;
import org.codehaus.plexus.components.secdispatcher.internal.sources.OnePasswordCliMasterSource;
import org.codehaus.plexus.components.secdispatcher.internal.sources.PinEntryMasterSource;
import org.codehaus.plexus.components.secdispatcher.internal.sources.SystemPropertyMasterSource;

/**
 * Decrypts passwords which have been encrypted using Maven 3 (<code>mvn --encrypt-password</code>) or Maven 4 (<code>mvnenc encrypt</code>).
 * <p>
 * The format is detected for each value, i.e. both may be used within the same Maven settings.
 * <p>
 * The components provided by <code>plexus-sec-dispatcher</code> are wired manually as there is no Plexus/Sisu container available at runtime.
 */
class MavenPasswordDecrypter {

    private final File settingsSecurity4File;

    private final Map<String, Dispatcher> dispatchers;

    /**
     * Constructor.
     *
     * @param settingsSecurityFile
     *     The Maven 3 settings security file.
     * @param settingsSecurity4File
     *     The Maven 4 settings security file.
     */
    MavenPasswordDecrypter(File settingsSecurityFile, File settingsSecurity4File) {
        this(settingsSecurityFile, settingsSecurity4File, getMasterSources());
    }

    MavenPasswordDecrypter(File settingsSecurityFile, File settingsSecurity4File, Map<String, MasterSource> masterSources) {
        this.settingsSecurity4File = settingsSecurity4File;
        Map<String, MasterSource> cachingMasterSources = new LinkedHashMap<>();
        masterSources.forEach((name, masterSource) -> cachingMasterSources.put(name, new CachingMasterSource(masterSource)));
        this.dispatchers = Map.of( //
            MasterDispatcher.NAME, new MasterDispatcher(Map.of(AESGCMNoPadding.CIPHER_ALG, new AESGCMNoPadding()), cachingMasterSources), //
            MasterSourceLookupDispatcher.NAME, new MasterSourceLookupDispatcher(cachingMasterSources.values()), //
            LegacyDispatcher.NAME, new Maven3Dispatcher(settingsSecurityFile));
    }

    private static Map<String, MasterSource> getMasterSources() {
        Map<String, MasterSource> masterSources = new LinkedHashMap<>();
        masterSources.put(EnvMasterSource.NAME, new EnvMasterSource());
        masterSources.put(SystemPropertyMasterSource.NAME, new SystemPropertyMasterSource());
        masterSources.put(FileMasterSource.NAME, new FileMasterSource());
        masterSources.put(GpgAgentMasterSource.NAME, new GpgAgentMasterSource());
        masterSources.put(PinEntryMasterSource.NAME, new PinEntryMasterSource());
        masterSources.put(OnePasswordCliMasterSource.NAME, new OnePasswordCliMasterSource());
        return masterSources;
    }

    /**
     * Decrypt a value.
     *
     * @param value
     *     The value, may be <code>null</code>.
     * @return The decrypted value or the given value if it is not encrypted.
     * @throws SecDispatcherException
     *     If the value is encrypted but cannot be decrypted. The message does not contain the value.
     */
    String decrypt(String value) {
        if (value == null) {
            return null;
        }
        if (settingsSecurity4File.isDirectory()) {
            throw new SecDispatcherException("'" + settingsSecurity4File + "' is a directory.");
        }
        SecDispatcher secDispatcher = new SettingsSecDispatcher();
        if (!isEncrypted(secDispatcher, value)) {
            return value;
        }
        try {
            return secDispatcher.decrypt(value);
        } catch (IOException e) {
            throw new SecDispatcherException("Cannot read '" + settingsSecurity4File + "'", e);
        }
    }

    private static boolean isEncrypted(SecDispatcher secDispatcher, String value) {
        try {
            return secDispatcher.isAnyEncryptedString(value);
        } catch (RuntimeException e) {
            // Thrown for malformed attributes, this may be a plain text password: do not propagate the exception as its message may contain parts of the value
            throw new SecDispatcherException("The value contains malformed encryption attributes.");
        }
    }

    /**
     * Reports a missing Maven 4 settings security file if it is required for decryption.
     */
    private class SettingsSecDispatcher extends DefaultSecDispatcher {

        SettingsSecDispatcher() {
            super(MavenPasswordDecrypter.this.dispatchers, settingsSecurity4File.toPath());
        }

        @Override
        protected Map<String, String> prepareDispatcherConfig(String name) throws IOException {
            if (MasterDispatcher.NAME.equals(name) && !settingsSecurity4File.exists()) {
                throw new SecDispatcherException("Maven 4 settings security file '" + settingsSecurity4File + "' does not exist.");
            }
            return super.prepareDispatcherConfig(name);
        }
    }

    /**
     * Caches results (including failures) of a {@link MasterSource}, e.g. to avoid prompting the user for each encrypted password.
     */
    private static class CachingMasterSource implements MasterSource {

        private final MasterSource delegate;

        private final Map<String, String> passwords = new HashMap<>();

        private final Map<String, SecDispatcherException> failures = new HashMap<>();

        CachingMasterSource(MasterSource delegate) {
            this.delegate = delegate;
        }

        @Override
        public String handle(String masterSource) {
            SecDispatcherException failure = failures.get(masterSource);
            if (failure != null) {
                throw failure;
            }
            try {
                return passwords.computeIfAbsent(masterSource, delegate::handle);
            } catch (SecDispatcherException e) {
                failures.put(masterSource, e);
                throw e;
            }
        }

        @Override
        public SecDispatcher.ValidationResponse validateConfiguration(String masterSource) {
            return delegate.validateConfiguration(masterSource);
        }
    }
}
