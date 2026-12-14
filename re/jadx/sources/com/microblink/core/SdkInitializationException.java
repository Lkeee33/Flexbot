package com.microblink.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class SdkInitializationException extends InitializationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkInitializationException(SdkInitError reason) {
        super(reason.describe(), null);
        Intrinsics.checkNotNullParameter(reason, "reason");
    }
}
