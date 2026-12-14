package kotlinx.io;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.unsafe.SegmentReadContext;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import kotlinx.io.unsafe.UnsafeBufferOperationsKt;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\r\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u0007\u0012\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR(\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00008VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lkotlinx/io/Buffer;", "Lkotlinx/io/Source;", "Lkotlinx/io/Sink;", "<init>", "()V", "Lkotlinx/io/Segment;", "head", "Lkotlinx/io/Segment;", "getHead", "()Lkotlinx/io/Segment;", "setHead", "(Lkotlinx/io/Segment;)V", "getHead$annotations", "tail", "getTail", "setTail", "getTail$annotations", "", "sizeMut", "J", "getSizeMut", "()J", "setSizeMut", "(J)V", "getSizeMut$annotations", "getBuffer", "()Lkotlinx/io/Buffer;", "getBuffer$annotations", "buffer", "kotlinx-io-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Buffer implements Source, Sink {
    public Segment head;
    public long sizeMut;
    public Segment tail;

    public static void copyTo$default(Buffer buffer, Buffer out, long j2, long j3, int i2, Object obj) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        if ((i2 & 4) != 0) {
            j3 = buffer.sizeMut;
        }
        long j5 = j3;
        buffer.getClass();
        Intrinsics.checkNotNullParameter(out, "out");
        _UtilKt.checkBounds(buffer.sizeMut, j4, j5);
        if (j4 == j5) {
            return;
        }
        long j6 = j5 - j4;
        out.sizeMut += j6;
        Segment segment = buffer.head;
        while (true) {
            Intrinsics.checkNotNull(segment);
            long j7 = segment.limit - segment.pos;
            if (j4 < j7) {
                break;
            }
            j4 -= j7;
            segment = segment.next;
        }
        while (j6 > 0) {
            Intrinsics.checkNotNull(segment);
            SegmentCopyTracker segmentCopyTrackerTracker = segment.copyTracker;
            if (segmentCopyTrackerTracker == null) {
                segmentCopyTrackerTracker = SegmentPool.tracker();
                segment.copyTracker = segmentCopyTrackerTracker;
            }
            byte[] bArr = segment.data;
            int i3 = segment.pos;
            int i4 = segment.limit;
            segmentCopyTrackerTracker.addCopy();
            Unit unit = Unit.INSTANCE;
            Segment segment2 = new Segment(bArr, i3, i4, segmentCopyTrackerTracker);
            int i5 = i3 + ((int) j4);
            segment2.pos = i5;
            segment2.limit = Math.min(i5 + ((int) j6), i4);
            if (out.head == null) {
                out.head = segment2;
                out.tail = segment2;
            } else {
                Segment segment3 = out.tail;
                Intrinsics.checkNotNull(segment3);
                segment3.push$kotlinx_io_core(segment2);
                out.tail = segment2;
            }
            j6 -= (long) (segment2.limit - segment2.pos);
            segment = segment.next;
            j4 = 0;
        }
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    public static /* synthetic */ void getHead$annotations() {
    }

    public static /* synthetic */ void getSizeMut$annotations() {
    }

    public static /* synthetic */ void getTail$annotations() {
    }

    public static /* synthetic */ void pushSegment$default(Buffer buffer, Segment segment, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if (buffer.head == null) {
            buffer.head = segment;
            buffer.tail = segment;
            return;
        }
        if (!z2) {
            Segment segment2 = buffer.tail;
            Intrinsics.checkNotNull(segment2);
            segment2.push$kotlinx_io_core(segment);
            buffer.tail = segment;
            return;
        }
        Segment segment3 = buffer.tail;
        Intrinsics.checkNotNull(segment3);
        segment3.push$kotlinx_io_core(segment);
        Segment segmentCompact$kotlinx_io_core = segment.compact$kotlinx_io_core();
        buffer.tail = segmentCompact$kotlinx_io_core;
        Intrinsics.checkNotNull(segmentCompact$kotlinx_io_core);
        if (segmentCompact$kotlinx_io_core.prev == null) {
            buffer.head = buffer.tail;
        }
    }

    @Override // java.lang.AutoCloseable, kotlinx.io.RawSink
    public final void close() {
    }

    public final long completeSegmentByteCount$kotlinx_io_core() {
        long j2 = this.sizeMut;
        if (j2 == 0) {
            return 0L;
        }
        Segment segment = this.tail;
        Intrinsics.checkNotNull(segment);
        int i2 = segment.limit;
        return (i2 >= 8192 || !segment.owner) ? j2 : j2 - ((long) (i2 - segment.pos));
    }

    @Override // kotlinx.io.Source
    public final boolean exhausted() {
        return this.sizeMut == 0;
    }

    @Override // kotlinx.io.RawSink, java.io.Flushable
    public final void flush() {
    }

    public final byte get(long j2) {
        long j3 = 0;
        if (j2 >= 0) {
            long j4 = this.sizeMut;
            if (j2 < j4) {
                if (j2 == 0) {
                    Segment segment = this.head;
                    Intrinsics.checkNotNull(segment);
                    return segment.getUnchecked$kotlinx_io_core(0);
                }
                Segment segment2 = this.head;
                if (segment2 == null) {
                    Intrinsics.checkNotNull(null);
                    throw null;
                }
                if (j4 - j2 >= j2) {
                    while (segment2 != null) {
                        long j5 = ((long) (segment2.limit - segment2.pos)) + j3;
                        if (j5 > j2) {
                            break;
                        }
                        segment2 = segment2.next;
                        j3 = j5;
                    }
                    Intrinsics.checkNotNull(segment2);
                    return segment2.getUnchecked$kotlinx_io_core((int) (j2 - j3));
                }
                Segment segment3 = this.tail;
                while (segment3 != null && j4 > j2) {
                    j4 -= (long) (segment3.limit - segment3.pos);
                    if (j4 <= j2) {
                        break;
                    }
                    segment3 = segment3.prev;
                }
                Intrinsics.checkNotNull(segment3);
                return segment3.getUnchecked$kotlinx_io_core((int) (j2 - j4));
            }
        }
        throw new IndexOutOfBoundsException(PendingValue$$ExternalSyntheticOutline0.m(this.sizeMut, "))", CCMParameters$$ExternalSyntheticOutline0.m(j2, "position (", ") is not within the range [0..size(")));
    }

    @Override // kotlinx.io.Source, kotlinx.io.Sink
    public final Buffer getBuffer() {
        return this;
    }

    @Override // kotlinx.io.Sink
    public final void hintEmit() {
    }

    @Override // kotlinx.io.Source
    public final int readAtMostTo(int i2, int i3, byte[] dst) {
        Intrinsics.checkNotNullParameter(dst, "sink");
        _UtilKt.checkBounds(dst.length, i2, i3);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i3 - i2, segment.getSize());
        Intrinsics.checkNotNullParameter(dst, "dst");
        int i4 = (i2 + iMin) - i2;
        byte[] bArr = segment.data;
        int i5 = segment.pos;
        ArraysKt___ArraysJvmKt.copyInto(bArr, dst, i2, i5, i5 + i4);
        segment.pos += i4;
        this.sizeMut -= (long) iMin;
        if (SegmentKt.isEmpty(segment)) {
            recycleHead$kotlinx_io_core();
        }
        return iMin;
    }

    @Override // kotlinx.io.RawSource
    public final long readAtMostTo(Buffer sink, long j2) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j2 < 0) {
            throw new IllegalArgumentException(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "byteCount (", ") < 0").toString());
        }
        long j3 = this.sizeMut;
        if (j3 == 0) {
            return -1L;
        }
        if (j2 > j3) {
            j2 = j3;
        }
        sink.write(this, j2);
        return j2;
    }

    @Override // kotlinx.io.Source
    public final byte readByte() throws EOFException {
        Segment segment = this.head;
        if (segment == null) {
            throwEof(1L);
            throw null;
        }
        int size = segment.getSize();
        if (size == 0) {
            recycleHead$kotlinx_io_core();
            return readByte();
        }
        byte[] bArr = segment.data;
        int i2 = segment.pos;
        segment.pos = i2 + 1;
        byte b2 = bArr[i2];
        this.sizeMut--;
        if (size == 1) {
            recycleHead$kotlinx_io_core();
        }
        return b2;
    }

    @Override // kotlinx.io.Source
    public final int readInt() throws EOFException {
        Segment segment = this.head;
        if (segment == null) {
            throwEof(4L);
            throw null;
        }
        int size = segment.getSize();
        if (size < 4) {
            require(4L);
            if (size == 0) {
                recycleHead$kotlinx_io_core();
                return readInt();
            }
            return (readShort() & 65535) | (readShort() << 16);
        }
        byte[] bArr = segment.data;
        int i2 = segment.pos;
        int i3 = (bArr[i2 + 3] & 255) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        segment.pos = i2 + 4;
        this.sizeMut -= 4;
        if (size == 4) {
            recycleHead$kotlinx_io_core();
        }
        return i3;
    }

    @Override // kotlinx.io.Source
    public final long readLong() throws EOFException {
        Segment segment = this.head;
        if (segment == null) {
            throwEof(8L);
            throw null;
        }
        int size = segment.getSize();
        if (size < 8) {
            require(8L);
            if (size != 0) {
                return (((long) readInt()) << 32) | (((long) readInt()) & 4294967295L);
            }
            recycleHead$kotlinx_io_core();
            return readLong();
        }
        byte[] bArr = segment.data;
        int i2 = segment.pos;
        long j2 = ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8) | (((long) bArr[i2 + 7]) & 255);
        segment.pos = i2 + 8;
        this.sizeMut -= 8;
        if (size == 8) {
            recycleHead$kotlinx_io_core();
        }
        return j2;
    }

    @Override // kotlinx.io.Source
    public final short readShort() throws EOFException {
        Segment segment = this.head;
        if (segment == null) {
            throwEof(2L);
            throw null;
        }
        int size = segment.getSize();
        if (size < 2) {
            require(2L);
            if (size == 0) {
                recycleHead$kotlinx_io_core();
                return readShort();
            }
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i2 = segment.pos;
        short s2 = (short) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
        segment.pos = i2 + 2;
        this.sizeMut -= 2;
        if (size == 2) {
            recycleHead$kotlinx_io_core();
        }
        return s2;
    }

    public final void recycleHead$kotlinx_io_core() {
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        Segment segment2 = segment.next;
        this.head = segment2;
        if (segment2 == null) {
            this.tail = null;
        } else {
            segment2.prev = null;
        }
        segment.next = null;
        SegmentPool.recycle(segment);
    }

    public final /* synthetic */ void recycleTail() {
        Segment segment = this.tail;
        Intrinsics.checkNotNull(segment);
        Segment segment2 = segment.prev;
        this.tail = segment2;
        if (segment2 == null) {
            this.head = null;
        } else {
            segment2.next = null;
        }
        segment.prev = null;
        SegmentPool.recycle(segment);
    }

    @Override // kotlinx.io.Source
    public final boolean request(long j2) {
        if (j2 >= 0) {
            return this.sizeMut >= j2;
        }
        throw new IllegalArgumentException(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "byteCount: ", " < 0").toString());
    }

    @Override // kotlinx.io.Source
    public final void require(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "byteCount: ").toString());
        }
        if (this.sizeMut >= j2) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.sizeMut + ", required: " + j2 + ')');
    }

    @Override // kotlinx.io.Source
    public final void skip(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "byteCount (", ") < 0").toString());
        }
        long j3 = j2;
        while (j3 > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j3, segment.limit - segment.pos);
            long j4 = iMin;
            this.sizeMut -= j4;
            j3 -= j4;
            int i2 = segment.pos + iMin;
            segment.pos = i2;
            if (i2 == segment.limit) {
                recycleHead$kotlinx_io_core();
            }
        }
    }

    public final void throwEof(long j2) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.sizeMut + ", required: " + j2 + ')');
    }

    public final String toString() {
        long j2 = this.sizeMut;
        if (j2 == 0) {
            return "Buffer(size=0)";
        }
        long j3 = 64;
        int iMin = (int) Math.min(j3, j2);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.sizeMut > j3 ? 1 : 0));
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
        int i2 = 0;
        for (Segment segment = this.head; segment != null; segment = segment.next) {
            SegmentReadContext segmentReadContext = UnsafeBufferOperationsKt.SegmentReadContextImpl;
            int i3 = 0;
            while (i2 < iMin && i3 < segment.getSize()) {
                int i4 = i3 + 1;
                byte unchecked = segmentReadContext.getUnchecked(segment, i3);
                i2++;
                sb.append(_UtilKt.getHEX_DIGIT_CHARS()[(unchecked >> 4) & 15]);
                sb.append(_UtilKt.getHEX_DIGIT_CHARS()[unchecked & 15]);
                i3 = i4;
            }
        }
        if (this.sizeMut > j3) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.sizeMut + " hex=" + ((Object) sb) + ')';
    }

    @Override // kotlinx.io.Source
    public final long transferTo(Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j2 = this.sizeMut;
        if (j2 > 0) {
            sink.write(this, j2);
        }
        return j2;
    }

    public final /* synthetic */ Segment writableSegment(int i2) {
        if (i2 < 1 || i2 > 8192) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "unexpected capacity (", "), should be in range [1, 8192]").toString());
        }
        Segment segment = this.tail;
        if (segment == null) {
            Segment segmentTake = SegmentPool.take();
            this.head = segmentTake;
            this.tail = segmentTake;
            return segmentTake;
        }
        Intrinsics.checkNotNull(segment);
        if (segment.limit + i2 <= 8192 && segment.owner) {
            return segment;
        }
        Segment segmentTake2 = SegmentPool.take();
        segment.push$kotlinx_io_core(segmentTake2);
        this.tail = segmentTake2;
        return segmentTake2;
    }

    @Override // kotlinx.io.RawSink
    public final void write(Buffer source, long j2) {
        Segment segmentTake;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        _UtilKt.checkOffsetAndCount(source.sizeMut, 0L, j2);
        long j3 = j2;
        while (j3 > 0) {
            Segment segment = source.head;
            Intrinsics.checkNotNull(segment);
            if (j3 < segment.getSize()) {
                Segment segment2 = this.tail;
                if (segment2 != null && segment2.owner) {
                    long j4 = ((long) segment2.limit) + j3;
                    SegmentCopyTracker segmentCopyTracker = segment2.copyTracker;
                    if (j4 - ((long) (segmentCopyTracker != null ? segmentCopyTracker.getShared() : false ? 0 : segment2.pos)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        Segment segment3 = source.head;
                        Intrinsics.checkNotNull(segment3);
                        segment3.writeTo$kotlinx_io_core(segment2, (int) j3);
                        source.sizeMut -= j3;
                        this.sizeMut += j3;
                        return;
                    }
                }
                Segment segment4 = source.head;
                Intrinsics.checkNotNull(segment4);
                int i2 = (int) j3;
                if (i2 <= 0) {
                    segment4.getClass();
                } else if (i2 <= segment4.limit - segment4.pos) {
                    if (i2 >= 1024) {
                        SegmentCopyTracker segmentCopyTrackerTracker = segment4.copyTracker;
                        if (segmentCopyTrackerTracker == null) {
                            segmentCopyTrackerTracker = SegmentPool.tracker();
                            segment4.copyTracker = segmentCopyTrackerTracker;
                        }
                        byte[] bArr = segment4.data;
                        int i3 = segment4.pos;
                        int i4 = segment4.limit;
                        segmentCopyTrackerTracker.addCopy();
                        Unit unit = Unit.INSTANCE;
                        segmentTake = new Segment(bArr, i3, i4, segmentCopyTrackerTracker);
                    } else {
                        segmentTake = SegmentPool.take();
                        byte[] bArr2 = segment4.data;
                        byte[] bArr3 = segmentTake.data;
                        int i5 = segment4.pos;
                        ArraysKt___ArraysJvmKt.copyInto$default(bArr2, bArr3, 0, i5, i5 + i2, 2, (Object) null);
                    }
                    segmentTake.limit = segmentTake.pos + i2;
                    segment4.pos += i2;
                    Segment segment5 = segment4.prev;
                    if (segment5 != null) {
                        Intrinsics.checkNotNull(segment5);
                        segment5.push$kotlinx_io_core(segmentTake);
                    } else {
                        segmentTake.next = segment4;
                        segment4.prev = segmentTake;
                    }
                    source.head = segmentTake;
                }
                throw new IllegalArgumentException("byteCount out of range");
            }
            Segment segment6 = source.head;
            Intrinsics.checkNotNull(segment6);
            long size = segment6.getSize();
            Segment segmentPop$kotlinx_io_core = segment6.pop$kotlinx_io_core();
            source.head = segmentPop$kotlinx_io_core;
            if (segmentPop$kotlinx_io_core == null) {
                source.tail = null;
            }
            if (this.head == null) {
                this.head = segment6;
                this.tail = segment6;
            } else {
                Segment segment7 = this.tail;
                Intrinsics.checkNotNull(segment7);
                segment7.push$kotlinx_io_core(segment6);
                Segment segmentCompact$kotlinx_io_core = segment6.compact$kotlinx_io_core();
                this.tail = segmentCompact$kotlinx_io_core;
                Intrinsics.checkNotNull(segmentCompact$kotlinx_io_core);
                if (segmentCompact$kotlinx_io_core.prev == null) {
                    this.head = this.tail;
                }
            }
            source.sizeMut -= size;
            this.sizeMut += size;
            j3 -= size;
        }
    }

    @Override // kotlinx.io.Sink
    public final void write(byte[] src, int i2, int i3) {
        Intrinsics.checkNotNullParameter(src, "source");
        _UtilKt.checkBounds(src.length, i2, i3);
        int i4 = i2;
        while (i4 < i3) {
            Segment segmentWritableSegment = writableSegment(1);
            int iMin = Math.min(i3 - i4, segmentWritableSegment.getRemainingCapacity()) + i4;
            Intrinsics.checkNotNullParameter(src, "src");
            ArraysKt___ArraysJvmKt.copyInto(src, segmentWritableSegment.data, segmentWritableSegment.limit, i4, iMin);
            segmentWritableSegment.limit = (iMin - i4) + segmentWritableSegment.limit;
            i4 = iMin;
        }
        this.sizeMut += (long) (i3 - i2);
    }

    @Override // kotlinx.io.Sink
    public final void writeByte(byte b2) {
        Segment segmentWritableSegment = writableSegment(1);
        byte[] bArr = segmentWritableSegment.data;
        int i2 = segmentWritableSegment.limit;
        segmentWritableSegment.limit = i2 + 1;
        bArr[i2] = b2;
        this.sizeMut++;
    }

    @Override // kotlinx.io.Sink
    public final void writeInt(int i2) {
        Segment segmentWritableSegment = writableSegment(4);
        byte[] bArr = segmentWritableSegment.data;
        int i3 = segmentWritableSegment.limit;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        segmentWritableSegment.limit = i3 + 4;
        this.sizeMut += 4;
    }

    @Override // kotlinx.io.Sink
    public final void writeLong(long j2) {
        Segment segmentWritableSegment = writableSegment(8);
        byte[] bArr = segmentWritableSegment.data;
        int i2 = segmentWritableSegment.limit;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        bArr[i2 + 1] = (byte) ((j2 >>> 48) & 255);
        bArr[i2 + 2] = (byte) ((j2 >>> 40) & 255);
        bArr[i2 + 3] = (byte) ((j2 >>> 32) & 255);
        bArr[i2 + 4] = (byte) ((j2 >>> 24) & 255);
        bArr[i2 + 5] = (byte) ((j2 >>> 16) & 255);
        bArr[i2 + 6] = (byte) ((j2 >>> 8) & 255);
        bArr[i2 + 7] = (byte) (j2 & 255);
        segmentWritableSegment.limit = i2 + 8;
        this.sizeMut += 8;
    }

    @Override // kotlinx.io.Sink
    public final void writeShort(short s2) {
        Segment segmentWritableSegment = writableSegment(2);
        byte[] bArr = segmentWritableSegment.data;
        int i2 = segmentWritableSegment.limit;
        bArr[i2] = (byte) ((s2 >>> 8) & 255);
        bArr[i2 + 1] = (byte) (s2 & 255);
        segmentWritableSegment.limit = i2 + 2;
        this.sizeMut += 2;
    }
}
