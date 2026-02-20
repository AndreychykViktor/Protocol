package org.nevertouchgrass.protocol.service.permissions;

import org.nevertouchgrass.protocol.constants.action.IAction;
import org.nevertouchgrass.protocol.service.permissions.contract.PermissionChecker;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class DefaultActionPermissionChecker <T extends IAction> implements PermissionChecker<T> {
    public abstract Class<? extends IAction> getAction();

    @Autowired
    private void register(PermissionRegistry registry) {
        registry.registerChecker(getAction(), this);
    }
}
