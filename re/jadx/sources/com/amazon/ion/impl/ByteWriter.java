package com.amazon.ion.impl;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes24.dex */
interface ByteWriter {
    void insert(int i2);

    int position();

    void position(int i2);

    void remove(int i2);

    void write(byte b2) throws IOException;

    void write(byte[] bArr, int i2, int i3) throws IOException;

    int writeDecimal(BigDecimal bigDecimal) throws IOException;

    int writeFloat(double d2) throws IOException;

    int writeIonInt(int i2, int i3) throws IOException;

    int writeIonInt(long j2, int i2) throws IOException;

    int writeString(String str) throws IOException;

    void writeTypeDesc(int i2) throws IOException;

    int writeTypeDescWithLength(int i2, int i3) throws IOException;

    int writeTypeDescWithLength(int i2, int i3, int i4) throws IOException;

    int writeVarInt(int i2, int i3, boolean z2) throws IOException;

    int writeVarInt(long j2, int i2, boolean z2) throws IOException;

    int writeVarUInt(int i2, int i3, boolean z2) throws IOException;

    int writeVarUInt(long j2, int i2, boolean z2) throws IOException;
}
