package com.amazon.rabbit.android.presentation.alert.notification;

import kotlin.Metadata;

/* JADX INFO: compiled from: PushNotificationManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/PushNotificationManager;", "", "removeNotification", "", "notificationTag", "", "id", "", "postSystemNotification", "notification", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotification;", "notificationType", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "notificationPayload", "Lcom/amazon/rabbit/android/presentation/alert/notification/NotificationPayload;", "rabbitNotification", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PushNotificationManager {
    void postSystemNotification(RabbitNotification notification);

    void postSystemNotification(RabbitNotification rabbitNotification, NotificationPayload notificationPayload);

    void postSystemNotification(RabbitNotificationType notificationType, NotificationPayload notificationPayload);

    void removeNotification(String notificationTag, int id);
}
