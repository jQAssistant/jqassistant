package com.buschmais.jqassistant.plugin.yaml2.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Property;

@Description("Template for YAML elements that can be an item of a sequence.")
public interface YMLIndexable {

/* tag::index-property[]
| `index`
| not always
| Position of the element in document order in a sequence. +
  The `index` property is only a available if this element
is an item in a sequence.
end::index-property[] */

    @Description("The position within the sequence, starting with 0. Only present if the element is an item of a sequence.")
    @Property("index")
    Integer getIndex();

    void setIndex(Integer index);

}
