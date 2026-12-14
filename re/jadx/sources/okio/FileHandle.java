package okio;

import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileHandle.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class FileHandle implements Closeable {
    public boolean closed;
    public int openStreamCount;
    public final boolean readWrite;

    /* JADX INFO: compiled from: FileHandle.kt */
    public static final class FileHandleSink implements Sink {
        public boolean closed;
        public final FileHandle fileHandle;
        public long position;

        public FileHandleSink(FileHandle fileHandle, long j2) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.fileHandle = fileHandle;
            this.position = j2;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            synchronized (this.fileHandle) {
                this.fileHandle.openStreamCount--;
                if (this.fileHandle.openStreamCount == 0 && this.fileHandle.closed) {
                    Unit unit = Unit.INSTANCE;
                    this.fileHandle.protectedClose();
                }
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            this.fileHandle.protectedFlush();
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return Timeout.NONE;
        }

        @Override // okio.Sink
        public final void write(Buffer source, long j2) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            FileHandle.access$writeNoCloseCheck(this.fileHandle, this.position, source, j2);
            this.position += j2;
        }
    }

    /* JADX INFO: compiled from: FileHandle.kt */
    public static final class FileHandleSource implements Source {
        public boolean closed;
        public final FileHandle fileHandle;
        public long position;

        public FileHandleSource(FileHandle fileHandle, long j2) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.fileHandle = fileHandle;
            this.position = j2;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            synchronized (this.fileHandle) {
                this.fileHandle.openStreamCount--;
                if (this.fileHandle.openStreamCount == 0 && this.fileHandle.closed) {
                    Unit unit = Unit.INSTANCE;
                    this.fileHandle.protectedClose();
                }
            }
        }

        @Override // okio.Source
        public final long read(Buffer sink, long j2) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            long jAccess$readNoCloseCheck = FileHandle.access$readNoCloseCheck(this.fileHandle, this.position, sink, j2);
            if (jAccess$readNoCloseCheck != -1) {
                this.position += jAccess$readNoCloseCheck;
            }
            return jAccess$readNoCloseCheck;
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return Timeout.NONE;
        }
    }

    public FileHandle(boolean z2) {
        this.readWrite = z2;
    }

    public static final long access$readNoCloseCheck(FileHandle fileHandle, long j2, Buffer buffer, long j3) throws IOException {
        fileHandle.getClass();
        if (j3 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j3, "byteCount < 0: ").toString());
        }
        long j4 = j3 + j2;
        long j5 = j2;
        while (j5 < j4) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i2 = segmentWritableSegment$okio.limit;
            int iProtectedRead = fileHandle.protectedRead(i2, (int) Math.min(j4 - j5, 8192 - i2), j5, bArr);
            if (iProtectedRead == -1) {
                if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                    buffer.head = segmentWritableSegment$okio.pop();
                    SegmentPool.recycle(segmentWritableSegment$okio);
                }
                if (j2 != j5) {
                    break;
                }
                return -1L;
            }
            segmentWritableSegment$okio.limit += iProtectedRead;
            long j6 = iProtectedRead;
            j5 += j6;
            buffer.size += j6;
        }
        return j5 - j2;
    }

    public static final void access$writeNoCloseCheck(FileHandle fileHandle, long j2, Buffer buffer, long j3) throws IOException {
        fileHandle.getClass();
        _UtilKt.checkOffsetAndCount(buffer.size, 0L, j3);
        long j4 = j2 + j3;
        long j5 = j2;
        while (j5 < j4) {
            Segment segment = buffer.head;
            Intrinsics.checkNotNull(segment);
            int iMin = (int) Math.min(j4 - j5, segment.limit - segment.pos);
            FileHandle fileHandle2 = fileHandle;
            fileHandle2.protectedWrite(segment.pos, iMin, j5, segment.data);
            int i2 = segment.pos + iMin;
            segment.pos = i2;
            long j6 = iMin;
            j5 += j6;
            buffer.size -= j6;
            if (i2 == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
            fileHandle = fileHandle2;
        }
    }

    public static Sink sink$default(FileHandle fileHandle, long j2, int i2, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i2 & 1) != 0) {
            j2 = 0;
        }
        if (!fileHandle.readWrite) {
            throw new IllegalStateException("file handle is read-only");
        }
        synchronized (fileHandle) {
            if (fileHandle.closed) {
                throw new IllegalStateException("closed");
            }
            fileHandle.openStreamCount++;
        }
        return new FileHandleSink(fileHandle, j2);
    }

    public static /* synthetic */ Source source$default(FileHandle fileHandle, long j2, int i2, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: source");
        }
        if ((i2 & 1) != 0) {
            j2 = 0;
        }
        return fileHandle.source(j2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            if (this.openStreamCount != 0) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            protectedClose();
        }
    }

    public final void flush() throws IOException {
        if (!this.readWrite) {
            throw new IllegalStateException("file handle is read-only");
        }
        synchronized (this) {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
        }
        protectedFlush();
    }

    public abstract void protectedClose() throws IOException;

    public abstract void protectedFlush() throws IOException;

    public abstract int protectedRead(int i2, int i3, long j2, byte[] bArr) throws IOException;

    public abstract long protectedSize() throws IOException;

    public abstract void protectedWrite(int i2, int i3, long j2, byte[] bArr) throws IOException;

    public final long size() throws IOException {
        synchronized (this) {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
        }
        return protectedSize();
    }

    public final FileHandleSource source(long j2) throws IOException {
        synchronized (this) {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            this.openStreamCount++;
        }
        return new FileHandleSource(this, j2);
    }
}
