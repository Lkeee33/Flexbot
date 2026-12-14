package s;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C0 {
    public static final B0 Companion = new B0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9944b;

    public /* synthetic */ C0(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, A0.f9929a.getDescriptor());
        }
        this.f9943a = str;
        this.f9944b = str2;
    }

    public C0(String serialNumber) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter("ProgrammingStarted", "state");
        this.f9943a = serialNumber;
        this.f9944b = "ProgrammingStarted";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c0 = (C0) obj;
        return Intrinsics.areEqual(this.f9943a, c0.f9943a) && Intrinsics.areEqual(this.f9944b, c0.f9944b);
    }

    public final int hashCode() {
        return this.f9944b.hashCode() + (this.f9943a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("StartProgrammingDto(serialNumber=", this.f9943a, ", state=", this.f9944b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
