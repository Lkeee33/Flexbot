package com.amazon.rabbitjjandroid.interfaces;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectedDevicesSyncDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult$Failure;", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult$Success;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConnectedDevicesSyncResult {

    /* JADX INFO: compiled from: ConnectedDevicesSyncDelegate.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult$Failure;", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult;", "reason", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncFailureReason;", "<init>", "(Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncFailureReason;)V", "getReason", "()Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncFailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure extends ConnectedDevicesSyncResult {
        private final ConnectedDevicesSyncFailureReason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(ConnectedDevicesSyncFailureReason reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, ConnectedDevicesSyncFailureReason connectedDevicesSyncFailureReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                connectedDevicesSyncFailureReason = failure.reason;
            }
            return failure.copy(connectedDevicesSyncFailureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConnectedDevicesSyncFailureReason getReason() {
            return this.reason;
        }

        public final Failure copy(ConnectedDevicesSyncFailureReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failure(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && this.reason == ((Failure) other).reason;
        }

        public final ConnectedDevicesSyncFailureReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Failure(reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ConnectedDevicesSyncDelegate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult$Success;", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesSyncResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends ConnectedDevicesSyncResult {
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return 1643808127;
        }

        public String toString() {
            return CommunicationMetricFailedReason.SUCCESS;
        }
    }

    private ConnectedDevicesSyncResult() {
    }

    public /* synthetic */ ConnectedDevicesSyncResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
