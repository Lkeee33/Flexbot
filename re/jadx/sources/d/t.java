package d;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes19.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7815a;

    public static String a(int i2) {
        return Transition$$ExternalSyntheticLambda2.m(i2, "KeyBlockingGroupId(value=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return this.f7815a == ((t) obj).f7815a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7815a);
    }

    public final String toString() {
        return a(this.f7815a);
    }
}
