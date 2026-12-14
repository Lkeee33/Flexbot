package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3283e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7787a;

    public static String a(String str) {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BlockListId(value=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3283e) {
            return Intrinsics.areEqual(this.f7787a, ((C3283e) obj).f7787a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7787a.hashCode();
    }

    public final String toString() {
        return a(this.f7787a);
    }
}
