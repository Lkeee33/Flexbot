package io.ktor.utils.io.bits;

import a.D$$ExternalSyntheticOutline0;
import androidx.collection.SieveCacheKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class MemoryJvmKt {
    /* JADX INFO: renamed from: copyTo-62zg_DM, reason: not valid java name */
    public static final void m21428copyTo62zg_DM(ByteBuffer copyTo, ByteBuffer destination, int i2) {
        Intrinsics.checkNotNullParameter(copyTo, "$this$copyTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        int iRemaining = destination.remaining();
        if (copyTo.hasArray() && !copyTo.isReadOnly() && destination.hasArray() && !destination.isReadOnly()) {
            int iPosition = destination.position();
            System.arraycopy(copyTo.array(), copyTo.arrayOffset() + i2, destination.array(), destination.arrayOffset() + iPosition, iRemaining);
            destination.position(iPosition + iRemaining);
        } else {
            ByteBuffer byteBufferDuplicate = copyTo.duplicate();
            byteBufferDuplicate.limit(iRemaining + i2);
            byteBufferDuplicate.position(i2);
            destination.put(byteBufferDuplicate);
        }
    }

    /* JADX INFO: renamed from: copyTo-62zg_DM, reason: not valid java name */
    public static final void m21429copyTo62zg_DM(ByteBuffer copyTo, ByteBuffer destination, long j2) {
        Intrinsics.checkNotNullParameter(copyTo, "$this$copyTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21428copyTo62zg_DM(copyTo, destination, (int) j2);
    }

    /* JADX INFO: renamed from: copyTo-9zorpBc, reason: not valid java name */
    public static final void m21430copyTo9zorpBc(ByteBuffer copyTo, byte[] destination, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(copyTo, "$this$copyTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (!copyTo.hasArray() || copyTo.isReadOnly()) {
            copyTo.duplicate().get(destination, i4, i3);
        } else {
            System.arraycopy(copyTo.array(), copyTo.arrayOffset() + i2, destination, i4, i3);
        }
    }

    /* JADX INFO: renamed from: copyTo-9zorpBc, reason: not valid java name */
    public static final void m21431copyTo9zorpBc(ByteBuffer copyTo, byte[] destination, long j2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(copyTo, "$this$copyTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        m21430copyTo9zorpBc(copyTo, destination, (int) j2, i2, i3);
    }

    /* JADX INFO: renamed from: copyTo-SG11BkQ, reason: not valid java name */
    public static final void m21432copyToSG11BkQ(ByteBuffer copyTo, ByteBuffer destination, int i2) {
        Intrinsics.checkNotNullParameter(copyTo, "$this$copyTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (!copyTo.hasArray() || copyTo.isReadOnly()) {
            sliceSafe(destination, i2, copyTo.remaining()).put(copyTo);
            return;
        }
        byte[] bArrArray = copyTo.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array()");
        int iPosition = copyTo.position() + copyTo.arrayOffset();
        int iRemaining = copyTo.remaining();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrArray, iPosition, iRemaining).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
        Memory.m21414copyToJT6ljtQ(Memory.m21413constructorimpl(byteBufferOrder), destination, 0, iRemaining, i2);
        copyTo.position(copyTo.limit());
    }

    /* JADX INFO: renamed from: fill-JT6ljtQ, reason: not valid java name */
    public static final void m21433fillJT6ljtQ(ByteBuffer fill, int i2, int i3, byte b2) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        int i4 = i3 + i2;
        while (i2 < i4) {
            fill.put(i2, b2);
            i2++;
        }
    }

    /* JADX INFO: renamed from: fill-JT6ljtQ, reason: not valid java name */
    public static final void m21434fillJT6ljtQ(ByteBuffer fill, long j2, long j3, byte b2) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        if (j2 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j2, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        int i2 = (int) j2;
        if (j3 >= SieveCacheKt.NodeLinkMask) {
            throw D$$ExternalSyntheticOutline0.m(j3, "count");
        }
        m21433fillJT6ljtQ(fill, i2, (int) j3, b2);
    }

    private static final ByteBuffer myDuplicate(ByteBuffer byteBuffer) {
        ByteBuffer myDuplicate$lambda$1 = byteBuffer.duplicate();
        Intrinsics.checkNotNullExpressionValue(myDuplicate$lambda$1, "myDuplicate$lambda$1");
        return myDuplicate$lambda$1;
    }

    private static final ByteBuffer mySlice(ByteBuffer byteBuffer) {
        ByteBuffer mySlice$lambda$2 = byteBuffer.slice();
        Intrinsics.checkNotNullExpressionValue(mySlice$lambda$2, "mySlice$lambda$2");
        return mySlice$lambda$2;
    }

    public static final ByteBuffer sliceSafe(ByteBuffer byteBuffer, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        ByteBuffer myDuplicate$lambda$1 = byteBuffer.duplicate();
        Intrinsics.checkNotNullExpressionValue(myDuplicate$lambda$1, "myDuplicate$lambda$1");
        myDuplicate$lambda$1.position(i2);
        myDuplicate$lambda$1.limit(i2 + i3);
        ByteBuffer mySlice$lambda$2 = myDuplicate$lambda$1.slice();
        Intrinsics.checkNotNullExpressionValue(mySlice$lambda$2, "mySlice$lambda$2");
        return mySlice$lambda$2;
    }

    private static final ByteBuffer suppressNullCheck(ByteBuffer byteBuffer) {
        return byteBuffer;
    }
}
