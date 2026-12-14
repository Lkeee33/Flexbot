package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes19.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7742b;

    public C(boolean z2, boolean z3) {
        this.f7741a = z2;
        this.f7742b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return this.f7741a == c2.f7741a && this.f7742b == c2.f7742b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7742b) + (Boolean.hashCode(this.f7741a) * 31);
    }

    public final String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("RolePermissions(canShareAccess=", ", canProgramLocks=", CrashDetailKeys.CLOSED_PARENTHESIS, this.f7741a, this.f7742b);
    }
}
