package com.amplifyframework.notifications.pushnotifications;

import com.amplifyframework.core.Action;
import com.amplifyframework.core.Consumer;
import com.amplifyframework.notifications.NotificationsCategoryBehavior;
import kotlin.Metadata;

/* JADX INFO: compiled from: PushNotificationsCategoryBehavior.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J&\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J,\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J&\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/PushNotificationsCategoryBehavior;", "Lcom/amplifyframework/notifications/NotificationsCategoryBehavior;", "recordNotificationReceived", "", "payload", "Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload;", "onSuccess", "Lcom/amplifyframework/core/Action;", "onError", "Lcom/amplifyframework/core/Consumer;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationsException;", "recordNotificationOpened", "shouldHandleNotification", "", "handleNotificationReceived", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult;", "registerDevice", "token", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PushNotificationsCategoryBehavior extends NotificationsCategoryBehavior {
    void handleNotificationReceived(NotificationPayload payload, Consumer<PushNotificationResult> onSuccess, Consumer<PushNotificationsException> onError);

    void recordNotificationOpened(NotificationPayload payload, Action onSuccess, Consumer<PushNotificationsException> onError);

    void recordNotificationReceived(NotificationPayload payload, Action onSuccess, Consumer<PushNotificationsException> onError);

    void registerDevice(String token, Action onSuccess, Consumer<PushNotificationsException> onError);

    boolean shouldHandleNotification(NotificationPayload payload);
}
