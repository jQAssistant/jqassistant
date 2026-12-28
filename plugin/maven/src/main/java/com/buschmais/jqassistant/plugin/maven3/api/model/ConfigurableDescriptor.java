package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("Template for elements that can be configured, i.e. Maven plugins and their executions.")
@Abstract
public interface ConfigurableDescriptor {

    @Description("The configuration of the element (optional).")
    @Relation("HAS_CONFIGURATION")
    MavenConfigurationDescriptor getConfiguration();

    void setConfiguration(MavenConfigurationDescriptor configuration);
}
