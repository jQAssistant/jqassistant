package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ValueDescriptor;
import com.buschmais.jqassistant.plugin.java.api.model.generics.BoundDescriptor;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

import static com.buschmais.jqassistant.plugin.java.api.report.Java.JavaLanguageElement.Method;

/**
 * Describes a method of a Java type.
 */
@Description("A method of a Java type. Methods that are only referenced by scanned types just provide a signature.")
@Java(Method)
@Label(value = "Method")
public interface MethodDescriptor extends MemberDescriptor, AbstractDescriptor {

    /**
     * Return all declared parameters of this method.
     *
     * @return The declared parameters.
     */
    @Description("The parameters of the method.")
    @Relation("HAS")
    List<ParameterDescriptor> getParameters();

    /**
     * Return the return type of this method.
     *
     * @return The return type.
     */
    @Description("The (raw) return type of the method.")
    @Relation("RETURNS")
    TypeDescriptor getReturns();

    void setReturns(TypeDescriptor returns);

    /**
     * Return the generic return type of this method.
     *
     * @return The generic return type.
     */
    @Description("The generic return type of the method, only present if the method declares generic type information.")
    @Relation("RETURNS_GENERIC")
    BoundDescriptor getReturnsGeneric();

    void setReturnsGeneric(BoundDescriptor returnsGeneric);

    @Description("The default value of the method if it represents an attribute of an annotation type.")
    @Relation("HAS_DEFAULT")
    ValueDescriptor<?> getHasDefault();

    void setHasDefault(ValueDescriptor<?> hasDefault);

    /**
     * Return all declared generic throwables of this method.
     *
     * @return The declared generic throwables.
     */
    @Description("The generic exception types declared by the method.")
    @Relation("THROWS_GENERIC")
    List<BoundDescriptor> getThrowsGeneric();

    /**
     * Return all read accesses to fields this method performs.
     *
     * @return All read accesses to fields this method performs.
     */
    @Description("The read accesses to fields performed by the method.")
    List<ReadsDescriptor> getReads();

    /**
     * Return all write accesses to fields this method performs.
     *
     * @return All write accesses to fields this method performs.
     */
    @Description("The write accesses to fields performed by the method.")
    List<WritesDescriptor> getWrites();

    /**
     * Return all invocations this method performs.
     *
     * @return All invocations this method performs.
     */
    @Description("The invocations of other methods performed by the method.")
    @Outgoing
    List<InvokesDescriptor> getInvokes();

    /**
     * Return all invocations of this method by other methods.
     *
     * @return The invocations of this method by other methods.
     */
    @Description("The invocations of the method by other methods.")
    @Incoming
    List<InvokesDescriptor> getInvokedBy();

    /**
     * Return all thrown types (declared and actually thrown) of this method.
     *
     * @return The thrown types throwables.
     */
    @Description("The exceptions which are declared or actually thrown by the method.")
    List<ThrowsDescriptor> getThrows();

    /**
     * Return all caught exception types.
     *
     * @return The caught exception types.
     */
    @Description("The exceptions which are caught by the method.")
    @Relation("CATCHES")
    List<CatchesDescriptor> getCatches();

    /**
     * Return <code>true</code> if this method is native.
     *
     * @return <code>true</code> if this method is native.
     */
    @Description("Indicates that the method is declared native, only present if true.")
    Boolean isNative();

    void setNative(Boolean nativeMethod);

    /**
     * Return the cyclomatic complexity of the method.
     *
     * @return The cyclomatic complexity.
     */
    @Description("The cyclomatic complexity of the method.")
    int getCyclomaticComplexity();

    void setCyclomaticComplexity(int cyclomaticComplexity);

    @Description("The local and anonymous classes declared within the method.")
    @Declares
    List<TypeDescriptor> getDeclaredInnerClasses();

    @Description("The local variables declared by the method, only available if enabled by the scanner configuration.")
    @Declares
    List<VariableDescriptor> getVariables();

    /**
     * Return the first line number of the method.
     *
     * @return The first line number of the method.
     */
    @Description("The first line number of the method body.")
    Integer getFirstLineNumber();

    void setFirstLineNumber(Integer firstLineNumber);

    /**
     * Return the last line number of the method.
     *
     * @return The last line number of the method.
     */
    @Description("The last line number of the method body.")
    Integer getLastLineNumber();

    void setLastLineNumber(Integer lastLineNumber);

    /**
     * Return the number of source code lines containing code.
     *
     * @return The number of source code lines containing code.
     */
    @Description("The number of source code lines containing code.")
    int getEffectiveLineCount();

    void setEffectiveLineCount(int effectiveLineCount);

}
