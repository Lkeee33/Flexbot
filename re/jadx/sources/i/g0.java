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
public final class g0 {
    public static final f0 Companion = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8800c;

    public /* synthetic */ g0(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, e0.f8793a.getDescriptor());
        }
        this.f8798a = str;
        this.f8799b = str2;
        this.f8800c = str3;
    }

    public g0(String id, String validFrom, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(validFrom, "validFrom");
        this.f8798a = id;
        this.f8799b = validFrom;
        this.f8800c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual(this.f8798a, g0Var.f8798a) && Intrinsics.areEqual(this.f8799b, g0Var.f8799b) && Intrinsics.areEqual(this.f8800c, g0Var.f8800c);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f8799b, this.f8798a.hashCode() * 31, 31);
        String str = this.f8800c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.f8798a;
        String str2 = this.f8799b;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ShareableAccessDataValidityPeriodEntity(id=", str, ", validFrom=", str2, ", validTo="), this.f8800c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
