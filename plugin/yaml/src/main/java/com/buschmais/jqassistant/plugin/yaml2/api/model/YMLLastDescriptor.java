package com.buschmais.jqassistant.plugin.yaml2.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/*

tag::labeldoc[]

| `:Yaml:Last`
| not always
| The last item in a sequence in document order carries also the
  label `:Last`

end::labeldoc[]

*/
@Description("Qualifies the last item of a YAML sequence in document order.")
@Label("Last")
public interface YMLLastDescriptor extends YMLDescriptor {
}
