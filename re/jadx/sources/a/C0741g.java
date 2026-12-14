package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import d.C3283e;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0741g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f259f;

    public C0741g(String blocklistId, int i2, int i3, String fullPacket, String incrementPacket, String customerSystemId) {
        Intrinsics.checkNotNullParameter(blocklistId, "blocklistId");
        Intrinsics.checkNotNullParameter(fullPacket, "fullPacket");
        Intrinsics.checkNotNullParameter(incrementPacket, "incrementPacket");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f254a = blocklistId;
        this.f255b = i2;
        this.f256c = i3;
        this.f257d = fullPacket;
        this.f258e = incrementPacket;
        this.f259f = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0741g)) {
            return false;
        }
        C0741g c0741g = (C0741g) obj;
        return Intrinsics.areEqual(this.f254a, c0741g.f254a) && this.f255b == c0741g.f255b && this.f256c == c0741g.f256c && Intrinsics.areEqual(this.f257d, c0741g.f257d) && Intrinsics.areEqual(this.f258e, c0741g.f258e) && Intrinsics.areEqual(this.f259f, c0741g.f259f);
    }

    public final int hashCode() {
        return this.f259f.hashCode() + AbstractC0737c.a(this.f258e, AbstractC0737c.a(this.f257d, F$$ExternalSyntheticOutline0.m(this.f256c, F$$ExternalSyntheticOutline0.m(this.f255b, this.f254a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BlocklistDataEntity(blocklistId=", C3283e.a(this.f254a), ", keyBlockingGroupId=", d.t.a(this.f255b), ", version=");
        g$$ExternalSyntheticOutline1.m(this.f256c, ", fullPacket=", this.f257d, ", incrementPacket=", sbM);
        return C0742g$$ExternalSyntheticOutline0.m(sbM, this.f258e, ", customerSystemId=", this.f259f, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
