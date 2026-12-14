package com.amazon.rabbit.doorstepservices.presentation.exchangeoverview;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersistedEVCOutcomeLookupCommandHandler.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/MalformedPersistedEVCOutcomeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "<init>", "(Ljava/lang/RuntimeException;)V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class MalformedPersistedEVCOutcomeException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MalformedPersistedEVCOutcomeException(RuntimeException cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
