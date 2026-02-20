package org.nevertouchgrass.protocol.service.runner;

import org.nevertouchgrass.protocol.exception.ProcessStartFailedException;
import org.nevertouchgrass.protocol.model.Project;
import org.nevertouchgrass.protocol.model.RunConfig;
import org.nevertouchgrass.protocol.model.UserSettingsHolder;
import org.nevertouchgrass.protocol.service.logging.ProcessLogsService;
import org.nevertouchgrass.protocol.service.metrics.MetricsService;
import org.nevertouchgrass.protocol.service.permissions.PermissionRegistry;
import org.nevertouchgrass.protocol.util.ProcessWrapper;

public abstract class ConfigurableProjectRunner extends DefaultProjectRunner {
    protected final ConfiguratorService configuratorService;
    protected final UserSettingsHolder userSettingsHolder;
    protected ConfigurableProjectRunner(ProcessLogsService processLogsService, MetricsService metricsService, ConfiguratorService configuratorService, UserSettingsHolder userSettingsHolder, PermissionRegistry permissionRegistry) {
        super(processLogsService, metricsService, permissionRegistry);
        this.configuratorService = configuratorService;
        this.userSettingsHolder = userSettingsHolder;
    }

    @Override
    public ProcessWrapper runProject(Project project, RunConfig runConfig) throws ProcessStartFailedException {
        var config = configure(runConfig);
        return super.runProject(project, config);
    }

    public abstract RunConfig configure(RunConfig runConfig);
}
