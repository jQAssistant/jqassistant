package com.buschmais.jqassistant.plugin.java.test.scanner;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.jqassistant.plugin.common.api.scanner.filesystem.AbstractVirtualFileResource;
import com.buschmais.jqassistant.plugin.common.api.scanner.filesystem.FileResource;
import com.buschmais.jqassistant.plugin.java.api.model.ClassFileDescriptor;
import com.buschmais.jqassistant.plugin.java.api.model.TypeClassFileDescriptor;
import com.buschmais.jqassistant.plugin.java.impl.scanner.ClassFileScannerPlugin;
import com.buschmais.jqassistant.plugin.java.test.AbstractJavaPluginIT;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies graceful handling of invalid class files.
 */
class InvalidClassFileIT extends AbstractJavaPluginIT {

    @Test
    void classFileWithHeaderOnly() throws IOException {
        String className = "com.buschmais.Test.class";
        final String fileName = "/" + className;
        try (FileResource fileResource = new AbstractVirtualFileResource() {
            @Override
            public InputStream createStream() {
                return new ByteArrayInputStream(ClassFileScannerPlugin.CAFEBABE);
            }

            @Override
            protected String getRelativePath() {
                return fileName;
            }
        }) {
            scanClassPathResource(ARTIFACT_ID, fileResource, fileName);
        }

        store.beginTransaction();
        List<FileDescriptor> fileDescriptors = query("MATCH (f:File{fileName:$fileName}) RETURN f", Map.of("fileName", fileName)).getColumn("f");
        assertThat(fileDescriptors.size()).isEqualTo(1);
        FileDescriptor fileDescriptor = fileDescriptors.get(0);
        assertThat(fileDescriptor).isInstanceOf(ClassFileDescriptor.class);
        ClassFileDescriptor classFileDescriptor = (ClassFileDescriptor) fileDescriptor;
        assertThat(classFileDescriptor.getFileName()).isEqualTo(fileName);
        assertThat(classFileDescriptor.isValid()).isEqualTo(false);
        store.commitTransaction();
    }

    @Test
    void validClass() {
        scanClasses(InvalidClassFileIT.class);

        store.beginTransaction();
        List<FileDescriptor> fileDescriptors = query("MATCH (c:Class:File) RETURN c").getColumn("c");
        assertThat(fileDescriptors.size()).isEqualTo(1);
        FileDescriptor fileDescriptor = fileDescriptors.get(0);
        assertThat(fileDescriptor).isInstanceOf(TypeClassFileDescriptor.class);
        TypeClassFileDescriptor typeClassFileDescriptor = (TypeClassFileDescriptor) fileDescriptor;
        assertThat(typeClassFileDescriptor.isValid()).isEqualTo(true);
        store.commitTransaction();
    }
}
