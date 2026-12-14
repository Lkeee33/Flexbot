package r;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class R0 {
    public static final Q0 Companion = new Q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9748a;

    public /* synthetic */ R0(int i2, String str) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, P0.f9746a.getDescriptor());
        }
        this.f9748a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R0) && Intrinsics.areEqual(this.f9748a, ((R0) obj).f9748a);
    }

    public final int hashCode() {
        return this.f9748a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ShareAccessRightsResponse(shareId=", this.f9748a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
