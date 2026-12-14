package com.apollographql.apollo3.network.ws.internal;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WsMessage.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class OperationResponse implements Event {
    public final Map<String, Object> payload;

    public OperationResponse(String str, Map<String, ? extends Object> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
    }
}
