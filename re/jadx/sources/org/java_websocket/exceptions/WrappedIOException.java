package org.java_websocket.exceptions;

import java.io.IOException;
import org.java_websocket.WebSocket;
import org.java_websocket.WebSocketImpl;

/* JADX INFO: loaded from: classes21.dex */
public final class WrappedIOException extends Exception {
    public final transient WebSocket connection;
    public final IOException ioException;

    public WrappedIOException(WebSocketImpl webSocketImpl, IOException iOException) {
        this.connection = webSocketImpl;
        this.ioException = iOException;
    }
}
