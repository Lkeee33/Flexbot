package d;

import a.AbstractC0737c;
import a.C0742g$$ExternalSyntheticOutline0;
import a.J;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f7761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f7762j;

    public E(String id, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String startTime, String endTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.f7753a = id;
        this.f7754b = z2;
        this.f7755c = z3;
        this.f7756d = z4;
        this.f7757e = z5;
        this.f7758f = z6;
        this.f7759g = z7;
        this.f7760h = z8;
        this.f7761i = startTime;
        this.f7762j = endTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e2 = (E) obj;
        return Intrinsics.areEqual(this.f7753a, e2.f7753a) && this.f7754b == e2.f7754b && this.f7755c == e2.f7755c && this.f7756d == e2.f7756d && this.f7757e == e2.f7757e && this.f7758f == e2.f7758f && this.f7759g == e2.f7759g && this.f7760h == e2.f7760h && Intrinsics.areEqual(this.f7761i, e2.f7761i) && Intrinsics.areEqual(this.f7762j, e2.f7762j);
    }

    public final int hashCode() {
        return this.f7762j.hashCode() + AbstractC0737c.a(this.f7761i, J.a(this.f7760h, J.a(this.f7759g, J.a(this.f7758f, J.a(this.f7757e, J.a(this.f7756d, J.a(this.f7755c, J.a(this.f7754b, this.f7753a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("AccessTimeEntity(id=", this.f7753a, ", mon=", ", tue=", this.f7754b);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, this.f7755c, ", wed=", this.f7756d, ", thu=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, this.f7757e, ", fri=", this.f7758f, ", sat=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, this.f7759g, ", sun=", this.f7760h, ", startTime=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, this.f7761i, ", endTime=", this.f7762j, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
