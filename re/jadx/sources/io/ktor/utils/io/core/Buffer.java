package io.ktor.utils.io.core;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes19.dex */
@Deprecated
public class Buffer {
    public static final Companion Companion = new Companion(0);
    public static final int ReservedSize = 8;
    public final int capacity;
    public int limit;
    public final ByteBuffer memory;
    public int readPosition;
    public int startGap;
    public int writePosition;

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/core/Buffer$Companion;", "", "<init>", "()V", "", "ReservedSize", "I", "ktor-io"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Buffer(ByteBuffer memory) {
        Intrinsics.checkNotNullParameter(memory, "memory");
        this.memory = memory;
        this.limit = memory.limit();
        this.capacity = memory.limit();
    }

    public static void discardExact$default(Buffer buffer, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: discardExact");
        }
        if ((i3 & 1) != 0) {
            i2 = buffer.writePosition - buffer.readPosition;
        }
        buffer.discardExact(i2);
    }

    public static /* synthetic */ void rewind$default(Buffer buffer, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rewind");
        }
        if ((i3 & 1) != 0) {
            i2 = buffer.readPosition - buffer.startGap;
        }
        buffer.rewind(i2);
    }

    public final void commitWritten(int i2) {
        int i3 = this.writePosition;
        int i4 = i3 + i2;
        if (i2 < 0 || i4 > this.limit) {
            BufferKt.commitWrittenFailed(i2, this.limit - i3);
            throw new KotlinNothingValueException();
        }
        this.writePosition = i4;
    }

    public final void commitWrittenUntilIndex(int i2) {
        int i3 = this.limit;
        int i4 = this.writePosition;
        if (i2 < i4) {
            BufferKt.commitWrittenFailed(i2 - i4, i3 - i4);
            throw new KotlinNothingValueException();
        }
        if (i2 < i3) {
            this.writePosition = i2;
        } else if (i2 == i3) {
            this.writePosition = i2;
        } else {
            BufferKt.commitWrittenFailed(i2 - i4, i3 - i4);
            throw new KotlinNothingValueException();
        }
    }

    public final void discardExact(int i2) {
        if (i2 == 0) {
            return;
        }
        int i3 = this.readPosition;
        int i4 = i3 + i2;
        if (i2 < 0 || i4 > this.writePosition) {
            BufferKt.discardFailed(i2, this.writePosition - i3);
            throw new KotlinNothingValueException();
        }
        this.readPosition = i4;
    }

    public final void discardUntilIndex$ktor_io(int i2) {
        if (i2 < 0 || i2 > this.writePosition) {
            int i3 = this.readPosition;
            BufferKt.discardFailed(i2 - i3, this.writePosition - i3);
            throw new KotlinNothingValueException();
        }
        if (this.readPosition != i2) {
            this.readPosition = i2;
        }
    }

    public Buffer duplicate() {
        Buffer copy = new Buffer(this.memory);
        Intrinsics.checkNotNullParameter(copy, "copy");
        copy.limit = copy.limit;
        copy.startGap = copy.startGap;
        copy.readPosition = copy.readPosition;
        copy.writePosition = copy.writePosition;
        return copy;
    }

    public final byte readByte() {
        int i2 = this.readPosition;
        if (i2 == this.writePosition) {
            throw new EOFException("No readable bytes available.");
        }
        this.readPosition = i2 + 1;
        return this.memory.get(i2);
    }

    public final void releaseStartGap$ktor_io(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "newReadPosition shouldn't be negative: ").toString());
        }
        if (i2 > this.readPosition) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "newReadPosition shouldn't be ahead of the read position: ", " > ");
            sbM.append(this.readPosition);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        this.readPosition = i2;
        if (this.startGap > i2) {
            this.startGap = i2;
        }
    }

    public final void reserveEndGap() {
        int i2 = this.capacity - 8;
        if (i2 >= this.writePosition) {
            this.limit = i2;
            return;
        }
        if (i2 < 0) {
            BufferKt.endGapReservationFailedDueToCapacity(this, 8);
        }
        if (i2 < this.startGap) {
            BufferKt.endGapReservationFailedDueToStartGap(this, 8);
        }
        if (this.readPosition != this.writePosition) {
            BufferKt.endGapReservationFailedDueToContent(this, 8);
            return;
        }
        this.limit = i2;
        this.readPosition = i2;
        this.writePosition = i2;
    }

    public final void resetForWrite(int i2) {
        int i3 = this.startGap;
        this.readPosition = i3;
        this.writePosition = i3;
        this.limit = i2;
    }

    public final void rewind(int i2) {
        int i3 = this.readPosition;
        int i4 = i3 - i2;
        int i5 = this.startGap;
        if (i4 >= i5) {
            this.readPosition = i4;
        } else {
            BufferKt.rewindFailed(i2, i3 - i5);
            throw new KotlinNothingValueException();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Buffer[0x");
        String string = Integer.toString(hashCode(), CharsKt__CharJVMKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        sb.append("](");
        sb.append(this.writePosition - this.readPosition);
        sb.append(" used, ");
        sb.append(this.limit - this.writePosition);
        sb.append(" free, ");
        int i2 = this.startGap;
        int i3 = this.limit;
        int i4 = this.capacity;
        sb.append((i4 - i3) + i2);
        sb.append(" reserved of ");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, i4, ')');
    }

    public final int tryPeekByte() {
        int i2 = this.readPosition;
        if (i2 == this.writePosition) {
            return -1;
        }
        return this.memory.get(i2) & 255;
    }

    public final void writeByte(byte b2) {
        int i2 = this.writePosition;
        if (i2 == this.limit) {
            Intrinsics.checkNotNullParameter("No free space in the buffer to write a byte", "message");
            throw new InsufficientSpaceException("No free space in the buffer to write a byte");
        }
        this.memory.put(i2, b2);
        this.writePosition = i2 + 1;
    }
}
