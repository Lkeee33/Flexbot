package com.amazon.flex.scheduling.offers.presentation.notifications;

import android.app.Notification;
import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: SchedulingNotificationAgent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\"\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H&J$\u0010\u0012\u001a\u00020\t2\u001a\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00150\u0014H&J\b\u0010\u0016\u001a\u00020\u0010H&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/notifications/SchedulingNotificationAgent;", "", "offersNotificationGroup", "", "getOffersNotificationGroup", "()Ljava/lang/String;", "offersNotificationChannel", "getOffersNotificationChannel", "createNotificationChannel", "", "getNotificationBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "postNotification", "notification", "Landroid/app/Notification;", "id", "", "tag", "clearNotifications", "ids", "", "Lkotlin/Pair;", "getSummaryNotificationId", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingNotificationAgent {

    /* JADX INFO: compiled from: SchedulingNotificationAgent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getOffersNotificationChannel(SchedulingNotificationAgent schedulingNotificationAgent) {
            return SchedulingNotificationAgent.super.getOffersNotificationChannel();
        }

        @Deprecated
        public static String getOffersNotificationGroup(SchedulingNotificationAgent schedulingNotificationAgent) {
            return SchedulingNotificationAgent.super.getOffersNotificationGroup();
        }
    }

    void clearNotifications(List<Pair<Integer, String>> ids);

    void createNotificationChannel();

    NotificationCompat.Builder getNotificationBuilder();

    default String getOffersNotificationChannel() {
        return "com.amazon.flex.scheduling.FLEX_OFFERS_CHANNEL";
    }

    default String getOffersNotificationGroup() {
        return "com.amazon.flex.scheduling.FLEX_OFFERS";
    }

    int getSummaryNotificationId();

    void postNotification(Notification notification, int id, String tag);
}
