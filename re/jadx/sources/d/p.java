package d;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7807b;

    public p(String plainToken, String signedToken) {
        Intrinsics.checkNotNullParameter(plainToken, "plainToken");
        Intrinsics.checkNotNullParameter(signedToken, "signedToken");
        this.f7806a = plainToken;
        this.f7807b = signedToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f7806a, pVar.f7806a) && Intrinsics.areEqual(this.f7807b, pVar.f7807b);
    }

    public final int hashCode() {
        return this.f7807b.hashCode() + (this.f7806a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("IloqToken(plainToken=", n.a(this.f7806a), ", signedToken=", o.a(this.f7807b), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
