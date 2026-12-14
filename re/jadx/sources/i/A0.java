package i;

import a.AbstractC0737c;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes19.dex */
@Serializable
public final class A0 {
    public static final z0 Companion = new z0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8732c;

    public /* synthetic */ A0(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, y0.f8848a.getDescriptor());
        }
        this.f8730a = str;
        this.f8731b = str2;
        this.f8732c = str3;
    }

    public A0(String state, String from, String str) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        this.f8730a = state;
        this.f8731b = from;
        this.f8732c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A0)) {
            return false;
        }
        A0 a0 = (A0) obj;
        return Intrinsics.areEqual(this.f8730a, a0.f8730a) && Intrinsics.areEqual(this.f8731b, a0.f8731b) && Intrinsics.areEqual(this.f8732c, a0.f8732c);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f8731b, this.f8730a.hashCode() * 31, 31);
        String str = this.f8732c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.f8730a;
        String str2 = this.f8731b;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ValidityPeriodEntity(state=", str, ", from=", str2, ", to="), this.f8732c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
