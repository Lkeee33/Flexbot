package kotlinx.io.unsafe;

import kotlinx.io.Segment;

/* JADX INFO: compiled from: UnsafeBufferOperations.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface SegmentWriteContext {
    void setUnchecked(Segment segment, byte b2, byte b3);

    void setUnchecked(Segment segment, byte b2, byte b3, byte b4);

    void setUnchecked(Segment segment, byte b2, byte b3, byte b4, byte b5);

    void setUnchecked(Segment segment, int i2, byte b2);
}
