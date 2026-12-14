package com.facebook.common.memory;

import androidx.annotation.VisibleForTesting;
import com.facebook.common.internal.Preconditions;
import com.facebook.infer.annotation.Nullsafe;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.io.InputStream;

/* JADX INFO: loaded from: classes27.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public class PooledByteBufferInputStream extends InputStream {

    @VisibleForTesting
    int mMark;

    @VisibleForTesting
    int mOffset;

    @VisibleForTesting
    final PooledByteBuffer mPooledByteBuffer;

    public PooledByteBufferInputStream(PooledByteBuffer pooledByteBuffer) {
        Preconditions.checkArgument(Boolean.valueOf(!pooledByteBuffer.isClosed()));
        this.mPooledByteBuffer = (PooledByteBuffer) Preconditions.checkNotNull(pooledByteBuffer);
        this.mOffset = 0;
        this.mMark = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.mPooledByteBuffer.size() - this.mOffset;
    }

    @Override // java.io.InputStream
    public void mark(int i2) {
        this.mMark = this.mOffset;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        PooledByteBuffer pooledByteBuffer = this.mPooledByteBuffer;
        int i2 = this.mOffset;
        this.mOffset = i2 + 1;
        return pooledByteBuffer.read(i2) & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        if (i2 < 0 || i3 < 0 || i2 + i3 > bArr.length) {
            StringBuilder sb = new StringBuilder("length=");
            MetricSchema$$ExternalSyntheticOutline1.m(bArr.length, i2, "; regionStart=", "; regionLength=", sb);
            sb.append(i3);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int iAvailable = available();
        if (iAvailable <= 0) {
            return -1;
        }
        if (i3 <= 0) {
            return 0;
        }
        int iMin = Math.min(iAvailable, i3);
        this.mPooledByteBuffer.read(this.mOffset, bArr, i2, iMin);
        this.mOffset += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.mOffset = this.mMark;
    }

    @Override // java.io.InputStream
    public long skip(long j2) {
        Preconditions.checkArgument(Boolean.valueOf(j2 >= 0));
        int iMin = Math.min((int) j2, available());
        this.mOffset += iMin;
        return iMin;
    }
}
