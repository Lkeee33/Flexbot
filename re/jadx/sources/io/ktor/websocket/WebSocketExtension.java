package io.ktor.websocket;

import java.util.List;

/* JADX INFO: compiled from: WebSocketExtension.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface WebSocketExtension<ConfigType> {
    boolean clientNegotiation();

    WebSocketExtensionFactory<ConfigType, ? extends WebSocketExtension<ConfigType>> getFactory();

    List<WebSocketExtensionHeader> getProtocols();

    Frame processIncomingFrame();

    Frame processOutgoingFrame();
}
