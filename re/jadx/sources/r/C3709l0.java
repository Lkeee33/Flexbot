package r;

import a.AbstractC0737c;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: r.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C3709l0 {
    public static final C3707k0 Companion = new C3707k0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9837c;

    public /* synthetic */ C3709l0(int i2, String str, String str2, int i3) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, C3705j0.f9818a.getDescriptor());
        }
        this.f9835a = str;
        this.f9836b = str2;
        this.f9837c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3709l0)) {
            return false;
        }
        C3709l0 c3709l0 = (C3709l0) obj;
        return Intrinsics.areEqual(this.f9835a, c3709l0.f9835a) && Intrinsics.areEqual(this.f9836b, c3709l0.f9836b) && this.f9837c == c3709l0.f9837c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9837c) + AbstractC0737c.a(this.f9836b, this.f9835a.hashCode() * 31, 31);
    }

    public final String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.f9837c, MetricSchema$$ExternalSyntheticOutline2.m("LockProgrammingPacket(logicalLockId=", this.f9835a, ", packet=", this.f9836b, ", versionNo="));
    }
}
