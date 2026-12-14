package io.ktor.utils.io.charsets;

import com.amazon.rabbit.android.log.RLog;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class UTFKt$$ExternalSyntheticOutline0 implements ObjectConstructor {
    public static float m(float f2, float f3, float f4, float f5) {
        return ((f2 * f3) + f4) * f5;
    }

    public static long m(ByteBuffer byteBuffer, int i2, int i3, int i4, int i5) {
        byteBuffer.position(byteBuffer.position() - i2);
        return UTFKt.decodeUtf8Result(i3 - i4, i5);
    }

    public static void m(String str, String str2, String str3, Throwable th) {
        RLog.i(str3, str + str2, th);
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newCollectionConstructor$10();
    }
}
