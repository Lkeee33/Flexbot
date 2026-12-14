package com.withpersona.sdk2.jsonlogic;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonLogicException.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class JsonLogicException extends Exception {
    public final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonLogicException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.message;
    }
}
