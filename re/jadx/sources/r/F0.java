package r;

import a.AbstractC0737c;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class F0 {
    public static final E0 Companion = new E0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W f9700c;

    public /* synthetic */ F0(int i2, String str, String str2, W w2) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, D0.f9696a.getDescriptor());
        }
        this.f9698a = str;
        this.f9699b = str2;
        this.f9700c = w2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F0)) {
            return false;
        }
        F0 f0 = (F0) obj;
        return Intrinsics.areEqual(this.f9698a, f0.f9698a) && Intrinsics.areEqual(this.f9699b, f0.f9699b) && Intrinsics.areEqual(this.f9700c, f0.f9700c);
    }

    public final int hashCode() {
        return this.f9700c.hashCode() + AbstractC0737c.a(this.f9699b, this.f9698a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str = this.f9698a;
        String str2 = this.f9699b;
        W w2 = this.f9700c;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PrivatePremises(id=", str, ", name=", str2, ", keySharing=");
        sbM.append(w2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
