package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3281c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7783a;

    public C3281c(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.f7783a = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3281c) && Intrinsics.areEqual(this.f7783a, ((C3281c) obj).f7783a);
    }

    public final int hashCode() {
        return this.f7783a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AccessToken(token=", this.f7783a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
