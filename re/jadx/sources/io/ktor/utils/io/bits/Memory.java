package io.ktor.utils.io.bits;

import a.D$$ExternalSyntheticOutline0;
import androidx.collection.SieveCacheKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.jayway.jsonpath.internal.function.text.Length;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
@JvmInline
public final class Memory {
    public static final Companion Companion = new Companion(0);
    private static final ByteBuffer Empty;
    public final ByteBuffer buffer;

    /* JADX INFO: compiled from: MemoryJvm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/bits/Memory$Companion;", "", "<init>", "()V", "ktor-io"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(0).order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "allocate(0).order(ByteOrder.BIG_ENDIAN)");
        Empty = m21413constructorimpl(byteBufferOrder);
    }

    public /* synthetic */ Memory(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Memory m21412boximpl(ByteBuffer byteBuffer) {
        return new Memory(byteBuffer);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static ByteBuffer m21413constructorimpl(ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return buffer;
    }

    /* JADX INFO: renamed from: copyTo-JT6ljtQ, reason: not valid java name */
    public static final void m21414copyToJT6ljtQ(ByteBuffer byteBuffer, ByteBuffer destination, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (byteBuffer.hasArray() && destination.hasArray() && !byteBuffer.isReadOnly() && !destination.isReadOnly()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + i2, destination.array(), destination.arrayOffset() + i4, i3);
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.limit(i2 + i3);
        ByteBuffer byteBufferDuplicate2 = destination.duplicate();
        byteBufferDuplicate2.position(i4);
        byteBufferDuplicate2.put(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: copyTo-JT6ljtQ, reason: not valid java name */
    public static final void m21415copyToJT6ljtQ(ByteBuffer byteBuffer, ByteBuffer destination, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        int i2 = (int) j2;
        if (j3 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j3, Length.TOKEN_NAME);
        }
        int i3 = (int) j3;
        if (j4 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j4, "destinationOffset");
        }
        m21414copyToJT6ljtQ(byteBuffer, destination, i2, i3, (int) j4);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m21416equalsimpl(ByteBuffer byteBuffer, Object obj) {
        return (obj instanceof Memory) && Intrinsics.areEqual(byteBuffer, ((Memory) obj).buffer);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m21417equalsimpl0(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        return Intrinsics.areEqual(byteBuffer, byteBuffer2);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static final long m21418getSizeimpl(ByteBuffer byteBuffer) {
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: getSize32-impl, reason: not valid java name */
    public static final int m21419getSize32impl(ByteBuffer byteBuffer) {
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m21420hashCodeimpl(ByteBuffer byteBuffer) {
        return byteBuffer.hashCode();
    }

    /* JADX INFO: renamed from: loadAt-impl, reason: not valid java name */
    public static final byte m21421loadAtimpl(ByteBuffer byteBuffer, int i2) {
        return byteBuffer.get(i2);
    }

    /* JADX INFO: renamed from: loadAt-impl, reason: not valid java name */
    public static final byte m21422loadAtimpl(ByteBuffer byteBuffer, long j2) {
        if (j2 < SieveCacheKt.NodeLinkMask) {
            return byteBuffer.get((int) j2);
        }
        throw D$$ExternalSyntheticOutline0.m(j2, "index");
    }

    /* JADX INFO: renamed from: slice-87lwejk, reason: not valid java name */
    public static final ByteBuffer m21423slice87lwejk(ByteBuffer byteBuffer, int i2, int i3) {
        return m21413constructorimpl(MemoryJvmKt.sliceSafe(byteBuffer, i2, i3));
    }

    /* JADX INFO: renamed from: slice-87lwejk, reason: not valid java name */
    public static final ByteBuffer m21424slice87lwejk(ByteBuffer byteBuffer, long j2, long j3) {
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        int i2 = (int) j2;
        if (j3 < SieveCacheKt.NodeLinkMask) {
            return m21423slice87lwejk(byteBuffer, i2, (int) j3);
        }
        throw D$$ExternalSyntheticOutline0.m(j3, Length.TOKEN_NAME);
    }

    /* JADX INFO: renamed from: storeAt-impl, reason: not valid java name */
    public static final void m21425storeAtimpl(ByteBuffer byteBuffer, int i2, byte b2) {
        byteBuffer.put(i2, b2);
    }

    /* JADX INFO: renamed from: storeAt-impl, reason: not valid java name */
    public static final void m21426storeAtimpl(ByteBuffer byteBuffer, long j2, byte b2) {
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, "index");
        }
        byteBuffer.put((int) j2, b2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m21427toStringimpl(ByteBuffer byteBuffer) {
        return "Memory(buffer=" + byteBuffer + ')';
    }

    public final boolean equals(Object obj) {
        return m21416equalsimpl(this.buffer, obj);
    }

    public final int hashCode() {
        return m21420hashCodeimpl(this.buffer);
    }

    public final String toString() {
        return m21427toStringimpl(this.buffer);
    }
}
