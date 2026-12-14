package d;

import a.AbstractC0737c;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7776d;

    public H(String privateRoleId, String name, String privatePremisesId, ArrayList accesses) {
        Intrinsics.checkNotNullParameter(privateRoleId, "privateRoleId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(privatePremisesId, "privatePremisesId");
        Intrinsics.checkNotNullParameter(accesses, "accesses");
        this.f7773a = privateRoleId;
        this.f7774b = name;
        this.f7775c = privatePremisesId;
        this.f7776d = accesses;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h2 = (H) obj;
        return Intrinsics.areEqual(this.f7773a, h2.f7773a) && Intrinsics.areEqual(this.f7774b, h2.f7774b) && Intrinsics.areEqual(this.f7775c, h2.f7775c) && Intrinsics.areEqual(this.f7776d, h2.f7776d);
    }

    public final int hashCode() {
        return this.f7776d.hashCode() + AbstractC0737c.a(this.f7775c, AbstractC0737c.a(this.f7774b, this.f7773a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ShareableAccessRightModel(privateRoleId=", this.f7773a, ", name=", this.f7774b, ", privatePremisesId=");
        sbM.append(this.f7775c);
        sbM.append(", accesses=");
        sbM.append(this.f7776d);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
