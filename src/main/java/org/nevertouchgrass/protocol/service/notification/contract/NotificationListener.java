package org.nevertouchgrass.protocol.service.notification.contract;

import org.nevertouchgrass.protocol.model.notification.contract.Notification;

public interface NotificationListener <T extends Notification> {
    void onNotification(T notification);
}
