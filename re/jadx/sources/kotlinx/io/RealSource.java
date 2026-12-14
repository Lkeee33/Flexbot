package kotlinx.io;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RealSource.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RealSource implements Source {
    public final Buffer bufferField;
    public boolean closed;
    public final RawSource source;

    public RealSource(RawSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.bufferField = new Buffer();
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        Buffer buffer = this.bufferField;
        buffer.skip(buffer.sizeMut);
    }

    @Override // kotlinx.io.Source
    public final boolean exhausted() {
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        Buffer buffer = this.bufferField;
        return buffer.exhausted() && this.source.readAtMostTo(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // kotlinx.io.Source, kotlinx.io.Sink
    public final Buffer getBuffer() {
        return this.bufferField;
    }

    @Override // kotlinx.io.Source
    public final int readAtMostTo(int i2, int i3, byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        _UtilKt.checkBounds(sink.length, i2, i3);
        Buffer buffer = this.bufferField;
        if (buffer.sizeMut == 0 && this.source.readAtMostTo(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return buffer.readAtMostTo(i2, ((int) Math.min(i3 - i2, buffer.sizeMut)) + i2, sink);
    }

    @Override // kotlinx.io.RawSource
    public final long readAtMostTo(Buffer sink, long j2) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        Buffer buffer = this.bufferField;
        if (buffer.sizeMut == 0 && this.source.readAtMostTo(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return buffer.readAtMostTo(sink, Math.min(PlaybackStateCompat.ACTION_PLAY_FROM_URI, buffer.sizeMut));
    }

    @Override // kotlinx.io.Source
    public final byte readByte() throws EOFException {
        require(1L);
        return this.bufferField.readByte();
    }

    @Override // kotlinx.io.Source
    public final int readInt() throws EOFException {
        require(4L);
        return this.bufferField.readInt();
    }

    @Override // kotlinx.io.Source
    public final long readLong() throws EOFException {
        require(8L);
        return this.bufferField.readLong();
    }

    @Override // kotlinx.io.Source
    public final short readShort() throws EOFException {
        require(2L);
        return this.bufferField.readShort();
    }

    @Override // kotlinx.io.Source
    public final boolean request(long j2) {
        Buffer buffer;
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "byteCount: ").toString());
        }
        do {
            buffer = this.bufferField;
            if (buffer.sizeMut >= j2) {
                return true;
            }
        } while (this.source.readAtMostTo(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // kotlinx.io.Source
    public final void require(long j2) throws EOFException {
        if (!request(j2)) {
            throw new EOFException(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "Source doesn't contain required number of bytes (", ")."));
        }
    }

    @Override // kotlinx.io.Source
    public final void skip(long j2) throws EOFException {
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "byteCount: ").toString());
        }
        long j3 = j2;
        while (j3 > 0) {
            Buffer buffer = this.bufferField;
            if (buffer.sizeMut == 0 && this.source.readAtMostTo(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException(PendingValue$$ExternalSyntheticOutline0.m(j3 - j2, " bytes were skipped).", CCMParameters$$ExternalSyntheticOutline0.m(j2, "Source exhausted before skipping ", " bytes (only ")));
            }
            long jMin = Math.min(j3, buffer.sizeMut);
            buffer.skip(jMin);
            j3 -= jMin;
        }
    }

    public final String toString() {
        return "buffered(" + this.source + ')';
    }

    @Override // kotlinx.io.Source
    public final long transferTo(Sink sink) {
        Buffer buffer;
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j2 = 0;
        while (true) {
            RawSource rawSource = this.source;
            buffer = this.bufferField;
            if (rawSource.readAtMostTo(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            long jCompleteSegmentByteCount$kotlinx_io_core = buffer.completeSegmentByteCount$kotlinx_io_core();
            if (jCompleteSegmentByteCount$kotlinx_io_core > 0) {
                j2 += jCompleteSegmentByteCount$kotlinx_io_core;
                sink.write(buffer, jCompleteSegmentByteCount$kotlinx_io_core);
            }
        }
        long j3 = buffer.sizeMut;
        if (j3 <= 0) {
            return j2;
        }
        long j4 = j2 + j3;
        sink.write(buffer, j3);
        return j4;
    }
}
