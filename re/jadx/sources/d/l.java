package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7804a;

    public l(String customerSystemId) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f7804a = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.areEqual(this.f7804a, ((l) obj).f7804a);
    }

    public final int hashCode() {
        return this.f7804a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UnknownState(customerSystemId=", this.f7804a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
