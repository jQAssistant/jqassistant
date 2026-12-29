package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 *
 */
@Description("A Java service loader file, i.e. 'META-INF/services/*'. The type of the service is referenced by OF_TYPE.")
@Label("ServiceLoader")
public interface ServiceLoaderDescriptor extends JavaDescriptor, FileDescriptor, TypedDescriptor {

    @Description("The types declared as implementations of the service.")
    @Relation("CONTAINS")
    List<TypeDescriptor> getContains();
}
