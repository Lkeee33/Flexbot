package d;

import a.AbstractC0737c;
import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f7818c;

    public u(String keyId, String type, List roleIds) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(roleIds, "roleIds");
        this.f7816a = keyId;
        this.f7817b = type;
        this.f7818c = roleIds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.areEqual(this.f7816a, uVar.f7816a) && Intrinsics.areEqual(this.f7817b, uVar.f7817b) && Intrinsics.areEqual(this.f7818c, uVar.f7818c);
    }

    public final int hashCode() {
        return this.f7818c.hashCode() + AbstractC0737c.a(this.f7817b, this.f7816a.hashCode() * 31, 31);
    }

    public final String toString() {
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("KeyDataModel(keyId=", this.f7816a, ", type=", this.f7817b, ", roleIds="), this.f7818c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
