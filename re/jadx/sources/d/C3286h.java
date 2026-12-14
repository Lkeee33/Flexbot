package d;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3286h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7796a;

    public C3286h(String customerSystemId) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f7796a = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3286h) && Intrinsics.areEqual(this.f7796a, ((C3286h) obj).f7796a);
    }

    public final int hashCode() {
        return this.f7796a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("NoDeviceRegistered(customerSystemId=", this.f7796a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
