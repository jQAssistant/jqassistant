package com.buschmais.jqassistant.core.store.api.model;

import java.time.ZonedDateTime;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Represents a task executed by JQAssistant.
 */
@Description("A task that has been executed by jQAssistant.")
@Abstract
@Label("Task")
public interface TaskDescriptor extends jQAssistantDescriptor {

    @Description("The date and time of the execution of the task.")
    ZonedDateTime getTimestamp();

    void setTimestamp(ZonedDateTime timestamp);

}
