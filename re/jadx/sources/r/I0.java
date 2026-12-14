package r;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class I0 {
    public static final H0 Companion = new H0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9715a;

    public /* synthetic */ I0(int i2, String str) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, G0.f9713a.getDescriptor());
        }
        this.f9715a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I0) && Intrinsics.areEqual(this.f9715a, ((I0) obj).f9715a);
    }

    public final int hashCode() {
        return this.f9715a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PublicKeyChallengeResponse(challenge=", this.f9715a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
