package q;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class v {
    public static final u Companion = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9672b;

    public /* synthetic */ v(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, t.f9670a.getDescriptor());
        }
        this.f9671a = str;
        this.f9672b = str2;
    }

    public v(String firstName, String str) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        this.f9671a = firstName;
        this.f9672b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.areEqual(this.f9671a, vVar.f9671a) && Intrinsics.areEqual(this.f9672b, vVar.f9672b);
    }

    public final int hashCode() {
        int iHashCode = this.f9671a.hashCode() * 31;
        String str = this.f9672b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("ShareAccessRightsSender(firstName=", this.f9671a, ", lastName=", this.f9672b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
