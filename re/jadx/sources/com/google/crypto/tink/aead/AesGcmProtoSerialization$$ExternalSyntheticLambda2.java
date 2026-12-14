package com.google.crypto.tink.aead;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class AesGcmProtoSerialization$$ExternalSyntheticLambda2 implements KeySerializer.KeySerializationFunction {
    public static String m(StringBuilder sb, String str, int i2, String str2) {
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
    public ProtoKeySerialization serializeKey(Key key, SecretKeyAccess secretKeyAccess) {
        return AesGcmProtoSerialization.serializeKey((AesGcmKey) key, secretKeyAccess);
    }
}
