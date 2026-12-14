package com.amazon.ion.impl.bin;

import com.amazon.ion.IonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
@Deprecated
public interface _Private_IonRawWriter extends IonWriter {
    void addTypeAnnotationSymbol(int i2);

    void setFieldNameSymbol(int i2);

    void setTypeAnnotationSymbols(int... iArr);

    void writeString(byte[] bArr, int i2, int i3) throws IOException;

    void writeSymbolToken(int i2) throws IOException;
}
