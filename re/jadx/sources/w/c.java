package w;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10576b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, a.f10574a.getDescriptor());
        }
        this.f10575a = str;
        this.f10576b = str2;
    }

    public c(String alg) {
        Intrinsics.checkNotNullParameter(alg, "alg");
        Intrinsics.checkNotNullParameter("JWT", "typ");
        this.f10575a = alg;
        this.f10576b = "JWT";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f10575a, cVar.f10575a) && Intrinsics.areEqual(this.f10576b, cVar.f10576b);
    }

    public final int hashCode() {
        return this.f10576b.hashCode() + (this.f10575a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("JwtHeader(alg=", this.f10575a, ", typ=", this.f10576b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
