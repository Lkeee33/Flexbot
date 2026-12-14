package com.google.android.gms.internal.mlkit_vision_face;

import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzau {
    public static int zza(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalArgumentException(CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i2, str, " cannot be negative but was: "));
    }

    public static void zzb(Object obj, Object obj2) {
        if (obj == null) {
            Objects.toString(obj2);
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(obj, "null value in entry: ", "=null"));
        }
    }
}
