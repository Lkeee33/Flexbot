package com.amazon.rabbit.platform.messagebus;

import com.amazon.rabbit.android.messagebroker.GetUserDataMessageEmitterKt;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBrokerClient.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\u0007\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0016J2\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J.\u0010\u000e\u001a\u00020\u00032$\u0010\u0004\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u000f0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/MessageBrokerClient;", "", "isConnected", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "Lkotlin/Result;", "removeIsConnectedCallback", "publish", "message", "", "topic", "", "", GetUserDataMessageEmitterKt.SUBSCRIBE, "Lkotlin/Pair;", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageBrokerClient {

    /* JADX INFO: compiled from: MessageBrokerClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void removeIsConnectedCallback(MessageBrokerClient messageBrokerClient, Function1<? super Result<Unit>, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            MessageBrokerClient.super.removeIsConnectedCallback(callback);
        }
    }

    void isConnected(Function1<? super Result<Unit>, Unit> callback);

    void publish(byte[] message, String topic, Function1<? super Result<Boolean>, Unit> callback);

    default void removeIsConnectedCallback(Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    void subscribe(Function1<? super Result<Pair<byte[], String>>, Unit> callback);
}
