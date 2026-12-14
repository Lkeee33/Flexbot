package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ClientException;", "Ljava/lang/RuntimeException;", "<init>", "()V", "message", "", "(Ljava/lang/String;)V", "Companion", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ClientException extends RuntimeException {
    private static final long serialVersionUID = 123;

    public ClientException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
