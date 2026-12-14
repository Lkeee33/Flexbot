package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ParametersParser<SerializationT extends Serialization> {
    public final Bytes objectIdentifier;
    public final Class<SerializationT> serializationClass;

    public interface ParametersParsingFunction<SerializationT extends Serialization> {
        Parameters parseParameters(SerializationT serializationt) throws GeneralSecurityException;
    }

    public ParametersParser() {
        throw null;
    }

    public ParametersParser(Bytes bytes, Class cls) {
        this.objectIdentifier = bytes;
        this.serializationClass = cls;
    }

    public static <SerializationT extends Serialization> ParametersParser<SerializationT> create(final ParametersParsingFunction<SerializationT> parametersParsingFunction, Bytes bytes, Class<SerializationT> cls) {
        return (ParametersParser<SerializationT>) new ParametersParser<SerializationT>(bytes, cls) { // from class: com.google.crypto.tink.internal.ParametersParser.1
            @Override // com.google.crypto.tink.internal.ParametersParser
            public final Parameters parseParameters(SerializationT serializationt) throws GeneralSecurityException {
                return parametersParsingFunction.parseParameters(serializationt);
            }
        };
    }

    public abstract Parameters parseParameters(SerializationT serializationt) throws GeneralSecurityException;
}
