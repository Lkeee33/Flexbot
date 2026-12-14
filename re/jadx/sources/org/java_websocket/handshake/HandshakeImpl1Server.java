package org.java_websocket.handshake;

/* JADX INFO: loaded from: classes21.dex */
public class HandshakeImpl1Server extends HandshakedataImpl1 implements ServerHandshakeBuilder {
    public String httpstatusmessage;

    @Override // org.java_websocket.handshake.ServerHandshake
    public final String getHttpStatusMessage() {
        return this.httpstatusmessage;
    }

    @Override // org.java_websocket.handshake.ServerHandshakeBuilder
    public final void setHttpStatusMessage(String str) {
        this.httpstatusmessage = str;
    }
}
