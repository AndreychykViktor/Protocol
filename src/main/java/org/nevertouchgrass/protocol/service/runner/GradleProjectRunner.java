package org.nevertouchgrass.protocol.service.runner;

import lombok.extern.log4j.Log4j2;
import org.nevertouchgrass.protocol.model.RunConfig;
import org.nevertouchgrass.protocol.model.UserSettingsHolder;
import org.nevertouchgrass.protocol.service.logging.ProcessLogsService;
import org.nevertouchgrass.protocol.service.metrics.MetricsService;
import org.nevertouchgrass.protocol.service.permissions.PermissionRegistry;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class GradleProjectRunner extends ConfigurableProjectRunner {

    public GradleProjectRunner(ProcessLogsService processLogsService, MetricsService metricsService, ConfiguratorService configuratorService, UserSettingsHolder userSettingsHolder, PermissionRegistry permissionRegistry) {
        super(processLogsService, metricsService, configuratorService, userSettingsHolder, permissionRegistry);
    }

    @Override
    public String getType() {
        return "Gradle";
    }
    @Override
    public RunConfig configure(RunConfig runConfig) {
        var newConfig = configuratorService.configure(runConfig, userSettingsHolder.getGradlePath(), "gradle");
        if (userSettingsHolder.getJdkPath() != null && !userSettingsHolder.getJdkPath().isBlank()) {
            var newCommand = newConfig.getCommand();
            newCommand.addLast("-Dorg.gradle.java.home=" + userSettingsHolder.getJdkPath());
            newConfig.setCommand(newCommand);
        }
        return newConfig;
    }
}
