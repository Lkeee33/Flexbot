package com.amazon.rabbit.olsen.impl;

import com.amazon.rabbit.olsen.ConnectionConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConnectionConfigResolver.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/olsen/impl/ConnectionConfigResolver;", "", "resolve", "Lcom/amazon/rabbit/olsen/ConnectionConfig;", "config", "(Lcom/amazon/rabbit/olsen/ConnectionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "client-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectionConfigResolver {
    Object resolve(ConnectionConfig connectionConfig, Continuation<? super ConnectionConfig> continuation);
}
