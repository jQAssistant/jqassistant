package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("Qualifies an element as class, i.e. either a Java class or a value referencing a type.")
@Label("Class")
public interface ClassDescriptor extends JavaByteCodeDescriptor {
}
