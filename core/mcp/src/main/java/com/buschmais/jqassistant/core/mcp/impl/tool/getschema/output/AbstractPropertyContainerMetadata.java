package com.buschmais.jqassistant.core.mcp.impl.tool.getschema.output;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@ToString
public abstract class AbstractPropertyContainerMetadata {

    /**
     * The description, omitted if not available or not requested.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String description;

    private List<PropertyMetadata> properties;

}
