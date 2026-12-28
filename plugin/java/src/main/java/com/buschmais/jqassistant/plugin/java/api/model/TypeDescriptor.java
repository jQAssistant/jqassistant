package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;
import java.util.Set;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.FullQualifiedNameDescriptor;
import com.buschmais.jqassistant.plugin.java.api.model.generics.TypeVariableDescriptor;
import com.buschmais.xo.api.annotation.ResultOf;
import com.buschmais.xo.api.annotation.ResultOf.Parameter;
import com.buschmais.xo.neo4j.api.annotation.Cypher;
import com.buschmais.xo.neo4j.api.annotation.Label;

import static com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

/**
 * Describes a Java type.
 */
@Description("A Java type. Types that are only referenced by scanned types just provide a fully qualified name, a name and referenced members.")
@Label(value = "Type", usingIndexedPropertyOf = FullQualifiedNameDescriptor.class)
public interface TypeDescriptor extends JavaByteCodeDescriptor, PackageMemberDescriptor {

    /**
     * Resolve a required {@link TypeVariableDescriptor} by name.
     *
     * @param name
     *         The name.
     * @return The resolved {@link TypeVariableDescriptor}.
     */
    @ResultOf
    @Cypher("MATCH (type:Type) WHERE id(type)=$this MERGE (type)-[:REQUIRES_TYPE_PARAMETER]->(variable:Java:ByteCode:Bound:TypeVariable{name:$name}) RETURN variable")
    TypeVariableDescriptor requireTypeParameter(@Parameter("name") String name);

    /**
     * Return the declared methods.
     *
     * @return The declared methods.
     */
    @Description("The methods declared by the type, including constructors.")
    @Outgoing
    @Declares
    List<MethodDescriptor> getDeclaredMethods();

    /**
     * Return the declared fields.
     *
     * @return The declared fields.
     */
    @Description("The fields declared by the type.")
    @Outgoing
    @Declares
    List<FieldDescriptor> getDeclaredFields();

    /**
     * Return the declared members, i.e. fields and methods.
     *
     * @return The declared members.
     */
    @Description("The members declared by the type, i.e. fields and methods.")
    @Outgoing
    @Declares
    List<MemberDescriptor> getDeclaredMembers();

    /**
     * Return the declared inner classes.
     *
     * @return The declared inner classes.
     */
    @Description("The inner types declared by the type.")
    @Outgoing
    @Declares
    Set<TypeDescriptor> getDeclaredInnerClasses();

    @Description("The usages of the type as exception that is declared or thrown by methods.")
    List<ThrowsDescriptor> getThrownBy();

    @Description("The usages of the type as exception that is caught by methods.")
    List<CatchesDescriptor> getCatchingMethods();

}
