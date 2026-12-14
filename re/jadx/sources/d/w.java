package d;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7820b;

    public w(String logicalLockId, String packetData) {
        Intrinsics.checkNotNullParameter(logicalLockId, "logicalLockId");
        Intrinsics.checkNotNullParameter(packetData, "packetData");
        this.f7819a = logicalLockId;
        this.f7820b = packetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(this.f7819a, wVar.f7819a) && Intrinsics.areEqual(this.f7820b, wVar.f7820b);
    }

    public final int hashCode() {
        return this.f7820b.hashCode() + (this.f7819a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("LockProgrammingTaskModel(logicalLockId=", this.f7819a, ", packetData=", this.f7820b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
