package q;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9650b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, a.f9648a.getDescriptor());
        }
        this.f9649a = str;
        this.f9650b = str2;
    }

    public c(String lockSerialNumber, String packet) {
        Intrinsics.checkNotNullParameter(lockSerialNumber, "lockSerialNumber");
        Intrinsics.checkNotNullParameter(packet, "packet");
        this.f9649a = lockSerialNumber;
        this.f9650b = packet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f9649a, cVar.f9649a) && Intrinsics.areEqual(this.f9650b, cVar.f9650b);
    }

    public final int hashCode() {
        return this.f9650b.hashCode() + (this.f9649a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("AuditTrailRequest(lockSerialNumber=", this.f9649a, ", packet=", this.f9650b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
