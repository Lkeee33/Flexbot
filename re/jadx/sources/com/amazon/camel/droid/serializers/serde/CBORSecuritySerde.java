package com.amazon.camel.droid.serializers.serde;

import com.amazon.accesspoint.security.serializers.SecuritySerializer;
import com.amazon.accesspoint.security.serializers.exception.SecuritySerializationException;
import com.amazon.camel.droid.serializers.serde.exceptions.SerializationException;

/* JADX INFO: loaded from: classes23.dex */
public final class CBORSecuritySerde implements SecuritySerializer {
    private static CBORSecuritySerde instance = new CBORSecuritySerde();
    private final CBORSerde cborSerde;

    private CBORSecuritySerde() {
        this.cborSerde = CBORSerde.getInstance();
    }

    public CBORSecuritySerde(CBORSerde cBORSerde) {
        if (cBORSerde == null) {
            throw new NullPointerException("cborSerde is marked non-null but is null");
        }
        this.cborSerde = cBORSerde;
    }

    public static CBORSecuritySerde getInstance() {
        return instance;
    }

    @Override // com.amazon.accesspoint.security.serializers.SecuritySerializer
    public <T> T deserialize(byte[] bArr, Class<T> cls) throws SecuritySerializationException {
        try {
            return (T) this.cborSerde.deserialize(bArr, cls);
        } catch (SerializationException e2) {
            throw new SecuritySerializationException("Unable to Serialize", e2);
        }
    }

    @Override // com.amazon.accesspoint.security.serializers.SecuritySerializer
    public byte[] serialize(Object obj) throws SecuritySerializationException {
        try {
            return this.cborSerde.serialize(obj);
        } catch (SerializationException e2) {
            throw new SecuritySerializationException("Unable to Serialize", e2);
        }
    }
}
