package com.buschmais.jqassistant.plugin.json.impl.scanner;

import java.util.HashMap;
import java.util.Map;

import com.buschmais.jqassistant.core.scanner.api.DefaultScope;
import com.buschmais.jqassistant.core.scanner.api.ScannerContext;
import com.buschmais.jqassistant.plugin.common.api.scanner.filesystem.FileResource;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class JSONFileScannerPluginExclusionAndInclusionTest {

    @Mock
    private ScannerContext context;

    @Mock
    private FileResource fileResource;

    private final JSONFileScannerPlugin scannerPlugin = new JSONFileScannerPlugin();

    @Test
    void noFilePattern() {
        configure(null, null);

        assertThat(scannerPlugin.accepts(fileResource, "test.txt", DefaultScope.NONE)).isFalse();
        assertThat(scannerPlugin.accepts(fileResource, "test.json", DefaultScope.NONE)).isTrue();
    }

    @Test
    void includeFilePattern() {
        configure("*.json", null);

        assertThat(scannerPlugin.accepts(fileResource, "test.txt", DefaultScope.NONE)).isFalse();
        assertThat(scannerPlugin.accepts(fileResource, "test.json", DefaultScope.NONE)).isTrue();
    }

    @Test
    void includeAndExcludeFilePattern() {
        configure("test.*", "*.json");

        assertThat(scannerPlugin.accepts(fileResource, "test.txt", DefaultScope.NONE)).isTrue();
        assertThat(scannerPlugin.accepts(fileResource, "test.json", DefaultScope.NONE)).isFalse();
    }

    @Test
    void includeWithDirectoryPart() {
        configure("*/data/test.*", null);

        assertThat(scannerPlugin.accepts(fileResource, "test/data/test.txt", DefaultScope.NONE)).isTrue();
        assertThat(scannerPlugin.accepts(fileResource, "/test/test.json", DefaultScope.NONE)).isFalse();
    }

    @Test
    void excludeWithDirectoryPart() {
        configure(null, "*/data/test.*");

        assertThat(scannerPlugin.accepts(fileResource, "test/data/test.txt", DefaultScope.NONE)).isFalse();
        assertThat(scannerPlugin.accepts(fileResource, "/test/test.json", DefaultScope.NONE)).isTrue();
    }

    private void configure(String inclusionPattern, String exclusionPattern) {
        Map<String, Object> properties = new HashMap<>();
        if (inclusionPattern != null) {
            properties.put(JSONFileScannerPlugin.PROPERTY_INCLUDE, inclusionPattern);
        }
        if (exclusionPattern != null) {
            properties.put(JSONFileScannerPlugin.PROPERTY_EXCLUDE, exclusionPattern);
        }

        scannerPlugin.configure(context, properties);
    }
}
