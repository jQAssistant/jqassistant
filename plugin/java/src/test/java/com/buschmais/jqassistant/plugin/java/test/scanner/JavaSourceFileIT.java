package com.buschmais.jqassistant.plugin.java.test.scanner;

import java.io.File;
import java.util.List;
import java.util.Map;

import com.buschmais.jqassistant.core.scanner.api.Scanner;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.jqassistant.plugin.java.api.model.TypeClassFileDescriptor;
import com.buschmais.jqassistant.plugin.java.impl.scanner.ClassFileScannerPlugin;
import com.buschmais.jqassistant.plugin.java.test.AbstractJavaPluginIT;
import com.buschmais.jqassistant.plugin.java.test.set.scanner.innerclass.NestedInnerClasses;
import com.buschmais.jqassistant.plugin.java.test.set.scanner.pojo.Pojo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.buschmais.jqassistant.core.scanner.api.DefaultScope.NONE;
import static java.util.Collections.emptyMap;
import static org.assertj.core.api.Assertions.assertThat;

class JavaSourceFileIT extends AbstractJavaPluginIT {

    @ParameterizedTest
    @ValueSource(strings = { "", "src/test/java" })
    void sourceFile(String sourceDirectoryPath) {
        Map<String, Object> properties = sourceDirectoryPath.isEmpty() ? emptyMap() : Map.of(ClassFileScannerPlugin.PROPERTY_SOURCE_PATHS, sourceDirectoryPath);
        Scanner scanner = getScanner(properties);
        File testClassesDirectory = getClassesDirectory(Pojo.class);
        File testSourceDirectory = new File(testClassesDirectory, "../../src/test/java");
        scanner.scan(testSourceDirectory, null, NONE);

        scanClassPathDirectory(ARTIFACT_ID, getClassesDirectory(JavaSourceFileIT.class), scanner);

        store.beginTransaction();
        TestResult testResult = query("MATCH (t:Java:ByteCode:Type:Class{fqn:$fqn}) RETURN t", Map.of("fqn", Pojo.class.getName()));
        assertThat(testResult.getRows()).hasSize(1);
        TypeClassFileDescriptor typeDescriptor = (TypeClassFileDescriptor) testResult.getRows()
            .get(0)
            .get("t");
        FileDescriptor sourceFileDescriptor = typeDescriptor.getHasSourceFile();
        assertThat(sourceFileDescriptor).isNotNull();
        assertThat(sourceFileDescriptor.getPath()).endsWith(getSourcePath(Pojo.class));
        assertThat(typeDescriptor.getSourcePath()).isEqualTo(sourceFileDescriptor.getPath());
        store.commitTransaction();
    }

    @Test
    void nestedClassSourceFile() {
        Scanner scanner = getScanner();
        File classesDirectory = getClassesDirectory();
        File testSourceDirectory = new File(classesDirectory, "../../src/test/java");
        scanner.scan(testSourceDirectory, null, NONE);

        scanClassPathDirectory(ARTIFACT_ID, classesDirectory, scanner);

        store.beginTransaction();
        TestResult testResult = query("MATCH (t:Java:ByteCode:Type:Class) WHERE t.fqn in $fqns RETURN t",
            Map.of("fqns", List.of(NestedInnerClasses.class.getName(), NestedInnerClasses.FirstLevel.class.getName(),
                NestedInnerClasses.FirstLevel.SecondLevel.class.getName())));
        List<TypeClassFileDescriptor> types = testResult.getColumn("t");
        assertThat(types).hasSize(3)
            .allSatisfy(type -> {
                assertThat(type.getHasSourceFile()).isNotNull();
                assertThat(type.getSourcePath()).isEqualTo(type.getHasSourceFile()
                        .getPath())
                    .endsWith(getSourcePath(NestedInnerClasses.class));
            });
        store.commitTransaction();
    }

    @Test
    void noSourceFileScanned() {
        scanClassPathDirectory(ARTIFACT_ID, getClassesDirectory(JavaSourceFileIT.class));

        store.beginTransaction();
        TestResult testResult = query("MATCH (t:Java:ByteCode:Type:Class{fqn:$fqn}) RETURN t", Map.of("fqn", Pojo.class.getName()));
        assertThat(testResult.getRows()).hasSize(1);
        TypeClassFileDescriptor typeDescriptor = (TypeClassFileDescriptor) testResult.getRows()
            .get(0)
            .get("t");
        assertThat(typeDescriptor.getSourceFileName()).isEqualTo(Pojo.class.getSimpleName() + ".java");
        assertThat(typeDescriptor.getHasSourceFile()).isNull();
        assertThat(typeDescriptor.getSourcePath()).isNull();
        store.commitTransaction();
    }

    @Test
    void sourceFileNotInConfiguredSourcePath() {
        Scanner scanner = getScanner(Map.of(ClassFileScannerPlugin.PROPERTY_SOURCE_PATHS, "does/not/exist"));
        File testSourceDirectory = new File(getClassesDirectory(), "../../src/test/java");
        scanner.scan(testSourceDirectory, null, NONE);

        scanClassPathDirectory(ARTIFACT_ID, getClassesDirectory(JavaSourceFileIT.class), scanner);

        store.beginTransaction();
        TestResult testResult = query("MATCH (t:Java:ByteCode:Type:Class{fqn:$fqn}) RETURN t", Map.of("fqn", Pojo.class.getName()));
        assertThat(testResult.getRows()).hasSize(1);
        TypeClassFileDescriptor typeDescriptor = (TypeClassFileDescriptor) testResult.getRows()
            .get(0)
            .get("t");
        assertThat(typeDescriptor.getHasSourceFile()).isNull();
        assertThat(typeDescriptor.getSourcePath()).isNull();
        store.commitTransaction();
    }

    private static String getSourcePath(Class<?> type) {
        return type.getName()
            .replace('.', '/') + ".java";
    }
}
