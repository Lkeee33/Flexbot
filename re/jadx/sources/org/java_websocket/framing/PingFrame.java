package org.java_websocket.framing;

import org.java_websocket.enums.Opcode;

/* JADX INFO: loaded from: classes21.dex */
public class PingFrame extends DataFrame {
    public PingFrame() {
        super(Opcode.PING, 1);
    }
}
