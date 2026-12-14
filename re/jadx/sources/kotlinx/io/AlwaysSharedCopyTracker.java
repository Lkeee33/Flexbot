package kotlinx.io;

import kotlin.Metadata;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/io/AlwaysSharedCopyTracker;", "Lkotlinx/io/SegmentCopyTracker;", "<init>", "()V", "kotlinx-io-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AlwaysSharedCopyTracker extends SegmentCopyTracker {
    public static final AlwaysSharedCopyTracker INSTANCE = new AlwaysSharedCopyTracker();

    private AlwaysSharedCopyTracker() {
    }

    @Override // kotlinx.io.SegmentCopyTracker
    public final void addCopy() {
    }

    @Override // kotlinx.io.SegmentCopyTracker
    public final boolean getShared() {
        return true;
    }

    @Override // kotlinx.io.SegmentCopyTracker
    public final boolean removeCopy() {
        return true;
    }
}
