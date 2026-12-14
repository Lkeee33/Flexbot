package r;

import a.AbstractC0737c;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class L0 {
    public static final K0 Companion = new K0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9721c;

    public /* synthetic */ L0(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, J0.f9717a.getDescriptor());
        }
        this.f9719a = str;
        this.f9720b = str2;
        this.f9721c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L0)) {
            return false;
        }
        L0 l0 = (L0) obj;
        return Intrinsics.areEqual(this.f9719a, l0.f9719a) && Intrinsics.areEqual(this.f9720b, l0.f9720b) && Intrinsics.areEqual(this.f9721c, l0.f9721c);
    }

    public final int hashCode() {
        return this.f9721c.hashCode() + AbstractC0737c.a(this.f9720b, this.f9719a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str = this.f9719a;
        String str2 = this.f9720b;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("PublicKeyResponse(publicKey=", str, ", deviceName=", str2, ", validFrom="), this.f9721c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
