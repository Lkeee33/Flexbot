package e;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class I1 extends M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7906a;

    public I1(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f7906a = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I1) && Intrinsics.areEqual(this.f7906a, ((I1) obj).f7906a);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f7906a;
    }

    public final int hashCode() {
        return this.f7906a.hashCode();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GeneralError(message=", this.f7906a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
