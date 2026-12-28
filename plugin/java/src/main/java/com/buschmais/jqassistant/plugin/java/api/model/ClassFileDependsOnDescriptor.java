package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

import static com.buschmais.jqassistant.plugin.java.api.report.Java.JavaLanguageElement.ClassFileDepdendency;

@Description("A dependency between two class files, usually Java types.")
@Java(ClassFileDepdendency)
@Relation("DEPENDS_ON")
public interface ClassFileDependsOnDescriptor extends Descriptor {

    @Description("The class file that is depended on.")
    @Incoming
    ClassFileDescriptor getDependency();

    @Description("The class file that has the dependency.")
    @Outgoing
    ClassFileDescriptor getDependent();

    @Description("The weight of the dependency, i.e. the count of occurrences of the referenced type.")
    Integer getWeight();

    void setWeight(Integer weight);

}
