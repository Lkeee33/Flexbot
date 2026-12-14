package io.ktor.websocket;

import io.ktor.websocket.WebSocketExtension;

/* JADX INFO: compiled from: WebSocketExtension.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface WebSocketExtensionFactory<ConfigType, ExtensionType extends WebSocketExtension<ConfigType>> {
    boolean getRsv1();

    boolean getRsv2();

    boolean getRsv3();
}
