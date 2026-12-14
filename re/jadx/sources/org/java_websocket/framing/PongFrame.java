package org.java_websocket.framing;

import org.java_websocket.enums.Opcode;

/* JADX INFO: loaded from: classes21.dex */
public class PongFrame extends DataFrame {
    public PongFrame() {
        super(Opcode.PONG, 1);
    }
}
