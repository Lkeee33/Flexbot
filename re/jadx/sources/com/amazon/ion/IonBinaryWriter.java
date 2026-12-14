package com.amazon.ion;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes24.dex */
@Deprecated
public interface IonBinaryWriter extends IonWriter {
    @Deprecated
    int byteSize();

    @Deprecated
    int getBytes(byte[] bArr, int i2, int i3) throws IOException;

    @Deprecated
    byte[] getBytes() throws IOException;

    @Deprecated
    int writeBytes(OutputStream outputStream) throws IOException;
}
