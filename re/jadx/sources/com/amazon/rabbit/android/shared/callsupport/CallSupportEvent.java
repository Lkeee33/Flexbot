package com.amazon.rabbit.android.shared.callsupport;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSupportInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent;", "", "<init>", "()V", "Complete", "ButtonClicked", "CallInitiated", "CallFailed", "BackPress", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$BackPress;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallFailed;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallInitiated;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$Complete;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CallSupportEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CallSupportInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$BackPress;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BackPress extends CallSupportEvent {
        public static final int $stable = 0;
        public static final BackPress INSTANCE = new BackPress();

        private BackPress() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CallSupportInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ButtonClicked extends CallSupportEvent {
        public static final int $stable = 0;
        public static final ButtonClicked INSTANCE = new ButtonClicked();

        private ButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CallSupportInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallFailed;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent;", "notificationType", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallFailed$NotificationType;", "notificationPayload", "", "<init>", "(Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallFailed$NotificationType;I)V", "getNotificationType", "()Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallFailed$NotificationType;", "getNotificationPayload", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "NotificationType", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CallFailed extends CallSupportEvent {
        public static final int $stable = 0;
        private final int notificationPayload;
        private final NotificationType notificationType;

        /* JADX INFO: compiled from: CallSupportInteractor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallFailed$NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "ERROR_WITH_CODE", "ERROR", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum NotificationType {
            ERROR_WITH_CODE,
            ERROR;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<NotificationType> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallFailed(NotificationType notificationType, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            this.notificationType = notificationType;
            this.notificationPayload = i2;
        }

        public static /* synthetic */ CallFailed copy$default(CallFailed callFailed, NotificationType notificationType, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                notificationType = callFailed.notificationType;
            }
            if ((i3 & 2) != 0) {
                i2 = callFailed.notificationPayload;
            }
            return callFailed.copy(notificationType, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NotificationType getNotificationType() {
            return this.notificationType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getNotificationPayload() {
            return this.notificationPayload;
        }

        public final CallFailed copy(NotificationType notificationType, int notificationPayload) {
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            return new CallFailed(notificationType, notificationPayload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallFailed)) {
                return false;
            }
            CallFailed callFailed = (CallFailed) other;
            return this.notificationType == callFailed.notificationType && this.notificationPayload == callFailed.notificationPayload;
        }

        public final int getNotificationPayload() {
            return this.notificationPayload;
        }

        public final NotificationType getNotificationType() {
            return this.notificationType;
        }

        public int hashCode() {
            return Integer.hashCode(this.notificationPayload) + (this.notificationType.hashCode() * 31);
        }

        public String toString() {
            return "CallFailed(notificationType=" + this.notificationType + ", notificationPayload=" + this.notificationPayload + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CallSupportInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$CallInitiated;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent;", "queueTimeMinutes", "", "<init>", "(J)V", "getQueueTimeMinutes", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CallInitiated extends CallSupportEvent {
        public static final int $stable = 0;
        private final long queueTimeMinutes;

        public CallInitiated(long j2) {
            super(null);
            this.queueTimeMinutes = j2;
        }

        public static /* synthetic */ CallInitiated copy$default(CallInitiated callInitiated, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = callInitiated.queueTimeMinutes;
            }
            return callInitiated.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getQueueTimeMinutes() {
            return this.queueTimeMinutes;
        }

        public final CallInitiated copy(long queueTimeMinutes) {
            return new CallInitiated(queueTimeMinutes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CallInitiated) && this.queueTimeMinutes == ((CallInitiated) other).queueTimeMinutes;
        }

        public final long getQueueTimeMinutes() {
            return this.queueTimeMinutes;
        }

        public int hashCode() {
            return Long.hashCode(this.queueTimeMinutes);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.queueTimeMinutes, "CallInitiated(queueTimeMinutes=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CallSupportInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent$Complete;", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends CallSupportEvent {
        public static final int $stable = 0;
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    private CallSupportEvent() {
    }

    public /* synthetic */ CallSupportEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
