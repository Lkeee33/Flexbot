package org.java_websocket;

import java.util.Collection;
import org.java_websocket.drafts.Draft;
import org.java_websocket.framing.DataFrame;
import org.java_websocket.framing.Framedata;

/* JADX INFO: loaded from: classes21.dex */
public interface WebSocket {
    void close(int i2);

    void close(int i2, String str);

    void closeConnection(String str);

    Draft getDraft();

    boolean isOpen();

    void send(String str);

    void sendFrame(Collection<Framedata> collection);

    void sendFrame(DataFrame dataFrame);
}
