package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7777a;

    public I(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.f7777a = userId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I) && Intrinsics.areEqual(this.f7777a, ((I) obj).f7777a);
    }

    public final int hashCode() {
        return this.f7777a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UserModel(userId=", this.f7777a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
