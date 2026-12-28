package com.buschmais.jqassistant.plugin.java.api.model.generics;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("A type parameter is declared by a generic declaration, i.e. a Java type or method.")
@Relation("DECLARES_TYPE_PARAMETER")
public interface GenericDeclarationDeclaresTypeParameter extends Descriptor {

    @Description("The declared type parameter.")
    @Incoming
    TypeVariableDescriptor getTypeParameter();

    @Description("The generic declaration that declares the type parameter.")
    @Outgoing
    GenericDeclarationDescriptor getDeclaration();

    @Description("The position of the type parameter within the declaration, starting with 0.")
    int getIndex();

    void setIndex(int index);

}
