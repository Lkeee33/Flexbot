package com.fasterxml.jackson.core.format;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface InputAccessor {
    boolean hasMoreBytes() throws IOException;

    byte nextByte() throws IOException;
}
