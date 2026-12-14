package q;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class j {
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9655a;

    public /* synthetic */ j(int i2, String str) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, h.f9654a.getDescriptor());
        }
        this.f9655a = str;
    }

    public j(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f9655a = result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.areEqual(this.f9655a, ((j) obj).f9655a);
    }

    public final int hashCode() {
        return this.f9655a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LockProgrammingRequest(result=", this.f9655a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
