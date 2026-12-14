package com.amazon.rabbit.android.accesspoints.business.elockers.disconnectelocker;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisconnectELockerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/disconnectelocker/DisconnectELockerContract;", "", "disconnectType", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/disconnectelocker/DisconnectELockerType;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/disconnectelocker/DisconnectELockerType;)V", "getDisconnectType", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/disconnectelocker/DisconnectELockerType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisconnectELockerContract {
    private final DisconnectELockerType disconnectType;

    public DisconnectELockerContract(DisconnectELockerType disconnectType) {
        Intrinsics.checkNotNullParameter(disconnectType, "disconnectType");
        this.disconnectType = disconnectType;
    }

    public static /* synthetic */ DisconnectELockerContract copy$default(DisconnectELockerContract disconnectELockerContract, DisconnectELockerType disconnectELockerType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            disconnectELockerType = disconnectELockerContract.disconnectType;
        }
        return disconnectELockerContract.copy(disconnectELockerType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DisconnectELockerType getDisconnectType() {
        return this.disconnectType;
    }

    public final DisconnectELockerContract copy(DisconnectELockerType disconnectType) {
        Intrinsics.checkNotNullParameter(disconnectType, "disconnectType");
        return new DisconnectELockerContract(disconnectType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DisconnectELockerContract) && this.disconnectType == ((DisconnectELockerContract) other).disconnectType;
    }

    public final DisconnectELockerType getDisconnectType() {
        return this.disconnectType;
    }

    public int hashCode() {
        return this.disconnectType.hashCode();
    }

    public String toString() {
        return "DisconnectELockerContract(disconnectType=" + this.disconnectType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
