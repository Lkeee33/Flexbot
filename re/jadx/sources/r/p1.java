package r;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class p1 {
    public static final o1 Companion = new o1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9861b;

    public /* synthetic */ p1(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, n1.f9842a.getDescriptor());
        }
        this.f9860a = str;
        this.f9861b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return Intrinsics.areEqual(this.f9860a, p1Var.f9860a) && Intrinsics.areEqual(this.f9861b, p1Var.f9861b);
    }

    public final int hashCode() {
        int iHashCode = this.f9860a.hashCode() * 31;
        String str = this.f9861b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("SharedValidityPeriod(validFrom=", this.f9860a, ", validTo=", this.f9861b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
