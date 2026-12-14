package o;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes20.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9023a;

    public b(Object obj) {
        this.f9023a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f9023a, ((b) obj).f9023a);
    }

    public final int hashCode() {
        Object obj = this.f9023a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.f9023a, "Success(data=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
