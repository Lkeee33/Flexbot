package com.amazon.ion.impl;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes24.dex */
interface ByteBuffer {
    int getBytes(byte[] bArr, int i2, int i3);

    byte[] getBytes();

    ByteReader getReader();

    ByteWriter getWriter();

    void writeBytes(OutputStream outputStream) throws IOException;
}
