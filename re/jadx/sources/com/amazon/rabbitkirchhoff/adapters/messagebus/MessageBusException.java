package com.amazon.rabbitkirchhoff.adapters.messagebus;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusAdapter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "request", "Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusRequest;", "exception", "<init>", "(Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusRequest;Ljava/lang/Exception;)V", "getRequest", "()Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusRequest;", "getException", "()Ljava/lang/Exception;", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessageBusException extends Exception {
    private final Exception exception;
    private final MessageBusRequest request;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageBusException(MessageBusRequest request, Exception exception) {
        super(exception.getMessage(), exception.getCause());
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.request = request;
        this.exception = exception;
    }

    public final Exception getException() {
        return this.exception;
    }

    public final MessageBusRequest getRequest() {
        return this.request;
    }
}
