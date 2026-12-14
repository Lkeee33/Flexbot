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
public final class x1 {
    public static final w1 Companion = new w1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9901c;

    public /* synthetic */ x1(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, v1.f9891a.getDescriptor());
        }
        this.f9899a = str;
        this.f9900b = str2;
        this.f9901c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return Intrinsics.areEqual(this.f9899a, x1Var.f9899a) && Intrinsics.areEqual(this.f9900b, x1Var.f9900b) && Intrinsics.areEqual(this.f9901c, x1Var.f9901c);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f9900b, this.f9899a.hashCode() * 31, 31);
        String str = this.f9901c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.f9899a;
        String str2 = this.f9900b;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ValidityPeriod(state=", str, ", from=", str2, ", to="), this.f9901c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
