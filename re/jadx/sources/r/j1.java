package r;

import a.AbstractC0737c;
import a.C0742g$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class j1 {
    public static final i1 Companion = new i1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f9828j;

    public /* synthetic */ j1(int i2, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str2, String str3) {
        if (1023 != (i2 & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1023, h1.f9811a.getDescriptor());
        }
        this.f9819a = str;
        this.f9820b = z2;
        this.f9821c = z3;
        this.f9822d = z4;
        this.f9823e = z5;
        this.f9824f = z6;
        this.f9825g = z7;
        this.f9826h = z8;
        this.f9827i = str2;
        this.f9828j = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return Intrinsics.areEqual(this.f9819a, j1Var.f9819a) && this.f9820b == j1Var.f9820b && this.f9821c == j1Var.f9821c && this.f9822d == j1Var.f9822d && this.f9823e == j1Var.f9823e && this.f9824f == j1Var.f9824f && this.f9825g == j1Var.f9825g && this.f9826h == j1Var.f9826h && Intrinsics.areEqual(this.f9827i, j1Var.f9827i) && Intrinsics.areEqual(this.f9828j, j1Var.f9828j);
    }

    public final int hashCode() {
        return this.f9828j.hashCode() + AbstractC0737c.a(this.f9827i, a.J.a(this.f9826h, a.J.a(this.f9825g, a.J.a(this.f9824f, a.J.a(this.f9823e, a.J.a(this.f9822d, a.J.a(this.f9821c, a.J.a(this.f9820b, this.f9819a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String str = this.f9819a;
        boolean z2 = this.f9820b;
        boolean z3 = this.f9821c;
        boolean z4 = this.f9822d;
        boolean z5 = this.f9823e;
        boolean z6 = this.f9824f;
        boolean z7 = this.f9825g;
        boolean z8 = this.f9826h;
        String str2 = this.f9827i;
        String str3 = this.f9828j;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("SharedAccessTime(id=", str, ", mon=", ", tue=", z2);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z3, ", wed=", z4, ", thu=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z5, ", fri=", z6, ", sat=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z7, ", sun=", z8, ", startTime=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str2, ", endTime=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
