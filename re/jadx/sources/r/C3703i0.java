package r;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: r.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C3703i0 {
    public static final C3701h0 Companion = new C3701h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3709l0 f9814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9816c;

    public /* synthetic */ C3703i0(int i2, C3709l0 c3709l0, boolean z2, String str) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, C3699g0.f9802a.getDescriptor());
        }
        this.f9814a = c3709l0;
        this.f9815b = z2;
        this.f9816c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3703i0)) {
            return false;
        }
        C3703i0 c3703i0 = (C3703i0) obj;
        return Intrinsics.areEqual(this.f9814a, c3703i0.f9814a) && this.f9815b == c3703i0.f9815b && Intrinsics.areEqual(this.f9816c, c3703i0.f9816c);
    }

    public final int hashCode() {
        C3709l0 c3709l0 = this.f9814a;
        return this.f9816c.hashCode() + a.J.a(this.f9815b, (c3709l0 == null ? 0 : c3709l0.hashCode()) * 31, 31);
    }

    public final String toString() {
        C3709l0 c3709l0 = this.f9814a;
        boolean z2 = this.f9815b;
        String str = this.f9816c;
        StringBuilder sb = new StringBuilder("LockProgrammingData(programmingPacket=");
        sb.append(c3709l0);
        sb.append(", readAuditTrail=");
        sb.append(z2);
        sb.append(", serialNumber=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
