package r;

import a.AbstractC0737c;
import a.C0742g$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: r.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C3714o {
    public static final C3712n Companion = new C3712n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f9852j;

    public /* synthetic */ C3714o(int i2, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str2, String str3) {
        if (1023 != (i2 & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1023, C3710m.f9838a.getDescriptor());
        }
        this.f9843a = str;
        this.f9844b = z2;
        this.f9845c = z3;
        this.f9846d = z4;
        this.f9847e = z5;
        this.f9848f = z6;
        this.f9849g = z7;
        this.f9850h = z8;
        this.f9851i = str2;
        this.f9852j = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3714o)) {
            return false;
        }
        C3714o c3714o = (C3714o) obj;
        return Intrinsics.areEqual(this.f9843a, c3714o.f9843a) && this.f9844b == c3714o.f9844b && this.f9845c == c3714o.f9845c && this.f9846d == c3714o.f9846d && this.f9847e == c3714o.f9847e && this.f9848f == c3714o.f9848f && this.f9849g == c3714o.f9849g && this.f9850h == c3714o.f9850h && Intrinsics.areEqual(this.f9851i, c3714o.f9851i) && Intrinsics.areEqual(this.f9852j, c3714o.f9852j);
    }

    public final int hashCode() {
        return this.f9852j.hashCode() + AbstractC0737c.a(this.f9851i, a.J.a(this.f9850h, a.J.a(this.f9849g, a.J.a(this.f9848f, a.J.a(this.f9847e, a.J.a(this.f9846d, a.J.a(this.f9845c, a.J.a(this.f9844b, this.f9843a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String str = this.f9843a;
        boolean z2 = this.f9844b;
        boolean z3 = this.f9845c;
        boolean z4 = this.f9846d;
        boolean z5 = this.f9847e;
        boolean z6 = this.f9848f;
        boolean z7 = this.f9849g;
        boolean z8 = this.f9850h;
        String str2 = this.f9851i;
        String str3 = this.f9852j;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("AccessTimeDataResponse(id=", str, ", mon=", ", tue=", z2);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z3, ", wed=", z4, ", thu=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z5, ", fri=", z6, ", sat=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z7, ", sun=", z8, ", startTime=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str2, ", endTime=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
