package com.amazon.lastmile.mobile.notification;

import com.amazon.rabbit.android.data.instructions.OffroadDocumentType;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: NotificationService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J!\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H&R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/notification/NotificationService;", "", OffroadDocumentType.NOTIFICATIONS, "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/amazon/lastmile/mobile/notification/Notification;", "getNotifications", "()Lkotlinx/coroutines/flow/StateFlow;", "dismissedNotifications", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/lastmile/mobile/notification/DismissedNotification;", "getDismissedNotifications", "()Lkotlinx/coroutines/flow/SharedFlow;", "queueNotification", "", "notification", "duration", "Lkotlin/time/Duration;", "queueNotification-HG0u8IE", "(Lcom/amazon/lastmile/mobile/notification/Notification;J)V", "dismissNotification", "reason", "Lcom/amazon/lastmile/mobile/notification/DismissedNotification$Reason;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface NotificationService {

    /* JADX INFO: compiled from: NotificationService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: queueNotification-HG0u8IE$default, reason: not valid java name */
    static /* synthetic */ void m13565queueNotificationHG0u8IE$default(NotificationService notificationService, Notification notification, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queueNotification-HG0u8IE");
        }
        if ((i2 & 2) != 0) {
            j2 = notification.getSeverity().getDuration();
        }
        notificationService.mo13566queueNotificationHG0u8IE(notification, j2);
    }

    void dismissNotification(Notification notification, DismissedNotification.Reason reason);

    SharedFlow<DismissedNotification> getDismissedNotifications();

    StateFlow<List<Notification>> getNotifications();

    /* JADX INFO: renamed from: queueNotification-HG0u8IE, reason: not valid java name */
    void mo13566queueNotificationHG0u8IE(Notification notification, long duration);
}
