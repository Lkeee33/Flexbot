package d;

import a.AbstractC0737c;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f7770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f7771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7772f;

    public G(String shareId, String email, String nickname, r shareStatus, ArrayList accessRights, boolean z2) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(shareStatus, "shareStatus");
        Intrinsics.checkNotNullParameter(accessRights, "accessRights");
        this.f7767a = shareId;
        this.f7768b = email;
        this.f7769c = nickname;
        this.f7770d = shareStatus;
        this.f7771e = accessRights;
        this.f7772f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g2 = (G) obj;
        return Intrinsics.areEqual(this.f7767a, g2.f7767a) && Intrinsics.areEqual(this.f7768b, g2.f7768b) && Intrinsics.areEqual(this.f7769c, g2.f7769c) && this.f7770d == g2.f7770d && Intrinsics.areEqual(this.f7771e, g2.f7771e) && this.f7772f == g2.f7772f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7772f) + ((this.f7771e.hashCode() + ((this.f7770d.hashCode() + AbstractC0737c.a(this.f7769c, AbstractC0737c.a(this.f7768b, this.f7767a.hashCode() * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ShareAccessRightsModel(shareId=", this.f7767a, ", email=", this.f7768b, ", nickname=");
        sbM.append(this.f7769c);
        sbM.append(", shareStatus=");
        sbM.append(this.f7770d);
        sbM.append(", accessRights=");
        sbM.append(this.f7771e);
        sbM.append(", isSharedByMe=");
        sbM.append(this.f7772f);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
