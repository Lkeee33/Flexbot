package com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerConnectionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.presenttimeoutdialog.PresentTimeOutDialogAction;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.START, "SessionTimeout", "StatusChanged", "TimeOutDialogClosed", "DisconnectedDialogClosed", "CloseTimeOutDialog", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$CloseTimeOutDialog;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$DisconnectedDialogClosed;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$SessionTimeout;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$Start;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$StatusChanged;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$TimeOutDialogClosed;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MonitorELockerStatusEvent {

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$CloseTimeOutDialog;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseTimeOutDialog extends MonitorELockerStatusEvent {
        public static final CloseTimeOutDialog INSTANCE = new CloseTimeOutDialog();

        private CloseTimeOutDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$DisconnectedDialogClosed;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisconnectedDialogClosed extends MonitorELockerStatusEvent {
        public static final DisconnectedDialogClosed INSTANCE = new DisconnectedDialogClosed();

        private DisconnectedDialogClosed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$SessionTimeout;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent;", "timeRemaining", "", "<init>", "(I)V", "getTimeRemaining", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SessionTimeout extends MonitorELockerStatusEvent {
        private final int timeRemaining;

        public SessionTimeout(int i2) {
            super(null);
            this.timeRemaining = i2;
        }

        public static /* synthetic */ SessionTimeout copy$default(SessionTimeout sessionTimeout, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = sessionTimeout.timeRemaining;
            }
            return sessionTimeout.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTimeRemaining() {
            return this.timeRemaining;
        }

        public final SessionTimeout copy(int timeRemaining) {
            return new SessionTimeout(timeRemaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SessionTimeout) && this.timeRemaining == ((SessionTimeout) other).timeRemaining;
        }

        public final int getTimeRemaining() {
            return this.timeRemaining;
        }

        public int hashCode() {
            return Integer.hashCode(this.timeRemaining);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.timeRemaining, "SessionTimeout(timeRemaining=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$Start;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Start extends MonitorELockerStatusEvent {
        public static final Start INSTANCE = new Start();

        private Start() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$StatusChanged;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent;", "status", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;)V", "getStatus", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StatusChanged extends MonitorELockerStatusEvent {
        private final ELockerConnectionStatus status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusChanged(ELockerConnectionStatus status) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
        }

        public static /* synthetic */ StatusChanged copy$default(StatusChanged statusChanged, ELockerConnectionStatus eLockerConnectionStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                eLockerConnectionStatus = statusChanged.status;
            }
            return statusChanged.copy(eLockerConnectionStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ELockerConnectionStatus getStatus() {
            return this.status;
        }

        public final StatusChanged copy(ELockerConnectionStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new StatusChanged(status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StatusChanged) && this.status == ((StatusChanged) other).status;
        }

        public final ELockerConnectionStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        public String toString() {
            return "StatusChanged(status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent$TimeOutDialogClosed;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusEvent;", "action", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;", "<init>", "(Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;)V", "getAction", "()Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TimeOutDialogClosed extends MonitorELockerStatusEvent {
        private final PresentTimeOutDialogAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeOutDialogClosed(PresentTimeOutDialogAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ TimeOutDialogClosed copy$default(TimeOutDialogClosed timeOutDialogClosed, PresentTimeOutDialogAction presentTimeOutDialogAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                presentTimeOutDialogAction = timeOutDialogClosed.action;
            }
            return timeOutDialogClosed.copy(presentTimeOutDialogAction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PresentTimeOutDialogAction getAction() {
            return this.action;
        }

        public final TimeOutDialogClosed copy(PresentTimeOutDialogAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new TimeOutDialogClosed(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimeOutDialogClosed) && this.action == ((TimeOutDialogClosed) other).action;
        }

        public final PresentTimeOutDialogAction getAction() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "TimeOutDialogClosed(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private MonitorELockerStatusEvent() {
    }

    public /* synthetic */ MonitorELockerStatusEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
