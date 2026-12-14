package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.Serialization;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class KeySerializer<KeyT extends Key, SerializationT extends Serialization> {
    public final Class<KeyT> keyClass;
    public final Class<SerializationT> serializationClass;

    public interface KeySerializationFunction<KeyT extends Key, SerializationT extends Serialization> {
        ProtoKeySerialization serializeKey(Key key, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException;
    }

    public KeySerializer() {
        throw null;
    }

    public KeySerializer(Class cls, Class cls2) {
        this.keyClass = cls;
        this.serializationClass = cls2;
    }

    public static <KeyT extends Key, SerializationT extends Serialization> KeySerializer<KeyT, SerializationT> create(final KeySerializationFunction<KeyT, SerializationT> keySerializationFunction, Class<KeyT> cls, Class<SerializationT> cls2) {
        return (KeySerializer<KeyT, SerializationT>) new KeySerializer<KeyT, SerializationT>(cls, cls2) { // from class: com.google.crypto.tink.internal.KeySerializer.1
            @Override // com.google.crypto.tink.internal.KeySerializer
            public final SerializationT serializeKey(KeyT keyt, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
                return keySerializationFunction.serializeKey(keyt, secretKeyAccess);
            }
        };
    }

    public abstract SerializationT serializeKey(KeyT keyt, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException;
}
