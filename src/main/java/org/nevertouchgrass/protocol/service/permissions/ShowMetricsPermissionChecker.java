package org.nevertouchgrass.protocol.service.permissions;

import lombok.RequiredArgsConstructor;
import org.nevertouchgrass.protocol.constants.action.IAction;
import org.nevertouchgrass.protocol.constants.action.SeeMetricsAction;
import org.nevertouchgrass.protocol.constants.profile.NoMetricsUser;
import org.nevertouchgrass.protocol.model.UserSettingsHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShowMetricsPermissionChecker extends DefaultActionPermissionChecker<SeeMetricsAction> {
    private final UserSettingsHolder userSettingsHolder;
    @Override
    public Class<? extends IAction> getAction() {
        return SeeMetricsAction.class;
    }

    @Override
    public boolean hasPermission(SeeMetricsAction action) {
        return !(userSettingsHolder.getUser() instanceof NoMetricsUser);
    }
}
