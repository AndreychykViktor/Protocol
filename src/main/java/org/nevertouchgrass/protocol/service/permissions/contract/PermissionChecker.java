package org.nevertouchgrass.protocol.service.permissions.contract;

public interface PermissionChecker <T> {
    boolean hasPermission(T action);
}
