package org.nevertouchgrass.protocol.service.searching.filters;

import org.nevertouchgrass.protocol.constants.Filters;
import org.nevertouchgrass.protocol.model.Project;
import org.nevertouchgrass.protocol.service.searching.filters.contract.ProjectFilter;

import java.util.function.Predicate;

public class TypeFilter implements ProjectFilter {
    @Override
    public Predicate<Project> getFilter(Object value) {
        return project -> project.getType().equalsIgnoreCase((String) value);
    }

    @Override
    public Filters getFilterType() {
        return Filters.BY_TYPE;
    }
}
