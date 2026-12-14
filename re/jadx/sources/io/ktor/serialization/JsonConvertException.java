package io.ktor.serialization;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentConvertException.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class JsonConvertException extends ContentConvertException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonConvertException(String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
