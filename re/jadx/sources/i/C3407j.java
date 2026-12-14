package i;

import a.AbstractC0737c;
import a.C0742g$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: i.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
@Serializable
public final class C3407j {
    public static final C3406i Companion = new C3406i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f8812j;

    public /* synthetic */ C3407j(int i2, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str2, String str3) {
        if (1023 != (i2 & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1023, C3405h.f8801a.getDescriptor());
        }
        this.f8803a = str;
        this.f8804b = z2;
        this.f8805c = z3;
        this.f8806d = z4;
        this.f8807e = z5;
        this.f8808f = z6;
        this.f8809g = z7;
        this.f8810h = z8;
        this.f8811i = str2;
        this.f8812j = str3;
    }

    public C3407j(String id, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String startTime, String endTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.f8803a = id;
        this.f8804b = z2;
        this.f8805c = z3;
        this.f8806d = z4;
        this.f8807e = z5;
        this.f8808f = z6;
        this.f8809g = z7;
        this.f8810h = z8;
        this.f8811i = startTime;
        this.f8812j = endTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3407j)) {
            return false;
        }
        C3407j c3407j = (C3407j) obj;
        return Intrinsics.areEqual(this.f8803a, c3407j.f8803a) && this.f8804b == c3407j.f8804b && this.f8805c == c3407j.f8805c && this.f8806d == c3407j.f8806d && this.f8807e == c3407j.f8807e && this.f8808f == c3407j.f8808f && this.f8809g == c3407j.f8809g && this.f8810h == c3407j.f8810h && Intrinsics.areEqual(this.f8811i, c3407j.f8811i) && Intrinsics.areEqual(this.f8812j, c3407j.f8812j);
    }

    public final int hashCode() {
        return this.f8812j.hashCode() + AbstractC0737c.a(this.f8811i, a.J.a(this.f8810h, a.J.a(this.f8809g, a.J.a(this.f8808f, a.J.a(this.f8807e, a.J.a(this.f8806d, a.J.a(this.f8805c, a.J.a(this.f8804b, this.f8803a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String str = this.f8803a;
        boolean z2 = this.f8804b;
        boolean z3 = this.f8805c;
        boolean z4 = this.f8806d;
        boolean z5 = this.f8807e;
        boolean z6 = this.f8808f;
        boolean z7 = this.f8809g;
        boolean z8 = this.f8810h;
        String str2 = this.f8811i;
        String str3 = this.f8812j;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("AccessTimeEntity(id=", str, ", mon=", ", tue=", z2);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z3, ", wed=", z4, ", thu=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z5, ", fri=", z6, ", sat=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z7, ", sun=", z8, ", startTime=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str2, ", endTime=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
