package com.buschmais.jqassistant.plugin.java.test.scanner;

import java.io.File;
import java.util.List;
import java.util.Map;

import com.buschmais.jqassistant.plugin.common.api.model.ArtifactFileDescriptor;
import com.buschmais.jqassistant.plugin.java.api.model.TypeDescriptor;
import com.buschmais.jqassistant.plugin.java.test.AbstractJavaPluginIT;
import com.buschmais.jqassistant.plugin.java.test.set.scanner.pojo.Pojo;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

class ClassPathDirectoryIT extends AbstractJavaPluginIT {

    /**
     * Verifies that the same classpath directory scanned for two different artifacts is resolved to each of these artifacts.
     */
    @Test
    void sameDirectoryForDifferentArtifacts() {
        File classesDirectory = getClassesDirectory(Pojo.class);

        scanClassPathDirectory("a1", classesDirectory);
        scanClassPathDirectory("a2", classesDirectory);

        store.beginTransaction();
        for (String artifactId : List.of("a1", "a2")) {
            TestResult testResult = query("MATCH (a:Artifact{fqn:$artifactId}) OPTIONAL MATCH (a)-[:CONTAINS]->(t:Java:Type{fqn:$fqn}) RETURN a, t",
                Map.of("artifactId", artifactId, "fqn", Pojo.class.getName()));
            assertThat(testResult.getRows()).hasSize(1);
            Map<String, Object> row = testResult.getRows()
                .get(0);
            ArtifactFileDescriptor artifact = (ArtifactFileDescriptor) row.get("a");
            assertThat(artifact.getFileName()).isNotNull();
            assertThat(row.get("t")).isInstanceOf(TypeDescriptor.class);
        }
        store.commitTransaction();
    }

    /**
     * Verifies that scanning a directory which is not accepted by any scanner plugin does not fail.
     */
    @Test
    void notAcceptedDirectory() {
        File nonExistingDirectory = new File(getClassesDirectory(Pojo.class), "does/not/exist");

        assertThatCode(() -> scanClassPathDirectory(nonExistingDirectory)).doesNotThrowAnyException();

        assertThat(store.hasActiveTransaction()).isFalse();
    }
}
