package com.amazonaws.util;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.AmazonClientException;
import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes18.dex */
public class LengthCheckInputStream extends SdkFilterInputStream {
    public static final boolean EXCLUDE_SKIPPED_BYTES = false;
    public static final boolean INCLUDE_SKIPPED_BYTES = true;
    private long dataLength;
    private final long expectedLength;
    private final boolean includeSkipped;
    private long marked;

    public LengthCheckInputStream(InputStream inputStream, long j2, boolean z2) {
        super(inputStream);
        if (j2 < 0) {
            throw new IllegalArgumentException();
        }
        this.expectedLength = j2;
        this.includeSkipped = z2;
    }

    private void checkLength(boolean z2) {
        if (z2) {
            if (this.dataLength == this.expectedLength) {
                return;
            }
            StringBuilder sb = new StringBuilder("Data read (");
            sb.append(this.dataLength);
            sb.append(") has a different length than the expected (");
            throw new AmazonClientException(PendingValue$$ExternalSyntheticOutline0.m(this.expectedLength, CrashDetailKeys.CLOSED_PARENTHESIS, sb));
        }
        if (this.dataLength <= this.expectedLength) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("More data read (");
        sb2.append(this.dataLength);
        sb2.append(") than expected (");
        throw new AmazonClientException(PendingValue$$ExternalSyntheticOutline0.m(this.expectedLength, CrashDetailKeys.CLOSED_PARENTHESIS, sb2));
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i2) {
        super.mark(i2);
        this.marked = this.dataLength;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i2 = super.read();
        if (i2 >= 0) {
            this.dataLength++;
        }
        checkLength(i2 == -1);
        return i2;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = super.read(bArr, i2, i3);
        this.dataLength += i4 >= 0 ? i4 : 0L;
        checkLength(i4 == -1);
        return i4;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        if (super.markSupported()) {
            this.dataLength = this.marked;
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j2) throws IOException {
        long jSkip = super.skip(j2);
        if (this.includeSkipped && jSkip > 0) {
            this.dataLength += jSkip;
            checkLength(false);
        }
        return jSkip;
    }
}
