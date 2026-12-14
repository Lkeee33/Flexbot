package o;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes20.dex */
public final class i extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9028b;

    public i(int i2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f9027a = i2;
        this.f9028b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f9027a == iVar.f9027a && Intrinsics.areEqual(this.f9028b, iVar.f9028b);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f9028b;
    }

    public final int hashCode() {
        return this.f9028b.hashCode() + (Integer.hashCode(this.f9027a) * 31);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return ReactNativeHost$$ExternalSyntheticLambda0.m(this.f9027a, "HttpError(code=", ", message=", this.f9028b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
