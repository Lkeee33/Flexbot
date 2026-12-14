package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f206b;

    public Q(String packetData, String customerSystemId) {
        Intrinsics.checkNotNullParameter(packetData, "packetData");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f205a = packetData;
        this.f206b = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q2 = (Q) obj;
        return Intrinsics.areEqual(this.f205a, q2.f205a) && Intrinsics.areEqual(this.f206b, q2.f206b);
    }

    public final int hashCode() {
        return this.f206b.hashCode() + (this.f205a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("LockReadAuditTrailDataEntity(packetData=", this.f205a, ", customerSystemId=", this.f206b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
