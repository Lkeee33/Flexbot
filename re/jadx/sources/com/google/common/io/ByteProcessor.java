package com.google.common.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public interface ByteProcessor<T> {
    T getResult();

    boolean processBytes() throws IOException;
}
