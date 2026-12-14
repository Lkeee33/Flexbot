package r;

import a.AbstractC0737c;
import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: r.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C3725u {
    public static final C3723t Companion = new C3723t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9885d;

    public /* synthetic */ C3725u(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 15, C3721s.f9879a.getDescriptor());
        }
        this.f9882a = str;
        this.f9883b = str2;
        this.f9884c = str3;
        this.f9885d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3725u)) {
            return false;
        }
        C3725u c3725u = (C3725u) obj;
        return Intrinsics.areEqual(this.f9882a, c3725u.f9882a) && Intrinsics.areEqual(this.f9883b, c3725u.f9883b) && Intrinsics.areEqual(this.f9884c, c3725u.f9884c) && Intrinsics.areEqual(this.f9885d, c3725u.f9885d);
    }

    public final int hashCode() {
        return this.f9885d.hashCode() + AbstractC0737c.a(this.f9884c, AbstractC0737c.a(this.f9883b, this.f9882a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str = this.f9882a;
        String str2 = this.f9883b;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AssociationCsData(customerSystemId=", str, ", customerSystemName=", str2, ", userId="), this.f9884c, ", region=", this.f9885d, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
