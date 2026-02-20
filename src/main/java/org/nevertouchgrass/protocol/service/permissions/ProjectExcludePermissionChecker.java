package org.nevertouchgrass.protocol.service.permissions;

import lombok.RequiredArgsConstructor;
import org.nevertouchgrass.protocol.constants.action.ExcludeProjectAction;
import org.nevertouchgrass.protocol.constants.action.IAction;
import org.nevertouchgrass.protocol.constants.profile.PowerUser;
import org.nevertouchgrass.protocol.model.UserSettingsHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectExcludePermissionChecker extends DefaultActionPermissionChecker<ExcludeProjectAction> {
    private final UserSettingsHolder userSettingsHolder;

    @Override
    public boolean hasPermission(ExcludeProjectAction action) {
        return userSettingsHolder.getUser() instanceof PowerUser;
    }

    @Override
    public Class<? extends IAction> getAction() {
        return ExcludeProjectAction.class;
    }
}
