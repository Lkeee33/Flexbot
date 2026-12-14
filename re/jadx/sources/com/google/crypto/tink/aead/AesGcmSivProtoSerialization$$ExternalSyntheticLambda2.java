package com.google.crypto.tink.aead;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class AesGcmSivProtoSerialization$$ExternalSyntheticLambda2 implements KeySerializer.KeySerializationFunction {
    public static String m(StringBuilder sb, String str, String str2, String str3) {
        Intrinsics.checkNotNullExpressionValue(str, str2);
        sb.append(str3);
        return sb.toString();
    }

    public static KotlinNothingValueException m(String str) {
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck(str);
        return new KotlinNothingValueException();
    }

    @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
    public ProtoKeySerialization serializeKey(Key key, SecretKeyAccess secretKeyAccess) {
        return AesGcmSivProtoSerialization.serializeKey((AesGcmSivKey) key, secretKeyAccess);
    }
}
