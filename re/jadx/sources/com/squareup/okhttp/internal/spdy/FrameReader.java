package com.squareup.okhttp.internal.spdy;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes19.dex */
public interface FrameReader extends Closeable {
    boolean nextFrame(SpdyConnection.Reader reader) throws IOException;

    void readConnectionPreface() throws IOException;
}
