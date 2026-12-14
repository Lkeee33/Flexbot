package d;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7740b;

    public B(String id, String type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f7739a = id;
        this.f7740b = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b2 = (B) obj;
        return Intrinsics.areEqual(this.f7739a, b2.f7739a) && Intrinsics.areEqual(this.f7740b, b2.f7740b);
    }

    public final int hashCode() {
        return this.f7740b.hashCode() + (this.f7739a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("RoleAccessRightModel(id=", this.f7739a, ", type=", this.f7740b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
