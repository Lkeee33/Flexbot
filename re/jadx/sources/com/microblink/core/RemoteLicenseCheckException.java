package com.microblink.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class RemoteLicenseCheckException extends InitializationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLicenseCheckException(String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
