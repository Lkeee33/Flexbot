package q;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class p {
    public static final o Companion = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9662b;

    public /* synthetic */ p(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, n.f9660a.getDescriptor());
        }
        this.f9661a = str;
        this.f9662b = str2;
    }

    public p(String email, String nickname) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.f9661a = email;
        this.f9662b = nickname;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f9661a, pVar.f9661a) && Intrinsics.areEqual(this.f9662b, pVar.f9662b);
    }

    public final int hashCode() {
        return this.f9662b.hashCode() + (this.f9661a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("ShareAccessRightsReceiver(email=", this.f9661a, ", nickname=", this.f9662b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
