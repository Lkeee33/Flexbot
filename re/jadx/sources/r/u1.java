package r;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class u1 {
    public static final t1 Companion = new t1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9889a;

    public /* synthetic */ u1(int i2, boolean z2) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, s1.f9881a.getDescriptor());
        }
        this.f9889a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u1) && this.f9889a == ((u1) obj).f9889a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9889a);
    }

    public final String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ValidateKeyResponse(isValid=", CrashDetailKeys.CLOSED_PARENTHESIS, this.f9889a);
    }
}
