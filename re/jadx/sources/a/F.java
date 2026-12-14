package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f183f;

    public F(String keyId, String logicalKeyId, String customerSystemId, int i2, long j2, long j3) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(logicalKeyId, "logicalKeyId");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f178a = keyId;
        this.f179b = logicalKeyId;
        this.f180c = customerSystemId;
        this.f181d = i2;
        this.f182e = j2;
        this.f183f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f2 = (F) obj;
        return Intrinsics.areEqual(this.f178a, f2.f178a) && Intrinsics.areEqual(this.f179b, f2.f179b) && Intrinsics.areEqual(this.f180c, f2.f180c) && this.f181d == f2.f181d && this.f182e == f2.f182e && this.f183f == f2.f183f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f183f) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.f181d, AbstractC0737c.a(this.f180c, AbstractC0737c.a(this.f179b, this.f178a.hashCode() * 31, 31), 31), 31), 31, this.f182e);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("KeyPacketEntity(keyId=", this.f178a, ", logicalKeyId=", this.f179b, ", customerSystemId=");
        F$$ExternalSyntheticOutline3.m(this.f181d, this.f180c, ", expirationTime=", ", timeDiff=", sbM);
        sbM.append(this.f182e);
        return F$$ExternalSyntheticOutline2.m(this.f183f, ", keyRefreshTimeStamp=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
