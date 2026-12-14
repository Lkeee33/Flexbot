package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f237d;

    public Z(String privateRoleId, String name, String privatePremisesId, List accesses) {
        Intrinsics.checkNotNullParameter(privateRoleId, "privateRoleId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(privatePremisesId, "privatePremisesId");
        Intrinsics.checkNotNullParameter(accesses, "accesses");
        this.f234a = privateRoleId;
        this.f235b = name;
        this.f236c = privatePremisesId;
        this.f237d = accesses;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z2 = (Z) obj;
        return Intrinsics.areEqual(this.f234a, z2.f234a) && Intrinsics.areEqual(this.f235b, z2.f235b) && Intrinsics.areEqual(this.f236c, z2.f236c) && Intrinsics.areEqual(this.f237d, z2.f237d);
    }

    public final int hashCode() {
        return this.f237d.hashCode() + AbstractC0737c.a(this.f236c, AbstractC0737c.a(this.f235b, this.f234a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return Z$$ExternalSyntheticOutline0.m(this.f236c, ", accesses=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("ShareableAccessRightsEntity(privateRoleId=", this.f234a, ", name=", this.f235b, ", privatePremisesId="), this.f237d);
    }
}
