package d;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3287i extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7798b;

    public C3287i(String customerSystemId, String deviceName) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.f7797a = customerSystemId;
        this.f7798b = deviceName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3287i)) {
            return false;
        }
        C3287i c3287i = (C3287i) obj;
        return Intrinsics.areEqual(this.f7797a, c3287i.f7797a) && Intrinsics.areEqual(this.f7798b, c3287i.f7798b);
    }

    public final int hashCode() {
        return this.f7798b.hashCode() + (this.f7797a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("OtherDeviceRegistered(customerSystemId=", this.f7797a, ", deviceName=", this.f7798b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
