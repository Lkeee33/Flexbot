package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public final class StructuralMessageInfo implements MessageInfo {

    public static final class Builder {
        public Builder() {
            new ArrayList();
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static Builder newBuilder(int i2) {
        Builder builder = new Builder();
        new ArrayList(i2);
        return builder;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public final MessageLite getDefaultInstance() {
        return null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public final ProtoSyntax getSyntax() {
        return null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public final boolean isMessageSetWireFormat() {
        return false;
    }
}
