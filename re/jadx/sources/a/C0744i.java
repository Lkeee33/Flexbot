package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0744i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f269j;

    public C0744i(String customerSystemUserId, String customerSystemId, String customerSystemName, String str, String str2, String str3, String str4, String str5, String str6, List keys) {
        Intrinsics.checkNotNullParameter(customerSystemUserId, "customerSystemUserId");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(customerSystemName, "customerSystemName");
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.f260a = customerSystemUserId;
        this.f261b = customerSystemId;
        this.f262c = customerSystemName;
        this.f263d = str;
        this.f264e = str2;
        this.f265f = str3;
        this.f266g = str4;
        this.f267h = str5;
        this.f268i = str6;
        this.f269j = keys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0744i)) {
            return false;
        }
        C0744i c0744i = (C0744i) obj;
        return Intrinsics.areEqual(this.f260a, c0744i.f260a) && Intrinsics.areEqual(this.f261b, c0744i.f261b) && Intrinsics.areEqual(this.f262c, c0744i.f262c) && Intrinsics.areEqual(this.f263d, c0744i.f263d) && Intrinsics.areEqual(this.f264e, c0744i.f264e) && Intrinsics.areEqual(this.f265f, c0744i.f265f) && Intrinsics.areEqual(this.f266g, c0744i.f266g) && Intrinsics.areEqual(this.f267h, c0744i.f267h) && Intrinsics.areEqual(this.f268i, c0744i.f268i) && Intrinsics.areEqual(this.f269j, c0744i.f269j);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f262c, AbstractC0737c.a(this.f261b, this.f260a.hashCode() * 31, 31), 31);
        String str = this.f263d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f264e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f265f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f266g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f267h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f268i;
        return this.f269j.hashCode() + ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CustomerSystemDataEntity(customerSystemUserId=", this.f260a, ", customerSystemId=", this.f261b, ", customerSystemName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.f262c, ", firstName=", this.f263d, ", lastName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.f264e, ", phoneNumber=", this.f265f, ", email=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.f266g, ", language=", this.f267h, ", state=");
        return Z$$ExternalSyntheticOutline0.m(this.f268i, ", keys=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, this.f269j);
    }
}
