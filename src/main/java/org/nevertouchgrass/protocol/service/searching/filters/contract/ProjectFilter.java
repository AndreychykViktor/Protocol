package org.nevertouchgrass.protocol.service.searching.filters.contract;

import org.nevertouchgrass.protocol.constants.Filters;
import org.nevertouchgrass.protocol.model.Project;

import java.util.function.Predicate;

public interface ProjectFilter{
    Predicate<Project> getFilter(Object value);
    Filters getFilterType();
}
