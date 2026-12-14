package com.amazon.ion;

import java.io.InputStream;

/* JADX INFO: loaded from: classes24.dex */
public interface IonLob extends IonValue {
    int byteSize();

    @Override // com.amazon.ion.IonValue
    IonLob clone() throws UnknownSymbolException;

    byte[] getBytes();

    InputStream newInputStream();

    void setBytes(byte[] bArr);

    void setBytes(byte[] bArr, int i2, int i3);
}
