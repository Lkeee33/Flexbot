package com.amazon.rabbit.chat.bric;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatAgentClient.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0007H&J\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chat/bric/ChatAgentClient;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "setListener", "", "listener", "Lcom/amazon/rabbit/chat/bric/ChatAgentListener;", "startSubscription", "publishUserMessage", "userMessage", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ChatAgentClient {
    void destroy();

    CoroutineScope getCoroutineScope();

    Object publishUserMessage(String str, Continuation<? super Unit> continuation);

    void setListener(ChatAgentListener listener);

    void startSubscription();
}
