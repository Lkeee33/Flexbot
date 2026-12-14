package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class KeyParser<SerializationT extends Serialization> {
    public final Bytes objectIdentifier;
    public final Class<SerializationT> serializationClass;

    public interface KeyParsingFunction<SerializationT extends Serialization> {
        Key parseKey(SerializationT serializationt, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException;
    }

    public KeyParser() {
        throw null;
    }

    public KeyParser(Bytes bytes, Class cls) {
        this.objectIdentifier = bytes;
        this.serializationClass = cls;
    }

    public static <SerializationT extends Serialization> KeyParser<SerializationT> create(final KeyParsingFunction<SerializationT> keyParsingFunction, Bytes bytes, Class<SerializationT> cls) {
        return (KeyParser<SerializationT>) new KeyParser<SerializationT>(bytes, cls) { // from class: com.google.crypto.tink.internal.KeyParser.1
            @Override // com.google.crypto.tink.internal.KeyParser
            public final Key parseKey(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
                return keyParsingFunction.parseKey(protoKeySerialization, secretKeyAccess);
            }
        };
    }

    public abstract Key parseKey(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException;
}
