package org.nevertouchgrass.protocol.service.runner;

import org.nevertouchgrass.protocol.model.RunConfig;
import org.nevertouchgrass.protocol.model.UserSettingsHolder;
import org.nevertouchgrass.protocol.service.logging.ProcessLogsService;
import org.nevertouchgrass.protocol.service.metrics.MetricsService;
import org.nevertouchgrass.protocol.service.permissions.PermissionRegistry;
import org.springframework.stereotype.Service;

@Service
public class PythonProjectRunner extends ConfigurableProjectRunner {

    public PythonProjectRunner(ProcessLogsService processLogsService, MetricsService metricsService, ConfiguratorService configuratorService, UserSettingsHolder userSettingsHolder, PermissionRegistry permissionRegistry) {
        super(processLogsService, metricsService, configuratorService, userSettingsHolder, permissionRegistry);
    }

    @Override
    public RunConfig configure(RunConfig runConfig) {
        return configuratorService.configure(runConfig, userSettingsHolder.getPythonPath(), "python");
    }

    @Override
    public String getType() {
        return "Python";
    }
}
