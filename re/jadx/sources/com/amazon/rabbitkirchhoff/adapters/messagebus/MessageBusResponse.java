package com.amazon.rabbitkirchhoff.adapters.messagebus;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusAdapter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusResponse;", "", "request", "Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusRequest;", "id", "", "<init>", "(Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusRequest;Ljava/lang/String;)V", "getRequest", "()Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusRequest;", "getId", "()Ljava/lang/String;", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessageBusResponse {
    private final String id;
    private final MessageBusRequest request;

    public MessageBusResponse(MessageBusRequest request, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        this.id = str;
    }

    public /* synthetic */ MessageBusResponse(MessageBusRequest messageBusRequest, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageBusRequest, (i2 & 2) != 0 ? null : str);
    }

    public final String getId() {
        return this.id;
    }

    public final MessageBusRequest getRequest() {
        return this.request;
    }
}
