package b;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.iloq.sdk.plus.api.data.LockType;
import kotlin.jvm.internal.Intrinsics;
import l.d;

/* JADX INFO: loaded from: classes22.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LockType f555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f556b;

    public f0(LockType lockType, d lockEligibility) {
        Intrinsics.checkNotNullParameter(lockType, "lockType");
        Intrinsics.checkNotNullParameter(lockEligibility, "lockEligibility");
        this.f555a = lockType;
        this.f556b = lockEligibility;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f555a == f0Var.f555a && this.f556b == f0Var.f556b;
    }

    public final int hashCode() {
        return this.f556b.hashCode() + (this.f555a.hashCode() * 31);
    }

    public final String toString() {
        return "LockData(lockType=" + this.f555a + ", lockEligibility=" + this.f556b + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
