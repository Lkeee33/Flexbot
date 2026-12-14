package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3279a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f7779b;

    public C3279a(String roleId, ArrayList accessRights) {
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(accessRights, "accessRights");
        this.f7778a = roleId;
        this.f7779b = accessRights;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3279a)) {
            return false;
        }
        C3279a c3279a = (C3279a) obj;
        return Intrinsics.areEqual(this.f7778a, c3279a.f7778a) && Intrinsics.areEqual(this.f7779b, c3279a.f7779b);
    }

    public final int hashCode() {
        return this.f7779b.hashCode() + (this.f7778a.hashCode() * 31);
    }

    public final String toString() {
        return "AccessDataModel(roleId=" + this.f7778a + ", accessRights=" + this.f7779b + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
