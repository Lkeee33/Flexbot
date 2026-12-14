package com.amazon.rabbit.routeassignment.notification;

import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotification;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitWorkOfferNotificationDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J5\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/routeassignment/notification/RabbitWorkOfferNotificationDelegate;", "", "removeRouteReadyNotification", "", "handleNotification", "notification", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotification;", "messageType", "", Extras.INSTANT_OFFER_ID, "notificationDuration", "", "(Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotification;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "removeAllRouteAssignmentNotifications", "removeWorkOfferNotifications", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitWorkOfferNotificationDelegate {

    /* JADX INFO: compiled from: RabbitWorkOfferNotificationDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void handleNotification$default(RabbitWorkOfferNotificationDelegate rabbitWorkOfferNotificationDelegate, RabbitNotification rabbitNotification, String str, String str2, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleNotification");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        rabbitWorkOfferNotificationDelegate.handleNotification(rabbitNotification, str, str2, num);
    }

    void handleNotification(RabbitNotification notification, String messageType, String offerId, Integer notificationDuration);

    void removeAllRouteAssignmentNotifications();

    void removeRouteReadyNotification();

    void removeWorkOfferNotifications();
}
