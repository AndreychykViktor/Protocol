package org.nevertouchgrass.protocol.service.runner.contract;

import org.nevertouchgrass.protocol.exception.ProcessStartFailedException;
import org.nevertouchgrass.protocol.model.Project;
import org.nevertouchgrass.protocol.model.RunConfig;
import org.nevertouchgrass.protocol.util.ProcessWrapper;

public interface ProjectRunner {
    ProcessWrapper runProject(Project project, RunConfig runConfig) throws ProcessStartFailedException;
}
