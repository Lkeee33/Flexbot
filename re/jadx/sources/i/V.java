package i;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes19.dex */
@Serializable
public final class V {
    public static final U Companion = new U();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8777b;

    public /* synthetic */ V(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, T.f8775a.getDescriptor());
        }
        this.f8776a = str;
        this.f8777b = str2;
    }

    public V(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f8776a = id;
        this.f8777b = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v2 = (V) obj;
        return Intrinsics.areEqual(this.f8776a, v2.f8776a) && Intrinsics.areEqual(this.f8777b, v2.f8777b);
    }

    public final int hashCode() {
        return this.f8777b.hashCode() + (this.f8776a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("PrivatePremisesEntity(id=", this.f8776a, ", name=", this.f8777b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
