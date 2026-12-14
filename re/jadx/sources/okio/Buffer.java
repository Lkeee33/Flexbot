package okio;

import a.C0742g$$ExternalSyntheticOutline0;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.collection.SieveCacheKt;
import androidx.media3.common.C;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.google.common.base.Ascii;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.sf.scuba.smartcards.ISO7816;
import okhttp3.internal.connection.RealConnection;
import okio.internal._BufferKt;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lokio/Buffer;", "Lokio/BufferedSource;", "Lokio/BufferedSink;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "UnsafeCursor", "okio"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public Segment head;
    public long size;

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lokio/Buffer$UnsafeCursor;", "Ljava/io/Closeable;", "<init>", "()V", "okio"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public boolean readWrite;
        public Segment segment;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            this.segment = null;
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final int next() {
            long j2 = this.offset;
            Buffer buffer = this.buffer;
            Intrinsics.checkNotNull(buffer);
            if (j2 == buffer.size) {
                throw new IllegalStateException("no more bytes");
            }
            long j3 = this.offset;
            return seek(j3 == -1 ? 0L : j3 + ((long) (this.end - this.start)));
        }

        public final void resizeBuffer(long j2) {
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j3 = buffer.size;
            if (j2 <= j3) {
                if (j2 < 0) {
                    throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "newSize < 0: ").toString());
                }
                long j4 = j3 - j2;
                while (j4 > 0) {
                    Segment segment = buffer.head;
                    Intrinsics.checkNotNull(segment);
                    Segment segment2 = segment.prev;
                    Intrinsics.checkNotNull(segment2);
                    int i2 = segment2.limit;
                    long j5 = i2 - segment2.pos;
                    if (j5 > j4) {
                        segment2.limit = i2 - ((int) j4);
                        break;
                    } else {
                        buffer.head = segment2.pop();
                        SegmentPool.recycle(segment2);
                        j4 -= j5;
                    }
                }
                this.segment = null;
                this.offset = j2;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (j2 > j3) {
                long j6 = j2 - j3;
                int i3 = 1;
                boolean z2 = true;
                for (long j7 = 0; j6 > j7; j7 = 0) {
                    Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i3);
                    int iMin = (int) Math.min(j6, 8192 - segmentWritableSegment$okio.limit);
                    int i4 = segmentWritableSegment$okio.limit + iMin;
                    segmentWritableSegment$okio.limit = i4;
                    j6 -= (long) iMin;
                    if (z2) {
                        this.segment = segmentWritableSegment$okio;
                        this.offset = j3;
                        this.data = segmentWritableSegment$okio.data;
                        this.start = i4 - iMin;
                        this.end = i4;
                        z2 = false;
                    }
                    i3 = 1;
                }
            }
            buffer.size = j2;
        }

        public final int seek(long j2) {
            Segment segment;
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j2 >= -1) {
                long j3 = buffer.size;
                if (j2 <= j3) {
                    if (j2 == -1 || j2 == j3) {
                        this.segment = null;
                        this.offset = j2;
                        this.data = null;
                        this.start = -1;
                        this.end = -1;
                        return -1;
                    }
                    Segment segment2 = buffer.head;
                    Segment segment3 = this.segment;
                    long j4 = 0;
                    if (segment3 != null) {
                        long j5 = this.offset;
                        int i2 = this.start;
                        Intrinsics.checkNotNull(segment3);
                        long j6 = j5 - ((long) (i2 - segment3.pos));
                        if (j6 > j2) {
                            segment = segment2;
                            segment2 = this.segment;
                            j3 = j6;
                        } else {
                            segment = this.segment;
                            j4 = j6;
                        }
                    } else {
                        segment = segment2;
                    }
                    if (j3 - j2 > j2 - j4) {
                        while (true) {
                            Intrinsics.checkNotNull(segment);
                            long j7 = ((long) (segment.limit - segment.pos)) + j4;
                            if (j2 < j7) {
                                break;
                            }
                            segment = segment.next;
                            j4 = j7;
                        }
                    } else {
                        while (j3 > j2) {
                            Intrinsics.checkNotNull(segment2);
                            segment2 = segment2.prev;
                            Intrinsics.checkNotNull(segment2);
                            j3 -= (long) (segment2.limit - segment2.pos);
                        }
                        segment = segment2;
                        j4 = j3;
                    }
                    if (this.readWrite) {
                        Intrinsics.checkNotNull(segment);
                        if (segment.shared) {
                            byte[] bArr = segment.data;
                            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                            Segment segment4 = new Segment(bArrCopyOf, segment.pos, segment.limit, false, true);
                            if (buffer.head == segment) {
                                buffer.head = segment4;
                            }
                            segment.push(segment4);
                            Segment segment5 = segment4.prev;
                            Intrinsics.checkNotNull(segment5);
                            segment5.pop();
                            segment = segment4;
                        }
                    }
                    this.segment = segment;
                    this.offset = j2;
                    Intrinsics.checkNotNull(segment);
                    this.data = segment.data;
                    int i3 = segment.pos + ((int) (j2 - j4));
                    this.start = i3;
                    int i4 = segment.limit;
                    this.end = i4;
                    return i4 - i3;
                }
            }
            StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "offset=", " > size=");
            sbM.append(buffer.size);
            throw new ArrayIndexOutOfBoundsException(sbM.toString());
        }
    }

    /* JADX INFO: renamed from: okio.Buffer$inputStream$1, reason: invalid class name */
    /* JADX INFO: compiled from: Buffer.kt */
    public static final class AnonymousClass1 extends InputStream {
        public AnonymousClass1() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(Buffer.this.size, Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.InputStream
        public final int read() {
            Buffer buffer = Buffer.this;
            if (buffer.size > 0) {
                return buffer.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public final int read(byte[] sink, int i2, int i3) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return Buffer.this.read(sink, i2, i3);
        }

        public final String toString() {
            return Buffer.this + ".inputStream()";
        }
    }

    /* JADX INFO: renamed from: okio.Buffer$outputStream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Buffer.kt */
    public static final class C36701 extends OutputStream {
        public C36701() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
        }

        public final String toString() {
            return Buffer.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public final void write(int i2) {
            Buffer.this.m23043writeByte(i2);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] data, int i2, int i3) {
            Intrinsics.checkNotNullParameter(data, "data");
            Buffer.this.write(data, i2, i3);
        }
    }

    public static Buffer copyTo$default(Buffer buffer, OutputStream out, long j2, long j3, int i2, Object obj) throws IOException {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        if ((i2 & 4) != 0) {
            j3 = buffer.size - j4;
        }
        long j5 = j3;
        buffer.getClass();
        Intrinsics.checkNotNullParameter(out, "out");
        _UtilKt.checkOffsetAndCount(buffer.size, j4, j5);
        if (j5 != 0) {
            Segment segment = buffer.head;
            while (true) {
                Intrinsics.checkNotNull(segment);
                long j6 = segment.limit - segment.pos;
                if (j4 < j6) {
                    break;
                }
                j4 -= j6;
                segment = segment.next;
            }
            while (j5 > 0) {
                Intrinsics.checkNotNull(segment);
                int i3 = (int) (((long) segment.pos) + j4);
                int iMin = (int) Math.min(segment.limit - i3, j5);
                out.write(segment.data, i3, iMin);
                j5 -= (long) iMin;
                segment = segment.next;
                j4 = 0;
            }
        }
        return buffer;
    }

    public static Buffer copyTo$default(Buffer buffer, Buffer out, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        long j3 = j2;
        buffer.getClass();
        Intrinsics.checkNotNullParameter(out, "out");
        buffer.copyTo(out, j3, buffer.size - j3);
        return buffer;
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j2, long j3, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        buffer.copyTo(buffer2, j2, j3);
        return buffer;
    }

    public static UnsafeCursor readAndWriteUnsafe$default(Buffer buffer, UnsafeCursor unsafeCursor, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            unsafeCursor = _UtilKt.getDEFAULT__new_UnsafeCursor();
        }
        buffer.getClass();
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return _BufferKt.commonReadAndWriteUnsafe(buffer, unsafeCursor);
    }

    public static UnsafeCursor readUnsafe$default(Buffer buffer, UnsafeCursor unsafeCursor, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            unsafeCursor = _UtilKt.getDEFAULT__new_UnsafeCursor();
        }
        buffer.getClass();
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return _BufferKt.commonReadUnsafe(buffer, unsafeCursor);
    }

    public static Buffer writeTo$default(Buffer buffer, OutputStream out, long j2, int i2, Object obj) throws IOException {
        if ((i2 & 2) != 0) {
            j2 = buffer.size;
        }
        long j3 = j2;
        buffer.getClass();
        Intrinsics.checkNotNullParameter(out, "out");
        _UtilKt.checkOffsetAndCount(buffer.size, 0L, j3);
        Segment segment = buffer.head;
        while (j3 > 0) {
            Intrinsics.checkNotNull(segment);
            int iMin = (int) Math.min(j3, segment.limit - segment.pos);
            out.write(segment.data, segment.pos, iMin);
            int i3 = segment.pos + iMin;
            segment.pos = i3;
            long j4 = iMin;
            buffer.size -= j4;
            j3 -= j4;
            if (i3 == segment.limit) {
                Segment segmentPop = segment.pop();
                buffer.head = segmentPop;
                SegmentPool.recycle(segment);
                segment = segmentPop;
            }
        }
        return buffer;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public final Buffer buffer() {
        return this;
    }

    public final void clear() {
        skip(this.size);
    }

    public final Buffer clone() {
        Buffer buffer = new Buffer();
        if (this.size == 0) {
            return buffer;
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            Intrinsics.checkNotNull(segment3);
            Intrinsics.checkNotNull(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer.size = this.size;
        return buffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.Sink
    public final void close() {
    }

    public final long completeSegmentByteCount() {
        long j2 = this.size;
        if (j2 == 0) {
            return 0L;
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        Segment segment2 = segment.prev;
        Intrinsics.checkNotNull(segment2);
        int i2 = segment2.limit;
        return (i2 >= 8192 || !segment2.owner) ? j2 : j2 - ((long) (i2 - segment2.pos));
    }

    public final void copyTo(Buffer out, long j2, long j3) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j4 = j2;
        _UtilKt.checkOffsetAndCount(this.size, j4, j3);
        if (j3 == 0) {
            return;
        }
        out.size += j3;
        Segment segment = this.head;
        while (true) {
            Intrinsics.checkNotNull(segment);
            long j5 = segment.limit - segment.pos;
            if (j4 < j5) {
                break;
            }
            j4 -= j5;
            segment = segment.next;
        }
        long j6 = j3;
        while (j6 > 0) {
            Intrinsics.checkNotNull(segment);
            Segment segmentSharedCopy = segment.sharedCopy();
            int i2 = segmentSharedCopy.pos + ((int) j4);
            segmentSharedCopy.pos = i2;
            segmentSharedCopy.limit = Math.min(i2 + ((int) j6), segmentSharedCopy.limit);
            Segment segment2 = out.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                out.head = segmentSharedCopy;
            } else {
                Intrinsics.checkNotNull(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.checkNotNull(segment3);
                segment3.push(segmentSharedCopy);
            }
            j6 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
            segment = segment.next;
            j4 = 0;
        }
    }

    @Override // okio.BufferedSink
    public final BufferedSink emit() {
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink emitCompleteSegments() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        long j2 = this.size;
        Buffer buffer = (Buffer) obj;
        if (j2 != buffer.size) {
            return false;
        }
        if (j2 == 0) {
            return true;
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        Segment segment2 = buffer.head;
        Intrinsics.checkNotNull(segment2);
        int i2 = segment.pos;
        int i3 = segment2.pos;
        long j3 = 0;
        while (j3 < this.size) {
            long jMin = Math.min(segment.limit - i2, segment2.limit - i3);
            long j4 = 0;
            while (j4 < jMin) {
                int i4 = i2 + 1;
                int i5 = i3 + 1;
                if (segment.data[i2] != segment2.data[i3]) {
                    return false;
                }
                j4++;
                i2 = i4;
                i3 = i5;
            }
            if (i2 == segment.limit) {
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                i2 = segment.pos;
            }
            if (i3 == segment2.limit) {
                segment2 = segment2.next;
                Intrinsics.checkNotNull(segment2);
                i3 = segment2.pos;
            }
            j3 += jMin;
        }
        return true;
    }

    @Override // okio.BufferedSource
    public final boolean exhausted() {
        return this.size == 0;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public final Buffer getBuffer() {
        return this;
    }

    public final byte getByte(long j2) {
        _UtilKt.checkOffsetAndCount(this.size, j2, 1L);
        Segment segment = this.head;
        if (segment == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        long j3 = this.size;
        if (j3 - j2 < j2) {
            while (j3 > j2) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                j3 -= (long) (segment.limit - segment.pos);
            }
            Intrinsics.checkNotNull(segment);
            return segment.data[(int) ((((long) segment.pos) + j2) - j3)];
        }
        long j4 = 0;
        while (true) {
            long j5 = ((long) (segment.limit - segment.pos)) + j4;
            if (j5 > j2) {
                Intrinsics.checkNotNull(segment);
                return segment.data[(int) ((((long) segment.pos) + j2) - j4)];
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j4 = j5;
        }
    }

    public final int hashCode() {
        Segment segment = this.head;
        if (segment == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = segment.limit;
            for (int i4 = segment.pos; i4 < i3; i4++) {
                i2 = (i2 * 31) + segment.data[i4];
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
        } while (segment != this.head);
        return i2;
    }

    @Override // okio.BufferedSource
    public final long indexOf(byte b2, long j2, long j3) {
        Segment segment;
        long j4 = j2;
        long j5 = j3;
        long j6 = 0;
        if (0 > j4 || j4 > j5) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.size);
            FloatFloatMap$$ExternalSyntheticOutline1.m(j4, " fromIndex=", " toIndex=", sb);
            sb.append(j5);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j7 = this.size;
        if (j5 > j7) {
            j5 = j7;
        }
        long j8 = -1;
        if (j4 == j5 || (segment = this.head) == null) {
            return -1L;
        }
        if (j7 - j4 < j4) {
            while (j7 > j4) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                j7 -= (long) (segment.limit - segment.pos);
            }
            while (j7 < j5) {
                byte[] bArr = segment.data;
                long j9 = j8;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j5) - j7);
                for (int i2 = (int) ((((long) segment.pos) + j4) - j7); i2 < iMin; i2++) {
                    if (bArr[i2] == b2) {
                        return ((long) (i2 - segment.pos)) + j7;
                    }
                }
                j7 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                j8 = j9;
                j4 = j7;
            }
            return j8;
        }
        while (true) {
            long j10 = ((long) (segment.limit - segment.pos)) + j6;
            if (j10 > j4) {
                break;
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j6 = j10;
        }
        while (j6 < j5) {
            byte[] bArr2 = segment.data;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j5) - j6);
            for (int i3 = (int) ((((long) segment.pos) + j4) - j6); i3 < iMin2; i3++) {
                if (bArr2[i3] == b2) {
                    return ((long) (i3 - segment.pos)) + j6;
                }
            }
            j6 += (long) (segment.limit - segment.pos);
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j4 = j6;
        }
        return -1L;
    }

    public final long indexOf(long j2, ByteString bytes) throws IOException {
        long j3 = j2;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.getSize$okio() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j4 = 0;
        if (j3 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j3, "fromIndex < 0: ").toString());
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        long j5 = this.size;
        if (j5 - j3 < j3) {
            while (j5 > j3) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                j5 -= (long) (segment.limit - segment.pos);
            }
            byte[] bArrInternalArray$okio = bytes.internalArray$okio();
            byte b2 = bArrInternalArray$okio[0];
            int size$okio = bytes.getSize$okio();
            long j6 = (this.size - ((long) size$okio)) + 1;
            while (j5 < j6) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j6) - j5);
                for (int i2 = (int) ((((long) segment.pos) + j3) - j5); i2 < iMin; i2++) {
                    if (bArr[i2] == b2 && _BufferKt.rangeEquals(segment, i2 + 1, bArrInternalArray$okio, 1, size$okio)) {
                        return ((long) (i2 - segment.pos)) + j5;
                    }
                }
                j5 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                j3 = j5;
            }
            return -1L;
        }
        while (true) {
            long j7 = ((long) (segment.limit - segment.pos)) + j4;
            if (j7 > j3) {
                break;
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j4 = j7;
        }
        byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
        byte b3 = bArrInternalArray$okio2[0];
        int size$okio2 = bytes.getSize$okio();
        long j8 = (this.size - ((long) size$okio2)) + 1;
        while (j4 < j8) {
            byte[] bArr2 = segment.data;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j8) - j4);
            for (int i3 = (int) ((((long) segment.pos) + j3) - j4); i3 < iMin2; i3++) {
                if (bArr2[i3] == b3 && _BufferKt.rangeEquals(segment, i3 + 1, bArrInternalArray$okio2, 1, size$okio2)) {
                    return ((long) (i3 - segment.pos)) + j4;
                }
            }
            j4 += (long) (segment.limit - segment.pos);
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j3 = j4;
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public final long indexOf(ByteString bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return indexOf(0L, bytes);
    }

    public final long indexOfElement(long j2, ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long j3 = 0;
        if (j2 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "fromIndex < 0: ").toString());
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        long j4 = this.size;
        if (j4 - j2 < j2) {
            while (j4 > j2) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                j4 -= (long) (segment.limit - segment.pos);
            }
            if (targetBytes.getSize$okio() == 2) {
                byte bInternalGet$okio = targetBytes.internalGet$okio(0);
                byte bInternalGet$okio2 = targetBytes.internalGet$okio(1);
                while (j4 < this.size) {
                    byte[] bArr = segment.data;
                    int i2 = segment.limit;
                    for (int i3 = (int) ((((long) segment.pos) + j2) - j4); i3 < i2; i3++) {
                        byte b2 = bArr[i3];
                        if (b2 == bInternalGet$okio || b2 == bInternalGet$okio2) {
                            return ((long) (i3 - segment.pos)) + j4;
                        }
                    }
                    j4 += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j2 = j4;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (j4 < this.size) {
                    byte[] bArr2 = segment.data;
                    int i4 = segment.limit;
                    for (int i5 = (int) ((((long) segment.pos) + j2) - j4); i5 < i4; i5++) {
                        byte b3 = bArr2[i5];
                        for (byte b4 : bArrInternalArray$okio) {
                            if (b3 == b4) {
                                return ((long) (i5 - segment.pos)) + j4;
                            }
                        }
                    }
                    j4 += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j2 = j4;
                }
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (segment.limit - segment.pos)) + j3;
            if (j5 > j2) {
                break;
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j3 = j5;
        }
        if (targetBytes.getSize$okio() == 2) {
            byte bInternalGet$okio3 = targetBytes.internalGet$okio(0);
            byte bInternalGet$okio4 = targetBytes.internalGet$okio(1);
            while (j3 < this.size) {
                byte[] bArr3 = segment.data;
                int i6 = segment.limit;
                for (int i7 = (int) ((((long) segment.pos) + j2) - j3); i7 < i6; i7++) {
                    byte b5 = bArr3[i7];
                    if (b5 == bInternalGet$okio3 || b5 == bInternalGet$okio4) {
                        return ((long) (i7 - segment.pos)) + j3;
                    }
                }
                j3 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                j2 = j3;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (j3 < this.size) {
                byte[] bArr4 = segment.data;
                int i8 = segment.limit;
                for (int i9 = (int) ((((long) segment.pos) + j2) - j3); i9 < i8; i9++) {
                    byte b6 = bArr4[i9];
                    for (byte b7 : bArrInternalArray$okio2) {
                        if (b6 == b7) {
                            return ((long) (i9 - segment.pos)) + j3;
                        }
                    }
                }
                j3 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                j2 = j3;
            }
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public final long indexOfElement(ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return indexOfElement(0L, targetBytes);
    }

    @Override // okio.BufferedSource
    public final InputStream inputStream() {
        return new AnonymousClass1();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // okio.BufferedSink
    public final OutputStream outputStream() {
        return new C36701();
    }

    @Override // okio.BufferedSource
    public final BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public final boolean rangeEquals(long j2, ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int size$okio = bytes.getSize$okio();
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j2 >= 0 && size$okio >= 0 && this.size - j2 >= size$okio && bytes.getSize$okio() >= size$okio) {
            for (int i2 = 0; i2 < size$okio; i2++) {
                if (getByte(((long) i2) + j2) == bytes.internalGet$okio(i2)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), segment.limit - segment.pos);
        sink.put(segment.data, segment.pos, iMin);
        int i2 = segment.pos + iMin;
        segment.pos = i2;
        this.size -= (long) iMin;
        if (i2 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public final int read(byte[] sink, int i2, int i3) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        _UtilKt.checkOffsetAndCount(sink.length, i2, i3);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i3, segment.limit - segment.pos);
        byte[] bArr = segment.data;
        int i4 = segment.pos;
        ArraysKt___ArraysJvmKt.copyInto(bArr, sink, i2, i4, i4 + iMin);
        int i5 = segment.pos + iMin;
        segment.pos = i5;
        this.size -= (long) iMin;
        if (i5 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // okio.Source
    public final long read(Buffer sink, long j2) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j2 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "byteCount < 0: ").toString());
        }
        long j3 = this.size;
        if (j3 == 0) {
            return -1L;
        }
        if (j2 > j3) {
            j2 = j3;
        }
        sink.write(this, j2);
        return j2;
    }

    @Override // okio.BufferedSource
    public final long readAll(Sink sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j2 = this.size;
        if (j2 > 0) {
            sink.write(this, j2);
        }
        return j2;
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        if (this.size == 0) {
            throw new EOFException();
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        int i2 = segment.pos;
        int i3 = segment.limit;
        int i4 = i2 + 1;
        byte b2 = segment.data[i2];
        this.size--;
        if (i4 != i3) {
            segment.pos = i4;
            return b2;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return b2;
    }

    @Override // okio.BufferedSource
    public final byte[] readByteArray() {
        return readByteArray(this.size);
    }

    @Override // okio.BufferedSource
    public final byte[] readByteArray(long j2) throws EOFException {
        if (j2 < 0 || j2 > SieveCacheKt.NodeLinkMask) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "byteCount: ").toString());
        }
        if (this.size < j2) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j2];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    public final ByteString readByteString() {
        return readByteString(this.size);
    }

    @Override // okio.BufferedSource
    public final ByteString readByteString(long j2) throws EOFException {
        if (j2 < 0 || j2 > SieveCacheKt.NodeLinkMask) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "byteCount: ").toString());
        }
        if (this.size < j2) {
            throw new EOFException();
        }
        if (j2 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new ByteString(readByteArray(j2));
        }
        ByteString byteStringSnapshot = snapshot((int) j2);
        skip(j2);
        return byteStringSnapshot;
    }

    @Override // okio.BufferedSource
    public final long readDecimalLong() throws EOFException {
        long j2;
        byte b2;
        long j3 = 0;
        if (this.size == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z2 = false;
        long j4 = 0;
        long j5 = -7;
        boolean z3 = false;
        loop0: while (true) {
            Segment segment = this.head;
            Intrinsics.checkNotNull(segment);
            byte[] bArr = segment.data;
            int i3 = segment.pos;
            int i4 = segment.limit;
            while (true) {
                if (i3 >= i4) {
                    j2 = j3;
                    break;
                }
                b2 = bArr[i3];
                byte b3 = (byte) 48;
                j2 = j3;
                if (b2 >= b3 && b2 <= ((byte) 57)) {
                    int i5 = b3 - b2;
                    if (j4 < -922337203685477580L || (j4 == -922337203685477580L && i5 < j5)) {
                        break loop0;
                    }
                    j4 = (j4 * 10) + ((long) i5);
                } else {
                    if (b2 != ((byte) 45) || i2 != 0) {
                        z3 = true;
                        break;
                    }
                    j5--;
                    z2 = true;
                }
                i3++;
                i2++;
                j3 = j2;
            }
            if (i3 == i4) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i3;
            }
            if (z3 || this.head == null) {
                long j6 = this.size - ((long) i2);
                this.size = j6;
                if (i2 >= (z2 ? 2 : 1)) {
                    return z2 ? j4 : -j4;
                }
                if (j6 == j2) {
                    throw new EOFException();
                }
                StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(z2 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                sbM.append(_UtilKt.toHexString(getByte(j2)));
                throw new NumberFormatException(sbM.toString());
            }
            j3 = j2;
        }
        Buffer buffer = new Buffer();
        buffer.m23044writeDecimalLong(j4);
        buffer.m23043writeByte((int) b2);
        if (!z2) {
            buffer.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(buffer.readUtf8()));
    }

    @Override // okio.BufferedSource
    public final void readFully(Buffer sink, long j2) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j3 = this.size;
        if (j3 >= j2) {
            sink.write(this, j2);
        } else {
            sink.write(this, j3);
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i2 = 0;
        while (i2 < sink.length) {
            int i3 = read(sink, i2, sink.length - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
    }

    @Override // okio.BufferedSource
    public final long readHexadecimalUnsignedLong() throws EOFException {
        int i2;
        if (this.size == 0) {
            throw new EOFException();
        }
        int i3 = 0;
        boolean z2 = false;
        long j2 = 0;
        do {
            Segment segment = this.head;
            Intrinsics.checkNotNull(segment);
            byte[] bArr = segment.data;
            int i4 = segment.pos;
            int i5 = segment.limit;
            while (i4 < i5) {
                byte b2 = bArr[i4];
                byte b3 = (byte) 48;
                if (b2 < b3 || b2 > ((byte) 57)) {
                    byte b4 = (byte) 97;
                    if ((b2 < b4 || b2 > ((byte) 102)) && (b2 < (b4 = (byte) 65) || b2 > ((byte) 70))) {
                        if (i3 != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + _UtilKt.toHexString(b2));
                    }
                    i2 = (b2 - b4) + 10;
                } else {
                    i2 = b2 - b3;
                }
                if (((-1152921504606846976L) & j2) != 0) {
                    Buffer buffer = new Buffer();
                    buffer.m23045writeHexadecimalUnsignedLong(j2);
                    buffer.m23043writeByte((int) b2);
                    throw new NumberFormatException("Number too large: ".concat(buffer.readUtf8()));
                }
                j2 = (j2 << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i4;
            }
            if (z2) {
                break;
            }
        } while (this.head != null);
        this.size -= (long) i3;
        return j2;
    }

    @Override // okio.BufferedSource
    public final int readInt() throws EOFException {
        if (this.size < 4) {
            throw new EOFException();
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        int i2 = segment.pos;
        int i3 = segment.limit;
        if (i3 - i2 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i4 = i2 + 3;
        int i5 = ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        int i6 = i2 + 4;
        int i7 = (bArr[i4] & 255) | i5;
        this.size -= 4;
        if (i6 != i3) {
            segment.pos = i6;
            return i7;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return i7;
    }

    @Override // okio.BufferedSource
    public final int readIntLe() throws EOFException {
        return _UtilKt.reverseBytes(readInt());
    }

    @Override // okio.BufferedSource
    public final long readLong() throws EOFException {
        if (this.size < 8) {
            throw new EOFException();
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        int i2 = segment.pos;
        int i3 = segment.limit;
        if (i3 - i2 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = segment.data;
        int i4 = i2 + 7;
        long j2 = ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8);
        int i5 = i2 + 8;
        long j3 = j2 | (((long) bArr[i4]) & 255);
        this.size -= 8;
        if (i5 != i3) {
            segment.pos = i5;
            return j3;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return j3;
    }

    @Override // okio.BufferedSource
    public final long readLongLe() throws EOFException {
        return _UtilKt.reverseBytes(readLong());
    }

    @Override // okio.BufferedSource
    public final short readShort() throws EOFException {
        if (this.size < 2) {
            throw new EOFException();
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        int i2 = segment.pos;
        int i3 = segment.limit;
        if (i3 - i2 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i4 = i2 + 1;
        int i5 = (bArr[i2] & 255) << 8;
        int i6 = i2 + 2;
        int i7 = (bArr[i4] & 255) | i5;
        this.size -= 2;
        if (i6 == i3) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i6;
        }
        return (short) i7;
    }

    @Override // okio.BufferedSource
    public final short readShortLe() throws EOFException {
        return _UtilKt.reverseBytes(readShort());
    }

    public final String readString(long j2, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j2 < 0 || j2 > SieveCacheKt.NodeLinkMask) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "byteCount: ").toString());
        }
        if (this.size < j2) {
            throw new EOFException();
        }
        if (j2 == 0) {
            return "";
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        int i2 = segment.pos;
        if (((long) i2) + j2 > segment.limit) {
            return new String(readByteArray(j2), charset);
        }
        int i3 = (int) j2;
        String str = new String(segment.data, i2, i3, charset);
        int i4 = segment.pos + i3;
        segment.pos = i4;
        this.size -= j2;
        if (i4 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return str;
    }

    @Override // okio.BufferedSource
    public final String readString(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return readString(this.size, charset);
    }

    @Override // okio.BufferedSource
    public final String readUtf8() {
        return readString(this.size, Charsets.UTF_8);
    }

    @Override // okio.BufferedSource
    public final String readUtf8(long j2) throws EOFException {
        return readString(j2, Charsets.UTF_8);
    }

    public final int readUtf8CodePoint() throws EOFException {
        int i2;
        int i3;
        int i4;
        if (this.size == 0) {
            throw new EOFException();
        }
        byte b2 = getByte(0L);
        if ((b2 & 128) == 0) {
            i2 = b2 & 127;
            i4 = 0;
            i3 = 1;
        } else if ((b2 & ISO7816.INS_CREATE_FILE) == 192) {
            i2 = b2 & Ascii.US;
            i3 = 2;
            i4 = 128;
        } else if ((b2 & 240) == 224) {
            i2 = b2 & 15;
            i3 = 3;
            i4 = 2048;
        } else {
            if ((b2 & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i2 = b2 & 7;
            i3 = 4;
            i4 = 65536;
        }
        long j2 = i3;
        if (this.size < j2) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i3, "size < ", ": ");
            sbM.append(this.size);
            sbM.append(" (to read code point prefixed 0x");
            sbM.append(_UtilKt.toHexString(b2));
            sbM.append(')');
            throw new EOFException(sbM.toString());
        }
        for (int i5 = 1; i5 < i3; i5++) {
            long j3 = i5;
            byte b3 = getByte(j3);
            if ((b3 & 192) != 128) {
                skip(j3);
                return 65533;
            }
            i2 = (i2 << 6) | (b3 & 63);
        }
        skip(j2);
        if (i2 > 1114111) {
            return 65533;
        }
        if ((55296 > i2 || i2 >= 57344) && i2 >= i4) {
            return i2;
        }
        return 65533;
    }

    @Override // okio.BufferedSource
    public final String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public final String readUtf8LineStrict(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "limit < 0: ").toString());
        }
        long j3 = j2 != Long.MAX_VALUE ? j2 + 1 : Long.MAX_VALUE;
        byte b2 = (byte) 10;
        long jIndexOf = indexOf(b2, 0L, j3);
        if (jIndexOf != -1) {
            return _BufferKt.readUtf8Line(this, jIndexOf);
        }
        if (j3 < this.size && getByte(j3 - 1) == ((byte) 13) && getByte(j3) == b2) {
            return _BufferKt.readUtf8Line(this, j3);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32, this.size));
        throw new EOFException("\\n not found: limit=" + Math.min(this.size, j2) + " content=" + buffer.readByteString(buffer.size).hex() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final boolean request(long j2) {
        return this.size >= j2;
    }

    @Override // okio.BufferedSource
    public final void require(long j2) throws EOFException {
        if (this.size < j2) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public final int select(Options options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelectPrefix$default = _BufferKt.selectPrefix$default(this, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        skip(options.byteStrings[iSelectPrefix$default].getSize$okio());
        return iSelectPrefix$default;
    }

    @Override // okio.BufferedSource
    public final void skip(long j2) throws EOFException {
        while (j2 > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j2, segment.limit - segment.pos);
            long j3 = iMin;
            this.size -= j3;
            j2 -= j3;
            int i2 = segment.pos + iMin;
            segment.pos = i2;
            if (i2 == segment.limit) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public final ByteString snapshot(int i2) {
        if (i2 == 0) {
            return ByteString.EMPTY;
        }
        _UtilKt.checkOffsetAndCount(this.size, 0L, i2);
        Segment segment = this.head;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            Intrinsics.checkNotNull(segment);
            int i6 = segment.limit;
            int i7 = segment.pos;
            if (i6 == i7) {
                throw new AssertionError("s.limit == s.pos");
            }
            i4 += i6 - i7;
            i5++;
            segment = segment.next;
        }
        byte[][] bArr = new byte[i5][];
        int[] iArr = new int[i5 * 2];
        Segment segment2 = this.head;
        int i8 = 0;
        while (i3 < i2) {
            Intrinsics.checkNotNull(segment2);
            bArr[i8] = segment2.data;
            i3 += segment2.limit - segment2.pos;
            iArr[i8] = Math.min(i3, i2);
            iArr[i8 + i5] = segment2.pos;
            segment2.shared = true;
            i8++;
            segment2 = segment2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return Timeout.NONE;
    }

    public final String toString() {
        long j2 = this.size;
        if (j2 <= SieveCacheKt.NodeLinkMask) {
            return snapshot((int) j2).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.size).toString());
    }

    public final Segment writableSegment$okio(int i2) {
        if (i2 < 1 || i2 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        Segment segment = this.head;
        if (segment == null) {
            Segment segmentTake = SegmentPool.take();
            this.head = segmentTake;
            segmentTake.prev = segmentTake;
            segmentTake.next = segmentTake;
            return segmentTake;
        }
        Intrinsics.checkNotNull(segment);
        Segment segment2 = segment.prev;
        Intrinsics.checkNotNull(segment2);
        if (segment2.limit + i2 <= 8192 && segment2.owner) {
            return segment2;
        }
        Segment segmentTake2 = SegmentPool.take();
        segment2.push(segmentTake2);
        return segmentTake2;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i2 = iRemaining;
        while (i2 > 0) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i2, 8192 - segmentWritableSegment$okio.limit);
            source.get(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, iMin);
            i2 -= iMin;
            segmentWritableSegment$okio.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink write(int i2, int i3, byte[] bArr) {
        write(bArr, i2, i3);
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink write(ByteString byteString) {
        m23041write(byteString);
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink write(byte[] bArr) {
        m23042write(bArr);
        return this;
    }

    @Override // okio.Sink
    public final void write(Buffer source, long j2) {
        Segment segment;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        _UtilKt.checkOffsetAndCount(source.size, 0L, j2);
        while (j2 > 0) {
            Segment segment2 = source.head;
            Intrinsics.checkNotNull(segment2);
            int i2 = segment2.limit;
            Segment segment3 = source.head;
            Intrinsics.checkNotNull(segment3);
            if (j2 < i2 - segment3.pos) {
                Segment segment4 = this.head;
                if (segment4 != null) {
                    Intrinsics.checkNotNull(segment4);
                    segment = segment4.prev;
                } else {
                    segment = null;
                }
                if (segment != null && segment.owner) {
                    if ((((long) segment.limit) + j2) - ((long) (segment.shared ? 0 : segment.pos)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        Segment segment5 = source.head;
                        Intrinsics.checkNotNull(segment5);
                        segment5.writeTo(segment, (int) j2);
                        source.size -= j2;
                        this.size += j2;
                        return;
                    }
                }
                Segment segment6 = source.head;
                Intrinsics.checkNotNull(segment6);
                source.head = segment6.split((int) j2);
            }
            Segment segment7 = source.head;
            Intrinsics.checkNotNull(segment7);
            long j3 = segment7.limit - segment7.pos;
            source.head = segment7.pop();
            Segment segment8 = this.head;
            if (segment8 == null) {
                this.head = segment7;
                segment7.prev = segment7;
                segment7.next = segment7;
            } else {
                Intrinsics.checkNotNull(segment8);
                Segment segment9 = segment8.prev;
                Intrinsics.checkNotNull(segment9);
                segment9.push(segment7);
                segment7.compact();
            }
            source.size -= j3;
            this.size += j3;
            j2 -= j3;
        }
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m23041write(ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.getSize$okio());
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m23042write(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        write(source, 0, source.length);
    }

    public final void write(byte[] source, int i2, int i3) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j2 = i3;
        _UtilKt.checkOffsetAndCount(source.length, i2, j2);
        int i4 = i3 + i2;
        while (i2 < i4) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i4 - i2, 8192 - segmentWritableSegment$okio.limit);
            int i5 = i2 + iMin;
            ArraysKt___ArraysJvmKt.copyInto(source, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i2, i5);
            segmentWritableSegment$okio.limit += iMin;
            i2 = i5;
        }
        this.size += j2;
    }

    @Override // okio.BufferedSink
    public final long writeAll(Source source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        long j2 = 0;
        while (true) {
            long j3 = source.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j3 == -1) {
                return j2;
            }
            j2 += j3;
        }
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeByte(int i2) {
        m23043writeByte(i2);
        return this;
    }

    /* JADX INFO: renamed from: writeByte, reason: collision with other method in class */
    public final void m23043writeByte(int i2) {
        Segment segmentWritableSegment$okio = writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i3 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i3 + 1;
        bArr[i3] = (byte) i2;
        this.size++;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeDecimalLong(long j2) {
        m23044writeDecimalLong(j2);
        return this;
    }

    /* JADX INFO: renamed from: writeDecimalLong, reason: collision with other method in class */
    public final void m23044writeDecimalLong(long j2) {
        boolean z2;
        if (j2 == 0) {
            m23043writeByte(48);
            return;
        }
        int i2 = 1;
        if (j2 < 0) {
            j2 = -j2;
            if (j2 < 0) {
                m23049writeUtf8("-9223372036854775808");
                return;
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (j2 < 100000000) {
            if (j2 < 10000) {
                if (j2 >= 100) {
                    i2 = j2 < 1000 ? 3 : 4;
                } else if (j2 >= 10) {
                    i2 = 2;
                }
            } else if (j2 < 1000000) {
                i2 = j2 < 100000 ? 5 : 6;
            } else {
                i2 = j2 < 10000000 ? 7 : 8;
            }
        } else if (j2 < 1000000000000L) {
            if (j2 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                i2 = j2 < C.NANOS_PER_SECOND ? 9 : 10;
            } else {
                i2 = j2 < 100000000000L ? 11 : 12;
            }
        } else if (j2 < 1000000000000000L) {
            if (j2 < 10000000000000L) {
                i2 = 13;
            } else {
                i2 = j2 < 100000000000000L ? 14 : 15;
            }
        } else if (j2 < 100000000000000000L) {
            i2 = j2 < 10000000000000000L ? 16 : 17;
        } else {
            i2 = j2 < 1000000000000000000L ? 18 : 19;
        }
        if (z2) {
            i2++;
        }
        Segment segmentWritableSegment$okio = writableSegment$okio(i2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i3 = segmentWritableSegment$okio.limit + i2;
        while (j2 != 0) {
            long j3 = 10;
            i3--;
            bArr[i3] = _BufferKt.getHEX_DIGIT_BYTES()[(int) (j2 % j3)];
            j2 /= j3;
        }
        if (z2) {
            bArr[i3 - 1] = (byte) 45;
        }
        segmentWritableSegment$okio.limit += i2;
        this.size += (long) i2;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeHexadecimalUnsignedLong(long j2) {
        m23045writeHexadecimalUnsignedLong(j2);
        return this;
    }

    /* JADX INFO: renamed from: writeHexadecimalUnsignedLong, reason: collision with other method in class */
    public final void m23045writeHexadecimalUnsignedLong(long j2) {
        if (j2 == 0) {
            m23043writeByte(48);
            return;
        }
        long j3 = (j2 >>> 1) | j2;
        long j4 = j3 | (j3 >>> 2);
        long j5 = j4 | (j4 >>> 4);
        long j6 = j5 | (j5 >>> 8);
        long j7 = j6 | (j6 >>> 16);
        long j8 = j7 | (j7 >>> 32);
        long j9 = j8 - ((j8 >>> 1) & 6148914691236517205L);
        long j10 = ((j9 >>> 2) & 3689348814741910323L) + (j9 & 3689348814741910323L);
        long j11 = ((j10 >>> 4) + j10) & 1085102592571150095L;
        long j12 = j11 + (j11 >>> 8);
        long j13 = j12 + (j12 >>> 16);
        int i2 = (int) ((((j13 & 63) + ((j13 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment segmentWritableSegment$okio = writableSegment$okio(i2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i3 = segmentWritableSegment$okio.limit;
        for (int i4 = (i3 + i2) - 1; i4 >= i3; i4--) {
            bArr[i4] = _BufferKt.getHEX_DIGIT_BYTES()[(int) (15 & j2)];
            j2 >>>= 4;
        }
        segmentWritableSegment$okio.limit += i2;
        this.size += (long) i2;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeInt(int i2) {
        m23046writeInt(i2);
        return this;
    }

    /* JADX INFO: renamed from: writeInt, reason: collision with other method in class */
    public final void m23046writeInt(int i2) {
        Segment segmentWritableSegment$okio = writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i3 = segmentWritableSegment$okio.limit;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        segmentWritableSegment$okio.limit = i3 + 4;
        this.size += 4;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeShort(int i2) {
        m23047writeShort(i2);
        return this;
    }

    /* JADX INFO: renamed from: writeShort, reason: collision with other method in class */
    public final void m23047writeShort(int i2) {
        Segment segmentWritableSegment$okio = writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i3 = segmentWritableSegment$okio.limit;
        bArr[i3] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 1] = (byte) (i2 & 255);
        segmentWritableSegment$okio.limit = i3 + 2;
        this.size += 2;
    }

    public final void writeString(String string, int i2, int i3, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "beginIndex < 0: ").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i3, i2, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i3 > string.length()) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i3, "endIndex > string.length: ", " > ");
            sbM.append(string.length());
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            m23048writeUtf8(i2, i3, string);
            return;
        }
        String strSubstring = string.substring(i2, i3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        write(bytes, 0, bytes.length);
    }

    public final void writeString(String string, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        writeString(string, 0, string.length(), charset);
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeUtf8(int i2, int i3, String str) {
        m23048writeUtf8(i2, i3, str);
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeUtf8(String str) {
        m23049writeUtf8(str);
        return this;
    }

    /* JADX INFO: renamed from: writeUtf8, reason: collision with other method in class */
    public final void m23048writeUtf8(int i2, int i3, String string) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "beginIndex < 0: ").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i3, i2, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i3 > string.length()) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i3, "endIndex > string.length: ", " > ");
            sbM.append(string.length());
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        while (i2 < i3) {
            char cCharAt2 = string.charAt(i2);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$okio = writableSegment$okio(1);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i4 = segmentWritableSegment$okio.limit - i2;
                int iMin = Math.min(i3, 8192 - i4);
                int i5 = i2 + 1;
                bArr[i2 + i4] = (byte) cCharAt2;
                while (true) {
                    i2 = i5;
                    if (i2 >= iMin || (cCharAt = string.charAt(i2)) >= 128) {
                        break;
                    }
                    i5 = i2 + 1;
                    bArr[i2 + i4] = (byte) cCharAt;
                }
                int i6 = segmentWritableSegment$okio.limit;
                int i7 = (i4 + i2) - i6;
                segmentWritableSegment$okio.limit = i6 + i7;
                this.size += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$okio2 = writableSegment$okio(2);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i8 = segmentWritableSegment$okio2.limit;
                    bArr2[i8] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i8 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio2.limit = i8 + 2;
                    this.size += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$okio3 = writableSegment$okio(3);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i9 = segmentWritableSegment$okio3.limit;
                    bArr3[i9] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i9 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i9 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio3.limit = i9 + 3;
                    this.size += 3;
                } else {
                    int i10 = i2 + 1;
                    char cCharAt3 = i10 < i3 ? string.charAt(i10) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m23043writeByte(63);
                        i2 = i10;
                    } else {
                        int i11 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentWritableSegment$okio4 = writableSegment$okio(4);
                        byte[] bArr4 = segmentWritableSegment$okio4.data;
                        int i12 = segmentWritableSegment$okio4.limit;
                        bArr4[i12] = (byte) ((i11 >> 18) | 240);
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        segmentWritableSegment$okio4.limit = i12 + 4;
                        this.size += 4;
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
    }

    /* JADX INFO: renamed from: writeUtf8, reason: collision with other method in class */
    public final void m23049writeUtf8(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        m23048writeUtf8(0, string.length(), string);
    }

    public final void writeUtf8CodePoint(int i2) {
        if (i2 < 128) {
            m23043writeByte(i2);
            return;
        }
        if (i2 < 2048) {
            Segment segmentWritableSegment$okio = writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i3 = segmentWritableSegment$okio.limit;
            bArr[i3] = (byte) ((i2 >> 6) | 192);
            bArr[i3 + 1] = (byte) ((i2 & 63) | 128);
            segmentWritableSegment$okio.limit = i3 + 2;
            this.size += 2;
            return;
        }
        if (55296 <= i2 && i2 < 57344) {
            m23043writeByte(63);
            return;
        }
        if (i2 < 65536) {
            Segment segmentWritableSegment$okio2 = writableSegment$okio(3);
            byte[] bArr2 = segmentWritableSegment$okio2.data;
            int i4 = segmentWritableSegment$okio2.limit;
            bArr2[i4] = (byte) ((i2 >> 12) | 224);
            bArr2[i4 + 1] = (byte) (((i2 >> 6) & 63) | 128);
            bArr2[i4 + 2] = (byte) ((i2 & 63) | 128);
            segmentWritableSegment$okio2.limit = i4 + 3;
            this.size += 3;
            return;
        }
        if (i2 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + _UtilKt.toHexString(i2));
        }
        Segment segmentWritableSegment$okio3 = writableSegment$okio(4);
        byte[] bArr3 = segmentWritableSegment$okio3.data;
        int i5 = segmentWritableSegment$okio3.limit;
        bArr3[i5] = (byte) ((i2 >> 18) | 240);
        bArr3[i5 + 1] = (byte) (((i2 >> 12) & 63) | 128);
        bArr3[i5 + 2] = (byte) (((i2 >> 6) & 63) | 128);
        bArr3[i5 + 3] = (byte) ((i2 & 63) | 128);
        segmentWritableSegment$okio3.limit = i5 + 4;
        this.size += 4;
    }
}
