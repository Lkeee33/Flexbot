package i;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes19.dex */
@Serializable
public final class m0 {
    public static final l0 Companion = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8824b;

    public /* synthetic */ m0(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, k0.f8820a.getDescriptor());
        }
        this.f8823a = str;
        this.f8824b = str2;
    }

    public m0(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f8823a = id;
        this.f8824b = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.areEqual(this.f8823a, m0Var.f8823a) && Intrinsics.areEqual(this.f8824b, m0Var.f8824b);
    }

    public final int hashCode() {
        return this.f8824b.hashCode() + (this.f8823a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("SharedPremisesEntity(id=", this.f8823a, ", name=", this.f8824b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
