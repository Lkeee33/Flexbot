package e;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;

/* JADX INFO: loaded from: classes19.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r.J f7964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Instant f7965b;

    public S(r.J response, Instant expiresAt) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        this.f7964a = response;
        this.f7965b = expiresAt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s2 = (S) obj;
        return Intrinsics.areEqual(this.f7964a, s2.f7964a) && Intrinsics.areEqual(this.f7965b, s2.f7965b);
    }

    public final int hashCode() {
        return this.f7965b.hashCode() + (this.f7964a.f9716a.hashCode() * 31);
    }

    public final String toString() {
        return "CachedIloqToken(response=" + this.f7964a + ", expiresAt=" + this.f7965b + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
