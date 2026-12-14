package d;

import a.AbstractC0737c;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3280b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7782c;

    public C3280b(String id, String accessPointId, String accessPointName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        this.f7780a = id;
        this.f7781b = accessPointId;
        this.f7782c = accessPointName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3280b)) {
            return false;
        }
        C3280b c3280b = (C3280b) obj;
        return Intrinsics.areEqual(this.f7780a, c3280b.f7780a) && Intrinsics.areEqual(this.f7781b, c3280b.f7781b) && Intrinsics.areEqual(this.f7782c, c3280b.f7782c);
    }

    public final int hashCode() {
        return this.f7782c.hashCode() + AbstractC0737c.a(this.f7781b, this.f7780a.hashCode() * 31, 31);
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AccessRightDataModel(id=", this.f7780a, ", accessPointId=", this.f7781b, ", accessPointName="), this.f7782c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
