package com.buschmais.jqassistant.plugin.yaml2.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/*

tag::labeldoc[]

| `:Yaml:First`
| not always
| The first item in a sequence in document order
  carries also the label `:First`

end::labeldoc[]

*/
@Description("Qualifies the first item of a YAML sequence in document order.")
@Label("First")
public interface YMLFirstDescriptor extends YMLDescriptor {
}
