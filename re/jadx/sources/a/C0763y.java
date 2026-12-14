package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0763y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f311e;

    public C0763y(String customerSystemId, String customerSystemUserId, String region, String userId, String customerSystemName) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(customerSystemUserId, "customerSystemUserId");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(customerSystemName, "customerSystemName");
        this.f307a = customerSystemId;
        this.f308b = customerSystemUserId;
        this.f309c = region;
        this.f310d = userId;
        this.f311e = customerSystemName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0763y)) {
            return false;
        }
        C0763y c0763y = (C0763y) obj;
        return Intrinsics.areEqual(this.f307a, c0763y.f307a) && Intrinsics.areEqual(this.f308b, c0763y.f308b) && Intrinsics.areEqual(this.f309c, c0763y.f309c) && Intrinsics.areEqual(this.f310d, c0763y.f310d) && Intrinsics.areEqual(this.f311e, c0763y.f311e);
    }

    public final int hashCode() {
        return this.f311e.hashCode() + AbstractC0737c.a(this.f310d, AbstractC0737c.a(this.f309c, AbstractC0737c.a(this.f308b, this.f307a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CustomerSystemEntity(customerSystemId=", this.f307a, ", customerSystemUserId=", this.f308b, ", region=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.f309c, ", userId=", this.f310d, ", customerSystemName=");
        return G$$ExternalSyntheticOutline0.m(sbM, this.f311e, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
