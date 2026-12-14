package io.ktor.utils.io.bits;

import a.D$$ExternalSyntheticOutline0;
import androidx.collection.SieveCacheKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PrimitiveArraysJvmKt {
    /* JADX INFO: renamed from: loadDoubleArray-9zorpBc, reason: not valid java name */
    public static final void m21435loadDoubleArray9zorpBc(ByteBuffer loadDoubleArray, int i2, double[] destination, int i3, int i4) {
        Intrinsics.checkNotNullParameter(loadDoubleArray, "$this$loadDoubleArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ByteBuffer byteBufferDuplicate = loadDoubleArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asDoubleBuffer().get(destination, i3, i4);
    }

    /* JADX INFO: renamed from: loadDoubleArray-9zorpBc, reason: not valid java name */
    public static final void m21436loadDoubleArray9zorpBc(ByteBuffer loadDoubleArray, long j2, double[] destination, int i2, int i3) {
        Intrinsics.checkNotNullParameter(loadDoubleArray, "$this$loadDoubleArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21435loadDoubleArray9zorpBc(loadDoubleArray, (int) j2, destination, i2, i3);
    }

    /* JADX INFO: renamed from: loadDoubleArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21437loadDoubleArray9zorpBc$default(ByteBuffer byteBuffer, int i2, double[] dArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = dArr.length - i3;
        }
        m21435loadDoubleArray9zorpBc(byteBuffer, i2, dArr, i3, i4);
    }

    /* JADX INFO: renamed from: loadDoubleArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21438loadDoubleArray9zorpBc$default(ByteBuffer byteBuffer, long j2, double[] dArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = dArr.length - i5;
        }
        m21436loadDoubleArray9zorpBc(byteBuffer, j2, dArr, i5, i3);
    }

    /* JADX INFO: renamed from: loadFloatArray-9zorpBc, reason: not valid java name */
    public static final void m21439loadFloatArray9zorpBc(ByteBuffer loadFloatArray, int i2, float[] destination, int i3, int i4) {
        Intrinsics.checkNotNullParameter(loadFloatArray, "$this$loadFloatArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ByteBuffer byteBufferDuplicate = loadFloatArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asFloatBuffer().get(destination, i3, i4);
    }

    /* JADX INFO: renamed from: loadFloatArray-9zorpBc, reason: not valid java name */
    public static final void m21440loadFloatArray9zorpBc(ByteBuffer loadFloatArray, long j2, float[] destination, int i2, int i3) {
        Intrinsics.checkNotNullParameter(loadFloatArray, "$this$loadFloatArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21439loadFloatArray9zorpBc(loadFloatArray, (int) j2, destination, i2, i3);
    }

    /* JADX INFO: renamed from: loadFloatArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21441loadFloatArray9zorpBc$default(ByteBuffer byteBuffer, int i2, float[] fArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = fArr.length - i3;
        }
        m21439loadFloatArray9zorpBc(byteBuffer, i2, fArr, i3, i4);
    }

    /* JADX INFO: renamed from: loadFloatArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21442loadFloatArray9zorpBc$default(ByteBuffer byteBuffer, long j2, float[] fArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = fArr.length - i5;
        }
        m21440loadFloatArray9zorpBc(byteBuffer, j2, fArr, i5, i3);
    }

    /* JADX INFO: renamed from: loadIntArray-9zorpBc, reason: not valid java name */
    public static final void m21443loadIntArray9zorpBc(ByteBuffer loadIntArray, int i2, int[] destination, int i3, int i4) {
        Intrinsics.checkNotNullParameter(loadIntArray, "$this$loadIntArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ByteBuffer byteBufferDuplicate = loadIntArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asIntBuffer().get(destination, i3, i4);
    }

    /* JADX INFO: renamed from: loadIntArray-9zorpBc, reason: not valid java name */
    public static final void m21444loadIntArray9zorpBc(ByteBuffer loadIntArray, long j2, int[] destination, int i2, int i3) {
        Intrinsics.checkNotNullParameter(loadIntArray, "$this$loadIntArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21443loadIntArray9zorpBc(loadIntArray, (int) j2, destination, i2, i3);
    }

    /* JADX INFO: renamed from: loadIntArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21445loadIntArray9zorpBc$default(ByteBuffer byteBuffer, int i2, int[] iArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = iArr.length - i3;
        }
        m21443loadIntArray9zorpBc(byteBuffer, i2, iArr, i3, i4);
    }

    /* JADX INFO: renamed from: loadIntArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21446loadIntArray9zorpBc$default(ByteBuffer byteBuffer, long j2, int[] iArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = iArr.length - i5;
        }
        m21444loadIntArray9zorpBc(byteBuffer, j2, iArr, i5, i3);
    }

    /* JADX INFO: renamed from: loadLongArray-9zorpBc, reason: not valid java name */
    public static final void m21447loadLongArray9zorpBc(ByteBuffer loadLongArray, int i2, long[] destination, int i3, int i4) {
        Intrinsics.checkNotNullParameter(loadLongArray, "$this$loadLongArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ByteBuffer byteBufferDuplicate = loadLongArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asLongBuffer().get(destination, i3, i4);
    }

    /* JADX INFO: renamed from: loadLongArray-9zorpBc, reason: not valid java name */
    public static final void m21448loadLongArray9zorpBc(ByteBuffer loadLongArray, long j2, long[] destination, int i2, int i3) {
        Intrinsics.checkNotNullParameter(loadLongArray, "$this$loadLongArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21447loadLongArray9zorpBc(loadLongArray, (int) j2, destination, i2, i3);
    }

    /* JADX INFO: renamed from: loadLongArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21449loadLongArray9zorpBc$default(ByteBuffer byteBuffer, int i2, long[] jArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = jArr.length - i3;
        }
        m21447loadLongArray9zorpBc(byteBuffer, i2, jArr, i3, i4);
    }

    /* JADX INFO: renamed from: loadLongArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21450loadLongArray9zorpBc$default(ByteBuffer byteBuffer, long j2, long[] jArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = jArr.length - i5;
        }
        m21448loadLongArray9zorpBc(byteBuffer, j2, jArr, i5, i3);
    }

    /* JADX INFO: renamed from: loadShortArray-9zorpBc, reason: not valid java name */
    public static final void m21451loadShortArray9zorpBc(ByteBuffer loadShortArray, int i2, short[] destination, int i3, int i4) {
        Intrinsics.checkNotNullParameter(loadShortArray, "$this$loadShortArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ByteBuffer byteBufferDuplicate = loadShortArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asShortBuffer().get(destination, i3, i4);
    }

    /* JADX INFO: renamed from: loadShortArray-9zorpBc, reason: not valid java name */
    public static final void m21452loadShortArray9zorpBc(ByteBuffer loadShortArray, long j2, short[] destination, int i2, int i3) {
        Intrinsics.checkNotNullParameter(loadShortArray, "$this$loadShortArray");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21451loadShortArray9zorpBc(loadShortArray, (int) j2, destination, i2, i3);
    }

    /* JADX INFO: renamed from: loadShortArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21453loadShortArray9zorpBc$default(ByteBuffer byteBuffer, int i2, short[] sArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = sArr.length - i3;
        }
        m21451loadShortArray9zorpBc(byteBuffer, i2, sArr, i3, i4);
    }

    /* JADX INFO: renamed from: loadShortArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21454loadShortArray9zorpBc$default(ByteBuffer byteBuffer, long j2, short[] sArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = sArr.length - i5;
        }
        m21452loadShortArray9zorpBc(byteBuffer, j2, sArr, i5, i3);
    }

    /* JADX INFO: renamed from: storeDoubleArray-9zorpBc, reason: not valid java name */
    public static final void m21455storeDoubleArray9zorpBc(ByteBuffer storeDoubleArray, int i2, double[] source, int i3, int i4) {
        Intrinsics.checkNotNullParameter(storeDoubleArray, "$this$storeDoubleArray");
        Intrinsics.checkNotNullParameter(source, "source");
        ByteBuffer byteBufferDuplicate = storeDoubleArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asDoubleBuffer().put(source, i3, i4);
    }

    /* JADX INFO: renamed from: storeDoubleArray-9zorpBc, reason: not valid java name */
    public static final void m21456storeDoubleArray9zorpBc(ByteBuffer storeDoubleArray, long j2, double[] source, int i2, int i3) {
        Intrinsics.checkNotNullParameter(storeDoubleArray, "$this$storeDoubleArray");
        Intrinsics.checkNotNullParameter(source, "source");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21455storeDoubleArray9zorpBc(storeDoubleArray, (int) j2, source, i2, i3);
    }

    /* JADX INFO: renamed from: storeDoubleArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21457storeDoubleArray9zorpBc$default(ByteBuffer byteBuffer, int i2, double[] dArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = dArr.length - i3;
        }
        m21455storeDoubleArray9zorpBc(byteBuffer, i2, dArr, i3, i4);
    }

    /* JADX INFO: renamed from: storeDoubleArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21458storeDoubleArray9zorpBc$default(ByteBuffer byteBuffer, long j2, double[] dArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = dArr.length - i5;
        }
        m21456storeDoubleArray9zorpBc(byteBuffer, j2, dArr, i5, i3);
    }

    /* JADX INFO: renamed from: storeFloatArray-9zorpBc, reason: not valid java name */
    public static final void m21459storeFloatArray9zorpBc(ByteBuffer storeFloatArray, int i2, float[] source, int i3, int i4) {
        Intrinsics.checkNotNullParameter(storeFloatArray, "$this$storeFloatArray");
        Intrinsics.checkNotNullParameter(source, "source");
        ByteBuffer byteBufferDuplicate = storeFloatArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asFloatBuffer().put(source, i3, i4);
    }

    /* JADX INFO: renamed from: storeFloatArray-9zorpBc, reason: not valid java name */
    public static final void m21460storeFloatArray9zorpBc(ByteBuffer storeFloatArray, long j2, float[] source, int i2, int i3) {
        Intrinsics.checkNotNullParameter(storeFloatArray, "$this$storeFloatArray");
        Intrinsics.checkNotNullParameter(source, "source");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21459storeFloatArray9zorpBc(storeFloatArray, (int) j2, source, i2, i3);
    }

    /* JADX INFO: renamed from: storeFloatArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21461storeFloatArray9zorpBc$default(ByteBuffer byteBuffer, int i2, float[] fArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = fArr.length - i3;
        }
        m21459storeFloatArray9zorpBc(byteBuffer, i2, fArr, i3, i4);
    }

    /* JADX INFO: renamed from: storeFloatArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21462storeFloatArray9zorpBc$default(ByteBuffer byteBuffer, long j2, float[] fArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = fArr.length - i5;
        }
        m21460storeFloatArray9zorpBc(byteBuffer, j2, fArr, i5, i3);
    }

    /* JADX INFO: renamed from: storeIntArray-9zorpBc, reason: not valid java name */
    public static final void m21463storeIntArray9zorpBc(ByteBuffer storeIntArray, int i2, int[] source, int i3, int i4) {
        Intrinsics.checkNotNullParameter(storeIntArray, "$this$storeIntArray");
        Intrinsics.checkNotNullParameter(source, "source");
        ByteBuffer byteBufferDuplicate = storeIntArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asIntBuffer().put(source, i3, i4);
    }

    /* JADX INFO: renamed from: storeIntArray-9zorpBc, reason: not valid java name */
    public static final void m21464storeIntArray9zorpBc(ByteBuffer storeIntArray, long j2, int[] source, int i2, int i3) {
        Intrinsics.checkNotNullParameter(storeIntArray, "$this$storeIntArray");
        Intrinsics.checkNotNullParameter(source, "source");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21463storeIntArray9zorpBc(storeIntArray, (int) j2, source, i2, i3);
    }

    /* JADX INFO: renamed from: storeIntArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21465storeIntArray9zorpBc$default(ByteBuffer byteBuffer, int i2, int[] iArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = iArr.length - i3;
        }
        m21463storeIntArray9zorpBc(byteBuffer, i2, iArr, i3, i4);
    }

    /* JADX INFO: renamed from: storeIntArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21466storeIntArray9zorpBc$default(ByteBuffer byteBuffer, long j2, int[] iArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = iArr.length - i5;
        }
        m21464storeIntArray9zorpBc(byteBuffer, j2, iArr, i5, i3);
    }

    /* JADX INFO: renamed from: storeLongArray-9zorpBc, reason: not valid java name */
    public static final void m21467storeLongArray9zorpBc(ByteBuffer storeLongArray, int i2, long[] source, int i3, int i4) {
        Intrinsics.checkNotNullParameter(storeLongArray, "$this$storeLongArray");
        Intrinsics.checkNotNullParameter(source, "source");
        ByteBuffer byteBufferDuplicate = storeLongArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asLongBuffer().put(source, i3, i4);
    }

    /* JADX INFO: renamed from: storeLongArray-9zorpBc, reason: not valid java name */
    public static final void m21468storeLongArray9zorpBc(ByteBuffer storeLongArray, long j2, long[] source, int i2, int i3) {
        Intrinsics.checkNotNullParameter(storeLongArray, "$this$storeLongArray");
        Intrinsics.checkNotNullParameter(source, "source");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21467storeLongArray9zorpBc(storeLongArray, (int) j2, source, i2, i3);
    }

    /* JADX INFO: renamed from: storeLongArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21469storeLongArray9zorpBc$default(ByteBuffer byteBuffer, int i2, long[] jArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = jArr.length - i3;
        }
        m21467storeLongArray9zorpBc(byteBuffer, i2, jArr, i3, i4);
    }

    /* JADX INFO: renamed from: storeLongArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21470storeLongArray9zorpBc$default(ByteBuffer byteBuffer, long j2, long[] jArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = jArr.length - i5;
        }
        m21468storeLongArray9zorpBc(byteBuffer, j2, jArr, i5, i3);
    }

    /* JADX INFO: renamed from: storeShortArray-9zorpBc, reason: not valid java name */
    public static final void m21471storeShortArray9zorpBc(ByteBuffer storeShortArray, int i2, short[] source, int i3, int i4) {
        Intrinsics.checkNotNullParameter(storeShortArray, "$this$storeShortArray");
        Intrinsics.checkNotNullParameter(source, "source");
        ByteBuffer byteBufferDuplicate = storeShortArray.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.asShortBuffer().put(source, i3, i4);
    }

    /* JADX INFO: renamed from: storeShortArray-9zorpBc, reason: not valid java name */
    public static final void m21472storeShortArray9zorpBc(ByteBuffer storeShortArray, long j2, short[] source, int i2, int i3) {
        Intrinsics.checkNotNullParameter(storeShortArray, "$this$storeShortArray");
        Intrinsics.checkNotNullParameter(source, "source");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21471storeShortArray9zorpBc(storeShortArray, (int) j2, source, i2, i3);
    }

    /* JADX INFO: renamed from: storeShortArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21473storeShortArray9zorpBc$default(ByteBuffer byteBuffer, int i2, short[] sArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = sArr.length - i3;
        }
        m21471storeShortArray9zorpBc(byteBuffer, i2, sArr, i3, i4);
    }

    /* JADX INFO: renamed from: storeShortArray-9zorpBc$default, reason: not valid java name */
    public static /* synthetic */ void m21474storeShortArray9zorpBc$default(ByteBuffer byteBuffer, long j2, short[] sArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = sArr.length - i5;
        }
        m21472storeShortArray9zorpBc(byteBuffer, j2, sArr, i5, i3);
    }

    private static final ByteBuffer withOffset(ByteBuffer byteBuffer, int i2) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i2);
        return byteBufferDuplicate;
    }
}
