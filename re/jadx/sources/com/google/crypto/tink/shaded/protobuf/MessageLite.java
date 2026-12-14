package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public interface MessageLite extends MessageLiteOrBuilder {

    public interface Builder extends MessageLiteOrBuilder, Cloneable {
        GeneratedMessageLite build();

        GeneratedMessageLite buildPartial();

        AbstractMessageLite.Builder mergeFrom(MessageLite messageLite);

        Builder mergeFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException;

        Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException;
    }

    int getSerializedSize();

    GeneratedMessageLite.Builder newBuilderForType();

    GeneratedMessageLite.Builder toBuilder();

    byte[] toByteArray();

    ByteString.LiteralByteString toByteString();

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;
}
