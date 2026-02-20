package org.nevertouchgrass.protocol.service.configurations.importers.contract;

import org.nevertouchgrass.protocol.model.Project;
import org.nevertouchgrass.protocol.model.RunConfig;

import java.util.List;

public interface ConfigImporter {
    List<RunConfig> importConfig(Project project);

    String getType();
    default boolean supports(Project project) {
        return getType().equalsIgnoreCase(project.getType());
    }
}
