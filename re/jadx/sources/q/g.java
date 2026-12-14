package q;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class g {
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9653a;

    public g() {
        Intrinsics.checkNotNullParameter("programmed", "programmingState");
        this.f9653a = "programmed";
    }

    public /* synthetic */ g(int i2, String str) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, e.f9652a.getDescriptor());
        }
        this.f9653a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.areEqual(this.f9653a, ((g) obj).f9653a);
    }

    public final int hashCode() {
        return this.f9653a.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("KeyProgrammingStateRequest(programmingState=", this.f9653a, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
