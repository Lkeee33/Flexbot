package r;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class Z {
    public static final Y Companion = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9769b;

    public /* synthetic */ Z(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, X.f9761a.getDescriptor());
        }
        this.f9768a = str;
        this.f9769b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z2 = (Z) obj;
        return Intrinsics.areEqual(this.f9768a, z2.f9768a) && Intrinsics.areEqual(this.f9769b, z2.f9769b);
    }

    public final int hashCode() {
        return this.f9769b.hashCode() + (this.f9768a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("LockAuthenticationKeysResponse(cmac=", this.f9768a, ", derivedSecret=", this.f9769b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
