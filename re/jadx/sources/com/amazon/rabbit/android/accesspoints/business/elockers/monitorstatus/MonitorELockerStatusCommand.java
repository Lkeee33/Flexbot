package com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand;", "", "<init>", "()V", "DisconnectThrowable", "ReconnectThrowable", "TimeOutNotification", "CloseTimeOutDialog", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$CloseTimeOutDialog;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$DisconnectThrowable;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$ReconnectThrowable;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$TimeOutNotification;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MonitorELockerStatusCommand {

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$CloseTimeOutDialog;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseTimeOutDialog extends MonitorELockerStatusCommand {
        public static final CloseTimeOutDialog INSTANCE = new CloseTimeOutDialog();

        private CloseTimeOutDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$DisconnectThrowable;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisconnectThrowable extends MonitorELockerStatusCommand {
        public static final DisconnectThrowable INSTANCE = new DisconnectThrowable();

        private DisconnectThrowable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$ReconnectThrowable;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReconnectThrowable extends MonitorELockerStatusCommand {
        public static final ReconnectThrowable INSTANCE = new ReconnectThrowable();

        private ReconnectThrowable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand$TimeOutNotification;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusCommand;", "timeRemaining", "", "<init>", "(J)V", "getTimeRemaining", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TimeOutNotification extends MonitorELockerStatusCommand {
        private final long timeRemaining;

        public TimeOutNotification(long j2) {
            super(null);
            this.timeRemaining = j2;
        }

        public static /* synthetic */ TimeOutNotification copy$default(TimeOutNotification timeOutNotification, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = timeOutNotification.timeRemaining;
            }
            return timeOutNotification.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimeRemaining() {
            return this.timeRemaining;
        }

        public final TimeOutNotification copy(long timeRemaining) {
            return new TimeOutNotification(timeRemaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimeOutNotification) && this.timeRemaining == ((TimeOutNotification) other).timeRemaining;
        }

        public final long getTimeRemaining() {
            return this.timeRemaining;
        }

        public int hashCode() {
            return Long.hashCode(this.timeRemaining);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.timeRemaining, "TimeOutNotification(timeRemaining=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private MonitorELockerStatusCommand() {
    }

    public /* synthetic */ MonitorELockerStatusCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
