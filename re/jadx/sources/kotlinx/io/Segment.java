package kotlinx.io;

import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0012¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\f\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR*\u0010\u0010\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0017\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0011\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015¨\u0006\u001c"}, d2 = {"Lkotlinx/io/Segment;", "", "<init>", "()V", "", "pos", "I", "getPos", "()I", "setPos", "(I)V", "getPos$annotations", "limit", "getLimit", "setLimit", "getLimit$annotations", "next", "Lkotlinx/io/Segment;", "getNext", "()Lkotlinx/io/Segment;", "setNext", "(Lkotlinx/io/Segment;)V", "getNext$annotations", "prev", "getPrev", "setPrev", "getPrev$annotations", "Companion", "kotlinx-io-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Segment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final int SHARE_MINIMUM = 1024;
    public static final int SIZE = 8192;
    public SegmentCopyTracker copyTracker;
    public final byte[] data;
    public int limit;
    public Segment next;
    public boolean owner;
    public int pos;
    public Segment prev;

    /* JADX INFO: compiled from: Segment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lkotlinx/io/Segment$Companion;", "", "<init>", "()V", "", "SIZE", "I", "SHARE_MINIMUM", "kotlinx-io-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    private Segment() {
        this.data = new byte[8192];
        this.owner = true;
        this.copyTracker = null;
    }

    public /* synthetic */ Segment(int i2) {
        this();
    }

    public Segment(byte[] bArr, int i2, int i3, SegmentCopyTracker segmentCopyTracker) {
        this.data = bArr;
        this.pos = i2;
        this.limit = i3;
        this.copyTracker = segmentCopyTracker;
        this.owner = false;
    }

    public static /* synthetic */ void getLimit$annotations() {
    }

    public static /* synthetic */ void getNext$annotations() {
    }

    public static /* synthetic */ void getPos$annotations() {
    }

    public static /* synthetic */ void getPrev$annotations() {
    }

    public final Segment compact$kotlinx_io_core() {
        Segment segment = this.prev;
        if (segment == null) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(segment);
        if (segment.owner) {
            int i2 = this.limit - this.pos;
            Segment segment2 = this.prev;
            Intrinsics.checkNotNull(segment2);
            int i3 = 8192 - segment2.limit;
            Segment segment3 = this.prev;
            Intrinsics.checkNotNull(segment3);
            SegmentCopyTracker segmentCopyTracker = segment3.copyTracker;
            int i4 = 0;
            if (!(segmentCopyTracker != null ? segmentCopyTracker.getShared() : false)) {
                Segment segment4 = this.prev;
                Intrinsics.checkNotNull(segment4);
                i4 = segment4.pos;
            }
            if (i2 <= i3 + i4) {
                Segment segment5 = this.prev;
                Intrinsics.checkNotNull(segment5);
                writeTo$kotlinx_io_core(segment5, i2);
                if (pop$kotlinx_io_core() != null) {
                    throw new IllegalStateException("Check failed.");
                }
                SegmentPool.recycle(this);
                return segment5;
            }
        }
        return this;
    }

    public final int getRemainingCapacity() {
        return this.data.length - this.limit;
    }

    public final int getSize() {
        return this.limit - this.pos;
    }

    public final byte getUnchecked$kotlinx_io_core(int i2) {
        return this.data[this.pos + i2];
    }

    public final Segment pop$kotlinx_io_core() {
        Segment segment = this.next;
        Segment segment2 = this.prev;
        if (segment2 != null) {
            Intrinsics.checkNotNull(segment2);
            segment2.next = this.next;
        }
        Segment segment3 = this.next;
        if (segment3 != null) {
            Intrinsics.checkNotNull(segment3);
            segment3.prev = this.prev;
        }
        this.next = null;
        this.prev = null;
        return segment;
    }

    public final void push$kotlinx_io_core(Segment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        Segment segment2 = this.next;
        if (segment2 != null) {
            Intrinsics.checkNotNull(segment2);
            segment2.prev = segment;
        }
        this.next = segment;
    }

    public final void writeTo$kotlinx_io_core(Segment sink, int i2) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        if (sink.limit + i2 > 8192) {
            SegmentCopyTracker segmentCopyTracker = sink.copyTracker;
            if (segmentCopyTracker != null ? segmentCopyTracker.getShared() : false) {
                throw new IllegalArgumentException();
            }
            int i3 = sink.limit;
            int i4 = sink.pos;
            if ((i3 + i2) - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            ArraysKt___ArraysJvmKt.copyInto$default(bArr, bArr, 0, i4, i3, 2, (Object) null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = sink.data;
        int i5 = sink.limit;
        int i6 = this.pos;
        ArraysKt___ArraysJvmKt.copyInto(this.data, bArr2, i5, i6, i6 + i2);
        sink.limit += i2;
        this.pos += i2;
    }
}
