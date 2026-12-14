package i;

import a.AbstractC0737c;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes19.dex */
@Serializable
public final class Z {
    public static final Y Companion = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3403f f8779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8781c;

    public /* synthetic */ Z(int i2, C3403f c3403f, String str, String str2) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, X.f8778a.getDescriptor());
        }
        this.f8779a = c3403f;
        this.f8780b = str;
        this.f8781c = str2;
    }

    public Z(C3403f accessRight, String id, String name) {
        Intrinsics.checkNotNullParameter(accessRight, "accessRight");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f8779a = accessRight;
        this.f8780b = id;
        this.f8781c = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z2 = (Z) obj;
        return Intrinsics.areEqual(this.f8779a, z2.f8779a) && Intrinsics.areEqual(this.f8780b, z2.f8780b) && Intrinsics.areEqual(this.f8781c, z2.f8781c);
    }

    public final int hashCode() {
        return this.f8781c.hashCode() + AbstractC0737c.a(this.f8780b, this.f8779a.hashCode() * 31, 31);
    }

    public final String toString() {
        C3403f c3403f = this.f8779a;
        String str = this.f8780b;
        String str2 = this.f8781c;
        StringBuilder sb = new StringBuilder("RoleAccessPointEntity(accessRight=");
        sb.append(c3403f);
        sb.append(", id=");
        sb.append(str);
        sb.append(", name=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
