package com.google.protobuf;

/* JADX INFO: loaded from: classes15.dex */
public final class NewInstanceSchemaLite implements NewInstanceSchema {
    @Override // com.google.protobuf.NewInstanceSchema
    public final Object newInstance(Object obj) {
        GeneratedMessageLite.MethodToInvoke methodToInvoke = GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED;
        return ((GeneratedMessageLite) obj).dynamicMethod();
    }
}
