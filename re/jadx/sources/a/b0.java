package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import i.C3400c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3400c f246h;

    public b0(String shareId, String roleId, String email, String nickname, String sharedBy, String status, List accessRights, C3400c c3400c) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(sharedBy, "sharedBy");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(accessRights, "accessRights");
        this.f239a = shareId;
        this.f240b = roleId;
        this.f241c = email;
        this.f242d = nickname;
        this.f243e = sharedBy;
        this.f244f = status;
        this.f245g = accessRights;
        this.f246h = c3400c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.areEqual(this.f239a, b0Var.f239a) && Intrinsics.areEqual(this.f240b, b0Var.f240b) && Intrinsics.areEqual(this.f241c, b0Var.f241c) && Intrinsics.areEqual(this.f242d, b0Var.f242d) && Intrinsics.areEqual(this.f243e, b0Var.f243e) && Intrinsics.areEqual(this.f244f, b0Var.f244f) && Intrinsics.areEqual(this.f245g, b0Var.f245g) && Intrinsics.areEqual(this.f246h, b0Var.f246h);
    }

    public final int hashCode() {
        int iA = B.a(this.f245g, AbstractC0737c.a(this.f244f, AbstractC0737c.a(this.f243e, AbstractC0737c.a(this.f242d, AbstractC0737c.a(this.f241c, AbstractC0737c.a(this.f240b, this.f239a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        C3400c c3400c = this.f246h;
        return iA + (c3400c == null ? 0 : c3400c.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SharedAccessEntity(shareId=", this.f239a, ", roleId=", this.f240b, ", email=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.f241c, ", nickname=", this.f242d, ", sharedBy=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.f243e, ", status=", this.f244f, ", accessRights=");
        sbM.append(this.f245g);
        sbM.append(", validityPeriod=");
        sbM.append(this.f246h);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
