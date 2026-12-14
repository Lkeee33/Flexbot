package r;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: r.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class C3702i {
    public static final C3700h Companion = new C3700h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9813b;

    public /* synthetic */ C3702i(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, C3698g.f9801a.getDescriptor());
        }
        this.f9812a = str;
        this.f9813b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3702i)) {
            return false;
        }
        C3702i c3702i = (C3702i) obj;
        return Intrinsics.areEqual(this.f9812a, c3702i.f9812a) && Intrinsics.areEqual(this.f9813b, c3702i.f9813b);
    }

    public final int hashCode() {
        return this.f9813b.hashCode() + (this.f9812a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("AccessRight(id=", this.f9812a, ", type=", this.f9813b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
