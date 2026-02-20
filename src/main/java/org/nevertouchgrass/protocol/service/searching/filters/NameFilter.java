package org.nevertouchgrass.protocol.service.searching.filters;

import org.nevertouchgrass.protocol.constants.Filters;
import org.nevertouchgrass.protocol.model.Project;
import org.nevertouchgrass.protocol.service.searching.filters.contract.ProjectFilter;
import org.springframework.stereotype.Service;

import java.util.function.Predicate;

@Service
public class NameFilter implements ProjectFilter {
    @Override
    public Predicate<Project> getFilter(Object value) {
        return project -> project.getTitle().toLowerCase().contains(((String) value).toLowerCase());
    }

    @Override
    public Filters getFilterType() {
        return Filters.BY_NAME;
    }
}
