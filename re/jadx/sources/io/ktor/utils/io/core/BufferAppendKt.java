package io.ktor.utils.io.core;

import io.ktor.utils.io.bits.Memory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BufferAppend.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BufferAppendKt {
    public static final int writeBufferAppend(Buffer buffer, Buffer other, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(other.writePosition - other.readPosition, i2);
        if (buffer.limit - buffer.writePosition <= iMin) {
            writeBufferAppendUnreserve(buffer, iMin);
        }
        Memory.m21414copyToJT6ljtQ(other.memory, buffer.memory, other.readPosition, iMin, buffer.writePosition);
        other.discardExact(iMin);
        buffer.commitWritten(iMin);
        return iMin;
    }

    private static final void writeBufferAppendUnreserve(Buffer buffer, int i2) {
        int i3 = buffer.limit;
        int i4 = buffer.writePosition;
        int i5 = buffer.capacity;
        if ((i5 - i3) + (i3 - i4) < i2) {
            throw new IllegalArgumentException("Can't append buffer: not enough free space at the end");
        }
        if ((i4 + i2) - i3 > 0) {
            buffer.limit = i5;
        }
    }

    public static final int writeBufferPrepend(Buffer buffer, Buffer other) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int i2 = other.writePosition;
        int i3 = other.readPosition;
        int i4 = i2 - i3;
        int i5 = buffer.readPosition;
        if (i5 < i4) {
            throw new IllegalArgumentException("Not enough space in the beginning to prepend bytes");
        }
        int i6 = i5 - i4;
        Memory.m21414copyToJT6ljtQ(other.memory, buffer.memory, i3, i4, i6);
        other.discardExact(i4);
        buffer.releaseStartGap$ktor_io(i6);
        return i4;
    }
}
