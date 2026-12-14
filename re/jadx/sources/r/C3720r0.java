package r;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: r.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C3720r0 {
    public static final C3719q0 Companion = new C3719q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9873a;

    public /* synthetic */ C3720r0(int i2, String str) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, C3717p0.f9859a.getDescriptor());
        }
        this.f9873a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3720r0) && Intrinsics.areEqual(this.f9873a, ((C3720r0) obj).f9873a);
    }

    public final int hashCode() {
        return this.f9873a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LockReadAuditTrailResponse(packet=", this.f9873a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
