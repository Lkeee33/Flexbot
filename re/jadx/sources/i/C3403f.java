package i;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: renamed from: i.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
@Serializable
public final class C3403f {
    public static final C3402e Companion = new C3402e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8795b;

    public /* synthetic */ C3403f(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, C3401d.f8788a.getDescriptor());
        }
        this.f8794a = str;
        this.f8795b = str2;
    }

    public C3403f(String id, String type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f8794a = id;
        this.f8795b = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3403f)) {
            return false;
        }
        C3403f c3403f = (C3403f) obj;
        return Intrinsics.areEqual(this.f8794a, c3403f.f8794a) && Intrinsics.areEqual(this.f8795b, c3403f.f8795b);
    }

    public final int hashCode() {
        return this.f8795b.hashCode() + (this.f8794a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("AccessRightEntity(id=", this.f8794a, ", type=", this.f8795b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
