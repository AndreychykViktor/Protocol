package org.nevertouchgrass.protocol.configuration;

import org.nevertouchgrass.protocol.model.notification.ErrorNotification;
import org.nevertouchgrass.protocol.model.notification.EventNotification;
import org.nevertouchgrass.protocol.model.notification.InfoNotification;
import org.nevertouchgrass.protocol.model.notification.contract.Notification;
import org.nevertouchgrass.protocol.service.notification.contract.NotificationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ListenersConfiguration {
    @Bean
    public List<NotificationListener<ErrorNotification>> errorNotificationListeners(List<NotificationListener<ErrorNotification>> listeners) {
        return listeners;
    }
    @Bean
    public List<NotificationListener<InfoNotification>> infoNotificationListeners(List<NotificationListener<InfoNotification>> listeners) {
        return listeners;
    }
    @Bean
    public List<NotificationListener<EventNotification>> eventNotificationListeners(List<NotificationListener<EventNotification>> listeners) {
        return listeners;
    }
    @Bean
    public List<NotificationListener<Notification>> allNotificationListeners(List<NotificationListener<Notification>> listeners) {
        return listeners;
    }
}
