package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes12.dex */
public interface MessageInfoFactory {
    boolean isSupported(Class<?> cls);

    MessageInfo messageInfoFor(Class<?> cls);
}
