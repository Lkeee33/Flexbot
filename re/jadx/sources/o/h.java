package o;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes20.dex */
public final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9026a;

    public h() {
        Intrinsics.checkNotNullParameter("", "message");
        this.f9026a = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.areEqual(this.f9026a, ((h) obj).f9026a);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f9026a;
    }

    public final int hashCode() {
        return this.f9026a.hashCode();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GeneralError(message=", this.f9026a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
