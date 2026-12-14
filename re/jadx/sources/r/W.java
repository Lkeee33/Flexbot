package r;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class W {
    public static final V Companion = new V();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9760b;

    public /* synthetic */ W(int i2, int i3, int i4) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, U.f9755a.getDescriptor());
        }
        this.f9759a = i3;
        this.f9760b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w2 = (W) obj;
        return this.f9759a == w2.f9759a && this.f9760b == w2.f9760b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9760b) + (Integer.hashCode(this.f9759a) * 31);
    }

    public final String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("KeySharing(limit=", this.f9759a, ", remaining=", this.f9760b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
