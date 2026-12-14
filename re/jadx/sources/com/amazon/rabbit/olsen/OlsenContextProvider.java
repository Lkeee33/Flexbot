package com.amazon.rabbit.olsen;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: OlsenContextProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/olsen/OlsenContextProvider;", "", "name", "", "getName", "()Ljava/lang/String;", "getContext", "Lkotlinx/serialization/json/JsonElement;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OlsenContextProvider {
    Object getContext(Continuation<? super JsonElement> continuation);

    String getName();
}
