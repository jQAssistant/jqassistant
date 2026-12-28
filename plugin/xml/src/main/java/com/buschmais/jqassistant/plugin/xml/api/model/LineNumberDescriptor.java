
package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Property;

/**
 * Defines a descriptor containing line number information.
 */
@Description("Template for XML elements providing a line number.")
public interface LineNumberDescriptor {

    @Description("The line number in the XML document. For elements it is the last line of the start tag.")
    @Property("lineNumber")
    Integer getLineNumber();

    void setLineNumber(Integer lineNumber);

}
