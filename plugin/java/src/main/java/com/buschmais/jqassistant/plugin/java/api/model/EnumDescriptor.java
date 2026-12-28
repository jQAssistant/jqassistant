package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("Qualifies an element as enumeration, i.e. either an enumeration type or an enumeration value.")
@Label("Enum")
@Abstract
public interface EnumDescriptor extends JavaByteCodeDescriptor {
}
