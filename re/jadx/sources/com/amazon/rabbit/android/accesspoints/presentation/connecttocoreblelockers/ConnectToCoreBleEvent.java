package com.amazon.rabbit.android.accesspoints.presentation.connecttocoreblelockers;

import com.amazon.rabbit.android.accesspoints.data.coreblelockers.CoreBleConnectionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "", "<init>", "()V", "OnConnecting", "StatusChanged", "TroubleshootClicked", "RetryClicked", "UseScannerClicked", "CheckInFailed", "CheckInSucceeded", "Complete", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$CheckInFailed;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$CheckInSucceeded;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$OnConnecting;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$RetryClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$StatusChanged;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$TroubleshootClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$UseScannerClicked;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConnectToCoreBleEvent {

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$CheckInFailed;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckInFailed extends ConnectToCoreBleEvent {
        public static final CheckInFailed INSTANCE = new CheckInFailed();

        private CheckInFailed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$CheckInSucceeded;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckInSucceeded extends ConnectToCoreBleEvent {
        public static final CheckInSucceeded INSTANCE = new CheckInSucceeded();

        private CheckInSucceeded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "result", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleResult;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleResult;)V", "getResult", "()Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ConnectToCoreBleEvent {
        private final ConnectToCoreBleResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ConnectToCoreBleResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ConnectToCoreBleResult connectToCoreBleResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                connectToCoreBleResult = complete.result;
            }
            return complete.copy(connectToCoreBleResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConnectToCoreBleResult getResult() {
            return this.result;
        }

        public final Complete copy(ConnectToCoreBleResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ConnectToCoreBleResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$OnConnecting;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConnecting extends ConnectToCoreBleEvent {
        public static final OnConnecting INSTANCE = new OnConnecting();

        private OnConnecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$RetryClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetryClicked extends ConnectToCoreBleEvent {
        public static final RetryClicked INSTANCE = new RetryClicked();

        private RetryClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$StatusChanged;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "status", "Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConnectionStatus;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConnectionStatus;)V", "getStatus", "()Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConnectionStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StatusChanged extends ConnectToCoreBleEvent {
        private final CoreBleConnectionStatus status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusChanged(CoreBleConnectionStatus status) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
        }

        public static /* synthetic */ StatusChanged copy$default(StatusChanged statusChanged, CoreBleConnectionStatus coreBleConnectionStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                coreBleConnectionStatus = statusChanged.status;
            }
            return statusChanged.copy(coreBleConnectionStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CoreBleConnectionStatus getStatus() {
            return this.status;
        }

        public final StatusChanged copy(CoreBleConnectionStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new StatusChanged(status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StatusChanged) && this.status == ((StatusChanged) other).status;
        }

        public final CoreBleConnectionStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        public String toString() {
            return "StatusChanged(status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$TroubleshootClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TroubleshootClicked extends ConnectToCoreBleEvent {
        public static final TroubleshootClicked INSTANCE = new TroubleshootClicked();

        private TroubleshootClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent$UseScannerClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UseScannerClicked extends ConnectToCoreBleEvent {
        public static final UseScannerClicked INSTANCE = new UseScannerClicked();

        private UseScannerClicked() {
            super(null);
        }
    }

    private ConnectToCoreBleEvent() {
    }

    public /* synthetic */ ConnectToCoreBleEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
