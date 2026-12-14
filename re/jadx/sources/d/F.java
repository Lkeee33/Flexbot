package d;

import a.AbstractC0737c;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7766d;

    public F(String id, String accessPointId, String accessPointName, ArrayList accessTimes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(accessTimes, "accessTimes");
        this.f7763a = id;
        this.f7764b = accessPointId;
        this.f7765c = accessPointName;
        this.f7766d = accessTimes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f2 = (F) obj;
        return Intrinsics.areEqual(this.f7763a, f2.f7763a) && Intrinsics.areEqual(this.f7764b, f2.f7764b) && Intrinsics.areEqual(this.f7765c, f2.f7765c) && Intrinsics.areEqual(this.f7766d, f2.f7766d);
    }

    public final int hashCode() {
        return this.f7766d.hashCode() + AbstractC0737c.a(this.f7765c, AbstractC0737c.a(this.f7764b, this.f7763a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SharedAccessRights(id=", this.f7763a, ", accessPointId=", this.f7764b, ", accessPointName=");
        sbM.append(this.f7765c);
        sbM.append(", accessTimes=");
        sbM.append(this.f7766d);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
