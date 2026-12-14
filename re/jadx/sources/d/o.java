package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7805a;

    public static String a(String str) {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SignedToken(value=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return Intrinsics.areEqual(this.f7805a, ((o) obj).f7805a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7805a.hashCode();
    }

    public final String toString() {
        return a(this.f7805a);
    }
}
