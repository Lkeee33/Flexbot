package o;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes20.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9022a;

    public a(n error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f9022a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.f9022a, ((a) obj).f9022a);
    }

    public final int hashCode() {
        return this.f9022a.hashCode();
    }

    public final String toString() {
        return "Error(error=" + this.f9022a + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
