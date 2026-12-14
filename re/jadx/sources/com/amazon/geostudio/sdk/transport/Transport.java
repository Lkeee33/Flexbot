package com.amazon.geostudio.sdk.transport;

import com.amazon.geostudio.sdk.bridge.Message;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Transport.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/transport/Transport;", "", "start", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "message", "Lcom/amazon/geostudio/sdk/bridge/Message;", "setListener", "listener", "Lcom/amazon/geostudio/sdk/transport/Transport$Listener;", "stop", "destroy", "port", "", "getPort", "()Ljava/lang/Integer;", "Listener", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Transport {

    /* JADX INFO: compiled from: Transport.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/transport/Transport$Listener;", "", "onMessage", "", "message", "Lcom/amazon/geostudio/sdk/bridge/Message;", "onConnected", "onDisconnected", "onError", "error", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onConnected();

        void onDisconnected();

        void onError(Throwable error);

        void onMessage(Message message);
    }

    void destroy();

    Integer getPort();

    void send(Message message);

    void setListener(Listener listener);

    Object start(Continuation<? super Unit> continuation);

    void stop();
}
