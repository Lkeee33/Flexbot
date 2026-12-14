package r;

import a.AbstractC0737c;
import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class A {
    public static final C3736z Companion = new C3736z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9681e;

    public /* synthetic */ A(int i2, String str, int i3, int i4, String str2, String str3) {
        if (31 != (i2 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 31, C3734y.f9902a.getDescriptor());
        }
        this.f9677a = str;
        this.f9678b = i3;
        this.f9679c = i4;
        this.f9680d = str2;
        this.f9681e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return Intrinsics.areEqual(this.f9677a, a2.f9677a) && this.f9678b == a2.f9678b && this.f9679c == a2.f9679c && Intrinsics.areEqual(this.f9680d, a2.f9680d) && Intrinsics.areEqual(this.f9681e, a2.f9681e);
    }

    public final int hashCode() {
        return this.f9681e.hashCode() + AbstractC0737c.a(this.f9680d, F$$ExternalSyntheticOutline0.m(this.f9679c, F$$ExternalSyntheticOutline0.m(this.f9678b, this.f9677a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        String str = this.f9677a;
        int i2 = this.f9678b;
        int i3 = this.f9679c;
        String str2 = this.f9680d;
        String str3 = this.f9681e;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "BlocklistData(privateBlocklistId=", str, ", privatePacketValue=", ", version=");
        g$$ExternalSyntheticOutline1.m(i3, ", fullPacket=", str2, ", incrementPacket=", sbM);
        return G$$ExternalSyntheticOutline0.m(sbM, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
