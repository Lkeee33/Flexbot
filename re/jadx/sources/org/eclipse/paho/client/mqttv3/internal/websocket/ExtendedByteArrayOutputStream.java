package org.eclipse.paho.client.mqttv3.internal.websocket;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes21.dex */
public final class ExtendedByteArrayOutputStream extends ByteArrayOutputStream {
    public final WebSocketNetworkModule webSocketNetworkModule;
    public final WebSocketSecureNetworkModule webSocketSecureNetworkModule;

    public ExtendedByteArrayOutputStream(WebSocketNetworkModule webSocketNetworkModule) {
        this.webSocketNetworkModule = webSocketNetworkModule;
        this.webSocketSecureNetworkModule = null;
    }

    public ExtendedByteArrayOutputStream(WebSocketSecureNetworkModule webSocketSecureNetworkModule) {
        this.webSocketNetworkModule = null;
        this.webSocketSecureNetworkModule = webSocketSecureNetworkModule;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        ByteBuffer byteBufferWrap;
        OutputStream outputStream;
        synchronized (this) {
            byteBufferWrap = ByteBuffer.wrap(toByteArray());
            reset();
        }
        byte[] bArrEncodeFrame = new WebSocketFrame((byte) 2, byteBufferWrap.array()).encodeFrame();
        WebSocketNetworkModule webSocketNetworkModule = this.webSocketNetworkModule;
        OutputStream outputStream2 = null;
        if (webSocketNetworkModule != null) {
            outputStream = webSocketNetworkModule.socket.getOutputStream();
        } else {
            WebSocketSecureNetworkModule webSocketSecureNetworkModule = this.webSocketSecureNetworkModule;
            outputStream = webSocketSecureNetworkModule != null ? webSocketSecureNetworkModule.socket.getOutputStream() : null;
        }
        outputStream.write(bArrEncodeFrame);
        WebSocketNetworkModule webSocketNetworkModule2 = this.webSocketNetworkModule;
        if (webSocketNetworkModule2 != null) {
            outputStream2 = webSocketNetworkModule2.socket.getOutputStream();
        } else {
            WebSocketSecureNetworkModule webSocketSecureNetworkModule2 = this.webSocketSecureNetworkModule;
            if (webSocketSecureNetworkModule2 != null) {
                outputStream2 = webSocketSecureNetworkModule2.socket.getOutputStream();
            }
        }
        outputStream2.flush();
    }
}
