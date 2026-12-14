package com.amazon.rabbitjj.bluetooth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BluetoothPairingMonitor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/bluetooth/PairingSignal;", "", "Idle", "Pairing", CommunicationMetricFailedReason.SUCCESS, "Failed", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Failed;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Idle;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Pairing;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Success;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PairingSignal {

    /* JADX INFO: compiled from: BluetoothPairingMonitor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Failed;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal;", "isDiscoverable", "", "reason", "", "<init>", "(ZI)V", "()Z", "getReason", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed implements PairingSignal {
        public static final int $stable = 0;
        public static final int REASON_UNKNOWN = -1;
        public static final int REASON_WATCHDOG_TIMEOUT = -2;
        private final boolean isDiscoverable;
        private final int reason;

        public Failed(boolean z2, int i2) {
            this.isDiscoverable = z2;
            this.reason = i2;
        }

        public /* synthetic */ Failed(boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, (i3 & 2) != 0 ? -1 : i2);
        }

        public static /* synthetic */ Failed copy$default(Failed failed, boolean z2, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z2 = failed.isDiscoverable;
            }
            if ((i3 & 2) != 0) {
                i2 = failed.reason;
            }
            return failed.copy(z2, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsDiscoverable() {
            return this.isDiscoverable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getReason() {
            return this.reason;
        }

        public final Failed copy(boolean isDiscoverable, int reason) {
            return new Failed(isDiscoverable, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.isDiscoverable == failed.isDiscoverable && this.reason == failed.reason;
        }

        public final int getReason() {
            return this.reason;
        }

        public int hashCode() {
            return Integer.hashCode(this.reason) + (Boolean.hashCode(this.isDiscoverable) * 31);
        }

        public final boolean isDiscoverable() {
            return this.isDiscoverable;
        }

        public String toString() {
            return "Failed(isDiscoverable=" + this.isDiscoverable + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BluetoothPairingMonitor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Idle;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal;", "isDiscoverable", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle implements PairingSignal {
        public static final int $stable = 0;
        private final boolean isDiscoverable;

        public Idle(boolean z2) {
            this.isDiscoverable = z2;
        }

        public static /* synthetic */ Idle copy$default(Idle idle, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = idle.isDiscoverable;
            }
            return idle.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsDiscoverable() {
            return this.isDiscoverable;
        }

        public final Idle copy(boolean isDiscoverable) {
            return new Idle(isDiscoverable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Idle) && this.isDiscoverable == ((Idle) other).isDiscoverable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isDiscoverable);
        }

        public final boolean isDiscoverable() {
            return this.isDiscoverable;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Idle(isDiscoverable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isDiscoverable);
        }
    }

    /* JADX INFO: compiled from: BluetoothPairingMonitor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Pairing;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal;", "isDiscoverable", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Pairing implements PairingSignal {
        public static final int $stable = 0;
        private final boolean isDiscoverable;

        public Pairing(boolean z2) {
            this.isDiscoverable = z2;
        }

        public static /* synthetic */ Pairing copy$default(Pairing pairing, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = pairing.isDiscoverable;
            }
            return pairing.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsDiscoverable() {
            return this.isDiscoverable;
        }

        public final Pairing copy(boolean isDiscoverable) {
            return new Pairing(isDiscoverable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Pairing) && this.isDiscoverable == ((Pairing) other).isDiscoverable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isDiscoverable);
        }

        public final boolean isDiscoverable() {
            return this.isDiscoverable;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Pairing(isDiscoverable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isDiscoverable);
        }
    }

    /* JADX INFO: compiled from: BluetoothPairingMonitor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/bluetooth/PairingSignal$Success;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements PairingSignal {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return 862892878;
        }

        public String toString() {
            return CommunicationMetricFailedReason.SUCCESS;
        }
    }
}
