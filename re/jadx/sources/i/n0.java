package i;

import android.content.Context;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f8826b;

    public n0(Context context, C databasePasswordProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databasePasswordProvider, "databasePasswordProvider");
        this.f8825a = context;
        this.f8826b = databasePasswordProvider;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.areEqual(this.f8825a, n0Var.f8825a) && Intrinsics.areEqual(this.f8826b, n0Var.f8826b);
    }

    public final int hashCode() {
        return this.f8826b.hashCode() + (this.f8825a.hashCode() * 31);
    }

    public final String toString() {
        return "SqlDriverDependencies(context=" + this.f8825a + ", databasePasswordProvider=" + this.f8826b + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
