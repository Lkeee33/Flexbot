package io.ktor.utils.io.core;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import io.ktor.utils.io.bits.MemoryJvmKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BufferPrimitivesJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BufferPrimitivesJvmKt {
    public static final void readFully(Buffer buffer, ByteBuffer destination) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        int iRemaining = destination.remaining();
        ByteBuffer byteBuffer = buffer.memory;
        int i2 = buffer.readPosition;
        if (buffer.writePosition - i2 < iRemaining) {
            throw new EOFException(ArcMode$$ExternalSyntheticOutline0.m('.', iRemaining, "Not enough bytes to read a buffer content of size "));
        }
        MemoryJvmKt.m21428copyTo62zg_DM(byteBuffer, destination, i2);
        Unit unit = Unit.INSTANCE;
        buffer.discardExact(iRemaining);
    }

    public static final void writeFully(Buffer buffer, ByteBuffer source) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        ByteBuffer byteBuffer = buffer.memory;
        int i2 = buffer.writePosition;
        int i3 = buffer.limit - i2;
        if (i3 < iRemaining) {
            throw new InsufficientSpaceException("buffer content", iRemaining, i3);
        }
        MemoryJvmKt.m21432copyToSG11BkQ(source, byteBuffer, i2);
        buffer.commitWritten(iRemaining);
    }
}
