package r;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class m1 {
    public static final l1 Companion = new l1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9841b;

    public /* synthetic */ m1(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, k1.f9829a.getDescriptor());
        }
        this.f9840a = str;
        this.f9841b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return Intrinsics.areEqual(this.f9840a, m1Var.f9840a) && Intrinsics.areEqual(this.f9841b, m1Var.f9841b);
    }

    public final int hashCode() {
        return this.f9841b.hashCode() + (this.f9840a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("SharedPremises(id=", this.f9840a, ", name=", this.f9841b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
