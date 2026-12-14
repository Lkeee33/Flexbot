package d;

import a.AbstractC0737c;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f7736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7738c;

    public A(B accessRight, String id, String name) {
        Intrinsics.checkNotNullParameter(accessRight, "accessRight");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f7736a = accessRight;
        this.f7737b = id;
        this.f7738c = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return Intrinsics.areEqual(this.f7736a, a2.f7736a) && Intrinsics.areEqual(this.f7737b, a2.f7737b) && Intrinsics.areEqual(this.f7738c, a2.f7738c);
    }

    public final int hashCode() {
        return this.f7738c.hashCode() + AbstractC0737c.a(this.f7737b, this.f7736a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoleAccessPointModel(accessRight=");
        sb.append(this.f7736a);
        sb.append(", id=");
        sb.append(this.f7737b);
        sb.append(", name=");
        return G$$ExternalSyntheticOutline0.m(sb, this.f7738c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
