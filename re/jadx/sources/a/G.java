package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f186c;

    public G(String serialNumber, String type, String customerSystemId) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f184a = serialNumber;
        this.f185b = type;
        this.f186c = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g2 = (G) obj;
        return Intrinsics.areEqual(this.f184a, g2.f184a) && Intrinsics.areEqual(this.f185b, g2.f185b) && Intrinsics.areEqual(this.f186c, g2.f186c);
    }

    public final int hashCode() {
        return this.f186c.hashCode() + AbstractC0737c.a(this.f185b, this.f184a.hashCode() * 31, 31);
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("LockDataEntity(serialNumber=", this.f184a, ", type=", this.f185b, ", customerSystemId="), this.f186c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
