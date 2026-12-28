package com.buschmais.jqassistant.plugin.yaml2.api.model;


import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An element of a YAML file.")
@Abstract
@Label("Yaml")
public interface YMLDescriptor extends Descriptor  {
}
