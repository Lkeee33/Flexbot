package r;

import a.AbstractC0737c;
import a.Z$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class P {
    public static final O Companion = new O();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f9739g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f9742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f9745f;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        int i2 = 0;
        f9739g = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new P$$ExternalSyntheticLambda0(i2)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new P$$ExternalSyntheticLambda1(i2))};
    }

    public /* synthetic */ P(int i2, String str, String str2, List list, String str3, String str4, List list2) {
        if (63 != (i2 & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 63, N.f9727a.getDescriptor());
        }
        this.f9740a = str;
        this.f9741b = str2;
        this.f9742c = list;
        this.f9743d = str3;
        this.f9744e = str4;
        this.f9745f = list2;
    }

    public static final /* synthetic */ KSerializer a() {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }

    public static final /* synthetic */ KSerializer b() {
        return new ArrayListSerializer(C3716p.f9858a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p2 = (P) obj;
        return Intrinsics.areEqual(this.f9740a, p2.f9740a) && Intrinsics.areEqual(this.f9741b, p2.f9741b) && Intrinsics.areEqual(this.f9742c, p2.f9742c) && Intrinsics.areEqual(this.f9743d, p2.f9743d) && Intrinsics.areEqual(this.f9744e, p2.f9744e) && Intrinsics.areEqual(this.f9745f, p2.f9745f);
    }

    public final int hashCode() {
        int iA = a.B.a(this.f9742c, AbstractC0737c.a(this.f9741b, this.f9740a.hashCode() * 31, 31), 31);
        String str = this.f9743d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9744e;
        return this.f9745f.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.f9740a;
        String str2 = this.f9741b;
        List list = this.f9742c;
        String str3 = this.f9743d;
        String str4 = this.f9744e;
        List list2 = this.f9745f;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("KeyPacketDataResponse(keypacketId=", str, ", keypacketContent=", str2, ", serialNumbers=");
        LinearGradient$$ExternalSyntheticOutline0.m(", packetValidFrom=", str3, ", packetValidTo=", sbM, list);
        return Z$$ExternalSyntheticOutline0.m(str4, ", accessTimes=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list2);
    }
}
