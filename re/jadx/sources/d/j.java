package d;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class j extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7800b;

    public j(String customerSystemId, String deviceName) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.f7799a = customerSystemId;
        this.f7800b = deviceName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f7799a, jVar.f7799a) && Intrinsics.areEqual(this.f7800b, jVar.f7800b);
    }

    public final int hashCode() {
        return this.f7800b.hashCode() + (this.f7799a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("Registered(customerSystemId=", this.f7799a, ", deviceName=", this.f7800b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
