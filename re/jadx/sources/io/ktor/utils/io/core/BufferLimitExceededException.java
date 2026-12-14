package io.ktor.utils.io.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Buffers.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BufferLimitExceededException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferLimitExceededException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
