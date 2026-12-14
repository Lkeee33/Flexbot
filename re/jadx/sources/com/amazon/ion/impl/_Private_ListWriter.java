package com.amazon.ion.impl;

import com.amazon.ion.IonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public interface _Private_ListWriter extends IonWriter {
    void writeBoolList(boolean[] zArr) throws IOException;

    void writeFloatList(double[] dArr) throws IOException;

    void writeFloatList(float[] fArr) throws IOException;

    void writeIntList(byte[] bArr) throws IOException;

    void writeIntList(int[] iArr) throws IOException;

    void writeIntList(long[] jArr) throws IOException;

    void writeIntList(short[] sArr) throws IOException;

    void writeStringList(String[] strArr) throws IOException;
}
