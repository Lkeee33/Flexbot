package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ByteArrayInput {
    public final byte[] array;
    public final int endIndex;
    public int position;

    public ByteArrayInput(byte[] array, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
        this.endIndex = i2;
    }

    public final void ensureEnoughBytes(int i2) {
        int i3 = this.position;
        int i4 = this.endIndex;
        if (i2 <= i4 - i3) {
            return;
        }
        throw new SerializationException("Unexpected EOF, available " + (i4 - this.position) + " bytes, requested: " + i2);
    }

    public final int read() {
        int i2 = this.position;
        if (i2 >= this.endIndex) {
            return -1;
        }
        this.position = i2 + 1;
        return this.array[i2] & 255;
    }

    public final long readVarint64(boolean z2) {
        int i2 = this.position;
        int i3 = this.endIndex;
        if (i2 == i3) {
            if (z2) {
                return -1L;
            }
            throw new SerializationException("Unexpected EOF");
        }
        int i4 = i2 + 1;
        byte[] bArr = this.array;
        long j2 = bArr[i2];
        long j3 = 0;
        if (j2 >= 0) {
            this.position = i4;
            return j2;
        }
        if (i3 - i2 > 1) {
            int i5 = i2 + 2;
            long j4 = (((long) bArr[i4]) << 7) ^ j2;
            if (j4 < 0) {
                this.position = i5;
                return (-128) ^ j4;
            }
        }
        for (int i6 = 0; i6 < 64; i6 += 7) {
            int i7 = read();
            j3 |= ((long) (i7 & 127)) << i6;
            if ((i7 & 128) == 0) {
                return j3;
            }
        }
        throw new SerializationException("Input stream is malformed: Varint too long (exceeded 64 bits)");
    }
}
