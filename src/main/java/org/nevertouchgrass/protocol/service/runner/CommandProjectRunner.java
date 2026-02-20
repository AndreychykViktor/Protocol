package org.nevertouchgrass.protocol.service.runner;

import org.nevertouchgrass.protocol.service.logging.ProcessLogsService;
import org.nevertouchgrass.protocol.service.metrics.MetricsService;
import org.nevertouchgrass.protocol.service.permissions.PermissionRegistry;
import org.springframework.stereotype.Service;

@Service
public class CommandProjectRunner extends DefaultProjectRunner {
    public CommandProjectRunner(ProcessLogsService processLogsService, MetricsService metricsService, PermissionRegistry permissionRegistry) {
        super(processLogsService, metricsService, permissionRegistry);
    }

    @Override
    public String getType() {
        return "Command";
    }
}
