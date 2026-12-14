package d;

import a.AbstractC0737c;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f7744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f7746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f7749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f7750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C f7751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f7752j;

    public D(String roleId, q type, String name, x xVar, String customerSystemName, String customerSystemId, List linkedRoleIds, ArrayList keyIds, C permissions, ArrayList accessPoints) {
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(customerSystemName, "customerSystemName");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(linkedRoleIds, "linkedRoleIds");
        Intrinsics.checkNotNullParameter(keyIds, "keyIds");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
        this.f7743a = roleId;
        this.f7744b = type;
        this.f7745c = name;
        this.f7746d = xVar;
        this.f7747e = customerSystemName;
        this.f7748f = customerSystemId;
        this.f7749g = linkedRoleIds;
        this.f7750h = keyIds;
        this.f7751i = permissions;
        this.f7752j = accessPoints;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d2 = (D) obj;
        return Intrinsics.areEqual(this.f7743a, d2.f7743a) && this.f7744b == d2.f7744b && Intrinsics.areEqual(this.f7745c, d2.f7745c) && Intrinsics.areEqual(this.f7746d, d2.f7746d) && Intrinsics.areEqual(this.f7747e, d2.f7747e) && Intrinsics.areEqual(this.f7748f, d2.f7748f) && Intrinsics.areEqual(this.f7749g, d2.f7749g) && Intrinsics.areEqual(this.f7750h, d2.f7750h) && Intrinsics.areEqual(this.f7751i, d2.f7751i) && Intrinsics.areEqual(this.f7752j, d2.f7752j);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f7745c, (this.f7744b.hashCode() + (this.f7743a.hashCode() * 31)) * 31, 31);
        x xVar = this.f7746d;
        return this.f7752j.hashCode() + ((this.f7751i.hashCode() + a.B.a(this.f7750h, a.B.a(this.f7749g, AbstractC0737c.a(this.f7748f, AbstractC0737c.a(this.f7747e, (iA + (xVar == null ? 0 : xVar.hashCode())) * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoleDataModel(roleId=");
        sb.append(this.f7743a);
        sb.append(", type=");
        sb.append(this.f7744b);
        sb.append(", name=");
        sb.append(this.f7745c);
        sb.append(", premises=");
        sb.append(this.f7746d);
        sb.append(", customerSystemName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.f7747e, ", customerSystemId=", this.f7748f, ", linkedRoleIds=");
        sb.append(this.f7749g);
        sb.append(", keyIds=");
        sb.append(this.f7750h);
        sb.append(", permissions=");
        sb.append(this.f7751i);
        sb.append(", accessPoints=");
        sb.append(this.f7752j);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
