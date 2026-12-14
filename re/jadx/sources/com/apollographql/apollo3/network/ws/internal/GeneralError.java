package com.apollographql.apollo3.network.ws.internal;

import java.util.Map;

/* JADX INFO: compiled from: WsMessage.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class GeneralError implements Event {
    public final Map<String, Object> payload;

    public GeneralError(Map<String, ? extends Object> map) {
        this.payload = map;
    }
}
