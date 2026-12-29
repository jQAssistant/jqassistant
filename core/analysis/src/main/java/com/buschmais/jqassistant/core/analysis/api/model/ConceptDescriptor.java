package com.buschmais.jqassistant.core.analysis.api.model;

import java.lang.annotation.Retention;
import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Describes an executed constraint.
 */
@Description("A concept that has been referenced or executed by an analysis. Concepts enrich the graph with additional information, e.g. labels or relations.")
@Label("Concept")
public interface ConceptDescriptor extends RuleDescriptor, ExecutableRuleTemplate {

    @Description("The concepts which are provided by this concept, i.e. this concept contributes to their results.")
    @Outgoing
    @ProvidesConcept
    List<ConceptDescriptor> getProvidesConcepts();

    @Description("The concepts providing this concept, i.e. contributing to its result.")
    @Incoming
    @ProvidesConcept
    List<ConceptDescriptor> getProvidingConcepts();

    @Relation("PROVIDES_CONCEPT")
    @Retention(RUNTIME)
    @interface ProvidesConcept {
    }

    @Description("The concept which is overridden (i.e. replaced) by this concept.")
    @Relation("OVERRIDES_CONCEPT")
    ConceptDescriptor getOverridesConcept();

    void setOverridesConcept(ConceptDescriptor conceptDescriptor);
}
