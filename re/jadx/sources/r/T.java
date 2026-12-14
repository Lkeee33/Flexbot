package r;

import a.AbstractC0737c;
import a.F$$ExternalSyntheticOutline0;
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
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class T {
    public static final S Companion = new S();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f9750e = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new T$$ExternalSyntheticLambda0(0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f9754d;

    public /* synthetic */ T(int i2, String str, String str2, int i3, List list) {
        if (15 != (i2 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 15, Q.f9747a.getDescriptor());
        }
        this.f9751a = str;
        this.f9752b = str2;
        this.f9753c = i3;
        this.f9754d = list;
    }

    public static final /* synthetic */ KSerializer a() {
        return new ArrayListSerializer(N.f9727a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t2 = (T) obj;
        return Intrinsics.areEqual(this.f9751a, t2.f9751a) && Intrinsics.areEqual(this.f9752b, t2.f9752b) && this.f9753c == t2.f9753c && Intrinsics.areEqual(this.f9754d, t2.f9754d);
    }

    public final int hashCode() {
        return this.f9754d.hashCode() + F$$ExternalSyntheticOutline0.m(this.f9753c, AbstractC0737c.a(this.f9752b, this.f9751a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str = this.f9751a;
        String str2 = this.f9752b;
        int i2 = this.f9753c;
        List list = this.f9754d;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("KeyPacketResponse(keyId=", str, ", logicalKeyId=", str2, ", expirationTime=");
        sbM.append(i2);
        sbM.append(", keyPackets=");
        sbM.append(list);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
