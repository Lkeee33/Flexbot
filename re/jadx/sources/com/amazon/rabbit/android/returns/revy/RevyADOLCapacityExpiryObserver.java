package com.amazon.rabbit.android.returns.revy;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevyADOLCapacityExpiryObserver.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiryObserver;", "", "onADOLCapacityExpired", "Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiryObserver$ExpiryHandling;", "expiry", "Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiry;", "onADOLCapacityReminder", NotificationCompat.CATEGORY_REMINDER, "Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityReminder;", "ExpiryHandling", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevyADOLCapacityExpiryObserver {

    /* JADX INFO: compiled from: RevyADOLCapacityExpiryObserver.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static ExpiryHandling onADOLCapacityReminder(RevyADOLCapacityExpiryObserver revyADOLCapacityExpiryObserver, RevyADOLCapacityReminder reminder) {
            Intrinsics.checkNotNullParameter(reminder, "reminder");
            return RevyADOLCapacityExpiryObserver.super.onADOLCapacityReminder(reminder);
        }
    }

    /* JADX INFO: compiled from: RevyADOLCapacityExpiryObserver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiryObserver$ExpiryHandling;", "", "<init>", "(Ljava/lang/String;I)V", "HANDLED", "NOT_HANDLED", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ExpiryHandling {
        HANDLED,
        NOT_HANDLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ExpiryHandling> getEntries() {
            return $ENTRIES;
        }
    }

    ExpiryHandling onADOLCapacityExpired(RevyADOLCapacityExpiry expiry);

    default ExpiryHandling onADOLCapacityReminder(RevyADOLCapacityReminder reminder) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        return ExpiryHandling.NOT_HANDLED;
    }
}
