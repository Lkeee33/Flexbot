package com.google.protobuf;

/* JADX INFO: loaded from: classes15.dex */
public interface MessageInfoFactory {
    boolean isSupported(Class<?> cls);

    MessageInfo messageInfoFor(Class<?> cls);
}
