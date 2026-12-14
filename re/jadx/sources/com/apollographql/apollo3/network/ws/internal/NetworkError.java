package com.apollographql.apollo3.network.ws.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WsMessage.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class NetworkError implements Event {
    public NetworkError(Exception cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
