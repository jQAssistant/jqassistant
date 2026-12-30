package com.buschmais.jqassistant.core.report.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.jQAssistantDescriptor;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Label that can be added to nodes in rule results to suppress a row (e.g. constraint) if any of the suppressions returned by #getSuppressions() is applicable.
 * <p>
 * The label usually is added by scanners, e.g. Java classes, methods, etc., but can be provided by concepts as well.
 */
@Description("An element (e.g. a Java type or method) with suppressions, i.e. it may be hidden from the results of specific rules.")
@Abstract
@Label("jQASuppress")
public interface SuppressDescriptor extends jQAssistantDescriptor {

    @Description("The suppressions declared for the element.")
    @Relation("HAS_SUPPRESSION")
    List<SuppressionDescriptor> getSuppressions();

}
