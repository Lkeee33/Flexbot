package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import d.EnumC3282d;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0739e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EnumC3282d f252d;

    public C0739e(String serialNumber, String packet, String customerSystemId, EnumC3282d type) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(packet, "packet");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f249a = serialNumber;
        this.f250b = packet;
        this.f251c = customerSystemId;
        this.f252d = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0739e)) {
            return false;
        }
        C0739e c0739e = (C0739e) obj;
        return Intrinsics.areEqual(this.f249a, c0739e.f249a) && Intrinsics.areEqual(this.f250b, c0739e.f250b) && Intrinsics.areEqual(this.f251c, c0739e.f251c) && this.f252d == c0739e.f252d;
    }

    public final int hashCode() {
        return this.f252d.hashCode() + AbstractC0737c.a(this.f251c, AbstractC0737c.a(this.f250b, this.f249a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AuditTrailEntity(serialNumber=", this.f249a, ", packet=", this.f250b, ", customerSystemId=");
        sbM.append(this.f251c);
        sbM.append(", type=");
        sbM.append(this.f252d);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
