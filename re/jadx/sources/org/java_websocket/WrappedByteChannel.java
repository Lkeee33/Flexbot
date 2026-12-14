package org.java_websocket;

import java.io.IOException;
import java.nio.channels.ByteChannel;

/* JADX INFO: loaded from: classes21.dex */
public interface WrappedByteChannel extends ByteChannel {
    boolean isNeedRead();

    boolean isNeedWrite();

    int readMore() throws IOException;

    void writeMore() throws IOException;
}
