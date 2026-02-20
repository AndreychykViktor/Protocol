package org.nevertouchgrass.protocol.service.runner;

import org.nevertouchgrass.protocol.model.RunConfig;
import org.nevertouchgrass.protocol.model.UserSettingsHolder;
import org.nevertouchgrass.protocol.service.logging.ProcessLogsService;
import org.nevertouchgrass.protocol.service.metrics.MetricsService;
import org.nevertouchgrass.protocol.service.permissions.PermissionRegistry;
import org.springframework.stereotype.Service;

@Service
public class MavenProjectRunner extends ConfigurableProjectRunner {
    public MavenProjectRunner(ProcessLogsService processLogsService, MetricsService metricsService, ConfiguratorService configuratorService, UserSettingsHolder userSettingsHolder, PermissionRegistry permissionRegistry) {
        super(processLogsService, metricsService, configuratorService, userSettingsHolder, permissionRegistry);
    }

    @Override
    public RunConfig configure(RunConfig runConfig) {
        var newConfig = configuratorService.configure(runConfig, userSettingsHolder.getMavenPath(), "mvn");
        if (userSettingsHolder.getJdkPath() != null && !userSettingsHolder.getJdkPath().isBlank()) {
            var newCommand = newConfig.getCommand();
            newCommand.addLast("-Djava.home=" + userSettingsHolder.getJdkPath());
            newConfig.setCommand(newCommand);
        }
        return newConfig;
    }

    @Override
    public String getType() {
        return "Maven";
    }
}
