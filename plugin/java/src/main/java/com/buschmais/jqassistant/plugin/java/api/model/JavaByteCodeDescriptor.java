package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An element that has been extracted from Java byte code.")
@Label("ByteCode")
@Abstract
public interface JavaByteCodeDescriptor extends JavaDescriptor {
}
