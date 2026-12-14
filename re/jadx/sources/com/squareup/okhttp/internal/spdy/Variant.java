package com.squareup.okhttp.internal.spdy;

import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes19.dex */
public interface Variant {
    FrameReader newReader(BufferedSource bufferedSource, boolean z2);

    FrameWriter newWriter(BufferedSink bufferedSink, boolean z2);
}
