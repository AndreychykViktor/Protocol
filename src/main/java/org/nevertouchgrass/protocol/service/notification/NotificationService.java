package org.nevertouchgrass.protocol.service.notification;

import lombok.RequiredArgsConstructor;
import org.nevertouchgrass.protocol.model.notification.ErrorNotification;
import org.nevertouchgrass.protocol.model.notification.EventNotification;
import org.nevertouchgrass.protocol.model.notification.InfoNotification;
import org.nevertouchgrass.protocol.model.notification.contract.Notification;
import org.nevertouchgrass.protocol.service.notification.contract.NotificationListener;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Lazy
public class NotificationService {
    private final ObjectProvider<List<NotificationListener<ErrorNotification>>> errorListeners;
    private final ObjectProvider<List<NotificationListener<InfoNotification>>> infoListeners;
    private final ObjectProvider<List<NotificationListener<EventNotification>>> eventListeners;
    private final ObjectProvider<List<NotificationListener<Notification>>> allListeners;

    public void notifyError(ErrorNotification notification) {
        errorListeners.getObject().forEach(l -> l.onNotification(notification));
        allListeners.getObject().forEach(l -> l.onNotification(notification));
    }

    public void notifyInfo(InfoNotification notification) {
        infoListeners.getObject().forEach(l -> l.onNotification(notification));
        allListeners.getObject().forEach(l -> l.onNotification(notification));
    }

    public void notifyEvent(EventNotification notification) {
        eventListeners.getObject().forEach(l -> l.onNotification(notification));
        allListeners.getObject().forEach(l -> l.onNotification(notification));
    }
}
