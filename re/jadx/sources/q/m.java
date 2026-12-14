package q;

import a.AbstractC0737c;
import a.G$$ExternalSyntheticOutline0;
import android.os.Build;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class m {
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9659c;

    public /* synthetic */ m(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, k.f9656a.getDescriptor());
        }
        this.f9657a = str;
        this.f9658b = str2;
        this.f9659c = str3;
    }

    public m(String publicKey, String mobileClientId) {
        String deviceName = Build.MODEL;
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(mobileClientId, "mobileClientId");
        this.f9657a = publicKey;
        this.f9658b = deviceName;
        this.f9659c = mobileClientId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f9657a, mVar.f9657a) && Intrinsics.areEqual(this.f9658b, mVar.f9658b) && Intrinsics.areEqual(this.f9659c, mVar.f9659c);
    }

    public final int hashCode() {
        return this.f9659c.hashCode() + AbstractC0737c.a(this.f9658b, this.f9657a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str = this.f9657a;
        String str2 = this.f9658b;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("PublicKeySetRequest(publicKey=", str, ", deviceName=", str2, ", mobileClientId="), this.f9659c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
