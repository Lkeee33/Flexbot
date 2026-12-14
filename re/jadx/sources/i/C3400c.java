package i;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: i.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
@Serializable
public final class C3400c {
    public static final C3399b Companion = new C3399b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8787b;

    public /* synthetic */ C3400c(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, C3397a.f8782a.getDescriptor());
        }
        this.f8786a = str;
        this.f8787b = str2;
    }

    public C3400c(String validFrom, String str) {
        Intrinsics.checkNotNullParameter(validFrom, "validFrom");
        this.f8786a = validFrom;
        this.f8787b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3400c)) {
            return false;
        }
        C3400c c3400c = (C3400c) obj;
        return Intrinsics.areEqual(this.f8786a, c3400c.f8786a) && Intrinsics.areEqual(this.f8787b, c3400c.f8787b);
    }

    public final int hashCode() {
        int iHashCode = this.f8786a.hashCode() * 31;
        String str = this.f8787b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("AccessPeriodEntity(validFrom=", this.f8786a, ", validTo=", this.f8787b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
