package kotlinx.io.unsafe;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Segment;

/* JADX INFO: compiled from: UnsafeBufferOperations.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UnsafeBufferOperationsKt {
    private static final SegmentReadContext SegmentReadContextImpl = new SegmentReadContext() { // from class: kotlinx.io.unsafe.UnsafeBufferOperationsKt$SegmentReadContextImpl$1
        @Override // kotlinx.io.unsafe.SegmentReadContext
        public final byte getUnchecked(Segment segment, int i2) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            return segment.getUnchecked$kotlinx_io_core(i2);
        }
    };
    private static final SegmentWriteContext SegmentWriteContextImpl = new SegmentWriteContext() { // from class: kotlinx.io.unsafe.UnsafeBufferOperationsKt$SegmentWriteContextImpl$1
        @Override // kotlinx.io.unsafe.SegmentWriteContext
        public final void setUnchecked(Segment segment, byte b2, byte b3) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            byte[] bArr = segment.data;
            int i2 = segment.limit;
            bArr[i2] = b2;
            bArr[i2 + 1] = b3;
        }

        @Override // kotlinx.io.unsafe.SegmentWriteContext
        public final void setUnchecked(Segment segment, byte b2, byte b3, byte b4) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            byte[] bArr = segment.data;
            int i2 = segment.limit;
            bArr[i2] = b2;
            bArr[i2 + 1] = b3;
            bArr[i2 + 2] = b4;
        }

        @Override // kotlinx.io.unsafe.SegmentWriteContext
        public final void setUnchecked(Segment segment, byte b2, byte b3, byte b4, byte b5) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            byte[] bArr = segment.data;
            int i2 = segment.limit;
            bArr[i2] = b2;
            bArr[i2 + 1] = b3;
            bArr[i2 + 2] = b4;
            bArr[i2 + 3] = b5;
        }

        @Override // kotlinx.io.unsafe.SegmentWriteContext
        public final void setUnchecked(Segment segment, int i2, byte b2) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            segment.data[segment.limit + i2] = b2;
        }
    };
    private static final BufferIterationContext BufferIterationContextImpl = new BufferIterationContext() { // from class: kotlinx.io.unsafe.UnsafeBufferOperationsKt$BufferIterationContextImpl$1
        @Override // kotlinx.io.unsafe.SegmentReadContext
        public final byte getUnchecked(Segment segment, int i2) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            return UnsafeBufferOperationsKt.SegmentReadContextImpl.getUnchecked(segment, i2);
        }

        @Override // kotlinx.io.unsafe.BufferIterationContext
        public final Segment next(Segment segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            return segment.next;
        }
    };

    public static /* synthetic */ void getBufferIterationContextImpl$annotations() {
    }

    public static /* synthetic */ void getSegmentReadContextImpl$annotations() {
    }

    public static /* synthetic */ void getSegmentWriteContextImpl$annotations() {
    }

    public static final /* synthetic */ void withData(SegmentReadContext segmentReadContext, Segment segment, Function3<? super byte[], ? super Integer, ? super Integer, Unit> readAction) {
        Intrinsics.checkNotNullParameter(segmentReadContext, "<this>");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(readAction, "readAction");
        readAction.invoke(segment.data, Integer.valueOf(segment.pos), Integer.valueOf(segment.limit));
    }
}
