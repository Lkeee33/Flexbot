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
public final class A1 {
    public static final z1 Companion = new z1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9685c;

    public /* synthetic */ A1(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, y1.f9903a.getDescriptor());
        }
        this.f9683a = str;
        this.f9684b = str2;
        this.f9685c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A1)) {
            return false;
        }
        A1 a1 = (A1) obj;
        return Intrinsics.areEqual(this.f9683a, a1.f9683a) && Intrinsics.areEqual(this.f9684b, a1.f9684b) && Intrinsics.areEqual(this.f9685c, a1.f9685c);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f9684b, this.f9683a.hashCode() * 31, 31);
        String str = this.f9685c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.f9683a;
        String str2 = this.f9684b;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ValidityPeriodDataResponse(id=", str, ", validFrom=", str2, ", validTo="), this.f9685c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
