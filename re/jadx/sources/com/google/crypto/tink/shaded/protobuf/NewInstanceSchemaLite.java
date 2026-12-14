package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes12.dex */
public final class NewInstanceSchemaLite implements NewInstanceSchema {
    @Override // com.google.crypto.tink.shaded.protobuf.NewInstanceSchema
    public final GeneratedMessageLite newInstance(Object obj) {
        return ((GeneratedMessageLite) obj).newMutableInstance$1();
    }
}
