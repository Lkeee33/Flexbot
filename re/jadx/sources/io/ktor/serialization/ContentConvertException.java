package io.ktor.serialization;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentConvertException.kt */
/* JADX INFO: loaded from: classes19.dex */
public class ContentConvertException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentConvertException(String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
