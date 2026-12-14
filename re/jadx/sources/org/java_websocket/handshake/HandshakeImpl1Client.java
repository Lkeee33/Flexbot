package org.java_websocket.handshake;

/* JADX INFO: loaded from: classes21.dex */
public class HandshakeImpl1Client extends HandshakedataImpl1 implements ClientHandshake {
    public String resourceDescriptor = "*";

    @Override // org.java_websocket.handshake.ClientHandshake
    public final String getResourceDescriptor() {
        return this.resourceDescriptor;
    }
}
