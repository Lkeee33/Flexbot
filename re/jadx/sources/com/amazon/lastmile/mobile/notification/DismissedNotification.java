package com.amazon.lastmile.mobile.notification;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DismissedNotification.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/notification/DismissedNotification;", "", "notification", "Lcom/amazon/lastmile/mobile/notification/Notification;", "reason", "Lcom/amazon/lastmile/mobile/notification/DismissedNotification$Reason;", "<init>", "(Lcom/amazon/lastmile/mobile/notification/Notification;Lcom/amazon/lastmile/mobile/notification/DismissedNotification$Reason;)V", "getNotification", "()Lcom/amazon/lastmile/mobile/notification/Notification;", "getReason", "()Lcom/amazon/lastmile/mobile/notification/DismissedNotification$Reason;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Reason", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DismissedNotification {
    private final Notification notification;
    private final Reason reason;

    /* JADX INFO: compiled from: DismissedNotification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/mobile/notification/DismissedNotification$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "USER_DISMISSED", "USER_ACTION", "TIMEOUT", "CANCELED", "DISMISSED_FOR_HIGHER_SEVERITY", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Reason {
        USER_DISMISSED,
        USER_ACTION,
        TIMEOUT,
        CANCELED,
        DISMISSED_FOR_HIGHER_SEVERITY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    public DismissedNotification(Notification notification, Reason reason) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.notification = notification;
        this.reason = reason;
    }

    public static /* synthetic */ DismissedNotification copy$default(DismissedNotification dismissedNotification, Notification notification, Reason reason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            notification = dismissedNotification.notification;
        }
        if ((i2 & 2) != 0) {
            reason = dismissedNotification.reason;
        }
        return dismissedNotification.copy(notification, reason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Notification getNotification() {
        return this.notification;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    public final DismissedNotification copy(Notification notification, Reason reason) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new DismissedNotification(notification, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DismissedNotification)) {
            return false;
        }
        DismissedNotification dismissedNotification = (DismissedNotification) other;
        return Intrinsics.areEqual(this.notification, dismissedNotification.notification) && this.reason == dismissedNotification.reason;
    }

    public final Notification getNotification() {
        return this.notification;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public int hashCode() {
        return this.reason.hashCode() + (this.notification.hashCode() * 31);
    }

    public String toString() {
        return "DismissedNotification(notification=" + this.notification + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
