package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.PropertyDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * A descriptor representing a property file.
 */
@Description("A Java property file.")
@Label(value = "Properties")
public interface PropertyFileDescriptor extends JavaDescriptor, FileDescriptor {

    @Description("The properties contained in the file.")
    @Relation("HAS")
    List<PropertyDescriptor> getProperties();

}
