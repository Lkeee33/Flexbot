package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f189c;

    public H(String serialNumber, String packet, String customerSystemId) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(packet, "packet");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f187a = serialNumber;
        this.f188b = packet;
        this.f189c = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h2 = (H) obj;
        return Intrinsics.areEqual(this.f187a, h2.f187a) && Intrinsics.areEqual(this.f188b, h2.f188b) && Intrinsics.areEqual(this.f189c, h2.f189c);
    }

    public final int hashCode() {
        return this.f189c.hashCode() + AbstractC0737c.a(this.f188b, this.f187a.hashCode() * 31, 31);
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("LockProgrammingAckDataEntity(serialNumber=", this.f187a, ", packet=", this.f188b, ", customerSystemId="), this.f189c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
