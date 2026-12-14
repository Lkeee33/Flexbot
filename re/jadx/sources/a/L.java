package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f196f;

    public L(String serialNumber, Integer num, String str, String str2, boolean z2, String customerSystemId) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f191a = serialNumber;
        this.f192b = num;
        this.f193c = str;
        this.f194d = str2;
        this.f195e = z2;
        this.f196f = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l2 = (L) obj;
        return Intrinsics.areEqual(this.f191a, l2.f191a) && Intrinsics.areEqual(this.f192b, l2.f192b) && Intrinsics.areEqual(this.f193c, l2.f193c) && Intrinsics.areEqual(this.f194d, l2.f194d) && this.f195e == l2.f195e && Intrinsics.areEqual(this.f196f, l2.f196f);
    }

    public final int hashCode() {
        int iHashCode = this.f191a.hashCode() * 31;
        Integer num = this.f192b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f193c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f194d;
        return this.f196f.hashCode() + J.a(this.f195e, (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LockProgrammingDataEntity(serialNumber=");
        sb.append(this.f191a);
        sb.append(", versionNumber=");
        sb.append(this.f192b);
        sb.append(", packetData=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.f193c, ", lLockId=", this.f194d, ", readAuditTrail=");
        return L$$ExternalSyntheticOutline0.m(", customerSystemId=", this.f196f, CrashDetailKeys.CLOSED_PARENTHESIS, sb, this.f195e);
    }
}
