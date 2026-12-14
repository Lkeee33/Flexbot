package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f176g;

    public D(String keyPacketId, String keyId, String keyPacketContent, List serialNumbers, String packetValidFrom, String packetValidTo, List accessTimes) {
        Intrinsics.checkNotNullParameter(keyPacketId, "keyPacketId");
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(keyPacketContent, "keyPacketContent");
        Intrinsics.checkNotNullParameter(serialNumbers, "serialNumbers");
        Intrinsics.checkNotNullParameter(packetValidFrom, "packetValidFrom");
        Intrinsics.checkNotNullParameter(packetValidTo, "packetValidTo");
        Intrinsics.checkNotNullParameter(accessTimes, "accessTimes");
        this.f170a = keyPacketId;
        this.f171b = keyId;
        this.f172c = keyPacketContent;
        this.f173d = serialNumbers;
        this.f174e = packetValidFrom;
        this.f175f = packetValidTo;
        this.f176g = accessTimes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d2 = (D) obj;
        return Intrinsics.areEqual(this.f170a, d2.f170a) && Intrinsics.areEqual(this.f171b, d2.f171b) && Intrinsics.areEqual(this.f172c, d2.f172c) && Intrinsics.areEqual(this.f173d, d2.f173d) && Intrinsics.areEqual(this.f174e, d2.f174e) && Intrinsics.areEqual(this.f175f, d2.f175f) && Intrinsics.areEqual(this.f176g, d2.f176g);
    }

    public final int hashCode() {
        return this.f176g.hashCode() + AbstractC0737c.a(this.f175f, AbstractC0737c.a(this.f174e, B.a(this.f173d, AbstractC0737c.a(this.f172c, AbstractC0737c.a(this.f171b, this.f170a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("KeyPacketDataEntity(keyPacketId=", this.f170a, ", keyId=", this.f171b, ", keyPacketContent=");
        D$$ExternalSyntheticOutline1.m(this.f172c, ", serialNumbers=", ", packetValidFrom=", sbM, this.f173d);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.f174e, ", packetValidTo=", this.f175f, ", accessTimes=");
        return D$$ExternalSyntheticOutline0.m(sbM, this.f176g, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
