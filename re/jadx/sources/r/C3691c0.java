package r;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: r.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C3691c0 {
    public static final C3689b0 Companion = new C3689b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9783b;

    public /* synthetic */ C3691c0(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, C3686a0.f9771a.getDescriptor());
        }
        this.f9782a = str;
        this.f9783b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3691c0)) {
            return false;
        }
        C3691c0 c3691c0 = (C3691c0) obj;
        return Intrinsics.areEqual(this.f9782a, c3691c0.f9782a) && Intrinsics.areEqual(this.f9783b, c3691c0.f9783b);
    }

    public final int hashCode() {
        return this.f9783b.hashCode() + (this.f9782a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("LockData(serialNumber=", this.f9782a, ", type=", this.f9783b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
