package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A provided service declaration of a Java module.")
@Label("ProvidedService")
public interface ProvidedServiceDescriptor extends JavaDescriptor {

    @Description("The type of the provided service.")
    @Relation("OF_TYPE")
    TypeDescriptor getService();

    void setService(TypeDescriptor service);

    @Description("The types implementing the service.")
    @Relation("WITH_PROVIDER")
    List<TypeDescriptor> getProviders();

}
