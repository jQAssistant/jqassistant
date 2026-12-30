package com.buschmais.jqassistant.plugin.java.api.model.generics;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.java.api.model.JavaByteCodeDescriptor;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("A Java type or method that declares type parameters, e.g. 'class Box<T>'.")
@Abstract
@Label("GenericDeclaration")
public interface GenericDeclarationDescriptor extends JavaByteCodeDescriptor {

    @Description("The declared type parameters.")
    @Outgoing
    List<GenericDeclarationDeclaresTypeParameter> getDeclaredTypeParameters();

}
