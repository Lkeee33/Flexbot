package kotlinx.io.unsafe;

import kotlinx.io.Segment;

/* JADX INFO: compiled from: UnsafeBufferOperations.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface BufferIterationContext extends SegmentReadContext {
    Segment next(Segment segment);
}
