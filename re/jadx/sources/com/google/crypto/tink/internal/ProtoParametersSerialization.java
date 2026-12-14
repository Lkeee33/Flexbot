package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.util.Bytes;

/* JADX INFO: loaded from: classes12.dex */
public final class ProtoParametersSerialization implements Serialization {
    public final KeyTemplate keyTemplate;
    public final Bytes objectIdentifier;

    public ProtoParametersSerialization(KeyTemplate keyTemplate) {
        this.keyTemplate = keyTemplate;
        this.objectIdentifier = Util.toBytesFromPrintableAscii(keyTemplate.getTypeUrl());
    }

    public static ProtoParametersSerialization create(KeyTemplate keyTemplate) {
        return new ProtoParametersSerialization(keyTemplate);
    }

    public static ProtoParametersSerialization create(String str, OutputPrefixType outputPrefixType, MessageLite messageLite) {
        KeyTemplate.Builder builderNewBuilder = KeyTemplate.newBuilder();
        builderNewBuilder.setTypeUrl$1(str);
        builderNewBuilder.setOutputPrefixType(outputPrefixType);
        builderNewBuilder.setValue$1(messageLite.toByteString());
        return create(builderNewBuilder.build());
    }
}
