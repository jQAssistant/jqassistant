package com.buschmais.jqassistant.plugin.yaml2.impl.scanner;

import java.util.List;

import com.buschmais.jqassistant.plugin.yaml2.api.model.YMLScalarDescriptor;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SequenceIT extends AbstractYAMLPluginIT {
    @BeforeEach
    void startTransaction() {
        store.beginTransaction();
    }

    @AfterEach
    void commitTransaction() {
        store.commitTransaction();
    }

    @Test
    void eachItemOfASequenceHasTheLabelItemForEachItemInDocument() {
        readSourceDocument("/sequence/five-items.yaml");

        String query = "MATCH (item:Yaml:Item) " +
                       "RETURN item";

        List<YMLScalarDescriptor> result = query(query).getColumn("item");

        assertThat(result).hasSize(6);
    }


    @Test
    void eachItemOfTheToplevelSequenceHasTheLabelItem() {
        readSourceDocument("/sequence/five-items.yaml");

        String query = "MATCH (:Document)-->(:Sequence)-->(item:Yaml:Item) " +
                       "RETURN item";

        List<YMLScalarDescriptor> result = query(query).getColumn("item");

        assertThat(result).hasSize(5);
    }

    @Test
    void firstItemOfSequenceHasTheLabelFirst() {
        readSourceDocument("/sequence/abcd.yaml");

        String query = "MATCH (item:Yaml:Item:First) " +
                       "RETURN item";

        List<YMLScalarDescriptor> result = query(query).getColumn("item");

        assertThat(result).isNotEmpty().hasSize(1);
    }

    @Test
    void lastItemOfSequenceHasTheLabelLast() {
        readSourceDocument("/sequence/abcd.yaml");

        String query = "MATCH (item:Yaml:Item:Last) " +
                       "RETURN item";

        List<YMLScalarDescriptor> result = query(query).getColumn("item");

        assertThat(result).isNotEmpty().hasSize(1);
    }

    @Test
    void labelsFirstAndLastAreAssignedInDocumentOrder() {
        readSourceDocument("/sequence/abcd.yaml");

        List<String> first = query("MATCH (item:Yaml:Item:First) RETURN item.value AS value").getColumn("value");
        List<String> last = query("MATCH (item:Yaml:Item:Last) RETURN item.value AS value").getColumn("value");

        assertThat(first).containsExactly("a");
        assertThat(last).containsExactly("d");
    }
}
