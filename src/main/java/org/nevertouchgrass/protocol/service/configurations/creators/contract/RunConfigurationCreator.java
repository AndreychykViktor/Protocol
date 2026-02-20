package org.nevertouchgrass.protocol.service.configurations.creators.contract;

import org.nevertouchgrass.protocol.model.RunConfig;

public interface RunConfigurationCreator <T> {
    RunConfig createRunConfig(T description);
}
