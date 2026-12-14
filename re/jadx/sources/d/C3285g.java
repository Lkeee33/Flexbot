package d;

import a.AbstractC0737c;
import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3285g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7795d;

    public C3285g(String customerSystemId, String customerSystemName, String csUserId, String region) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(customerSystemName, "customerSystemName");
        Intrinsics.checkNotNullParameter(csUserId, "csUserId");
        Intrinsics.checkNotNullParameter(region, "region");
        this.f7792a = customerSystemId;
        this.f7793b = customerSystemName;
        this.f7794c = csUserId;
        this.f7795d = region;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3285g)) {
            return false;
        }
        C3285g c3285g = (C3285g) obj;
        return Intrinsics.areEqual(this.f7792a, c3285g.f7792a) && Intrinsics.areEqual(this.f7793b, c3285g.f7793b) && Intrinsics.areEqual(this.f7794c, c3285g.f7794c) && Intrinsics.areEqual(this.f7795d, c3285g.f7795d);
    }

    public final int hashCode() {
        return this.f7795d.hashCode() + AbstractC0737c.a(this.f7794c, AbstractC0737c.a(this.f7793b, this.f7792a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("CustomerSystemModel(customerSystemId=", this.f7792a, ", customerSystemName=", this.f7793b, ", csUserId="), this.f7794c, ", region=", this.f7795d, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
