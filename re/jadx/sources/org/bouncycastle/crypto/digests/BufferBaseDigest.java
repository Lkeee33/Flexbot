package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes28.dex */
abstract class BufferBaseDigest implements ExtendedDigest {
    protected int BlockSize;
    protected int DigestSize;
    protected String algorithmName;
    protected byte[] m_buf;
    protected int m_bufPos;
    protected ProcessingBuffer processor;

    public class BufferedProcessor implements ProcessingBuffer {
        private BufferedProcessor() {
        }

        @Override // org.bouncycastle.crypto.digests.BufferBaseDigest.ProcessingBuffer
        public boolean isLengthExceedingBlockSize(int i2, int i3) {
            return i2 > i3;
        }

        @Override // org.bouncycastle.crypto.digests.BufferBaseDigest.ProcessingBuffer
        public boolean isLengthWithinAvailableSpace(int i2, int i3) {
            return i2 <= i3;
        }

        @Override // org.bouncycastle.crypto.digests.BufferBaseDigest.ProcessingBuffer
        public void update(byte b2) {
            BufferBaseDigest bufferBaseDigest = BufferBaseDigest.this;
            if (bufferBaseDigest.m_bufPos == bufferBaseDigest.BlockSize) {
                bufferBaseDigest.processBytes(bufferBaseDigest.m_buf, 0);
                BufferBaseDigest.this.m_bufPos = 0;
            }
            BufferBaseDigest bufferBaseDigest2 = BufferBaseDigest.this;
            byte[] bArr = bufferBaseDigest2.m_buf;
            int i2 = bufferBaseDigest2.m_bufPos;
            bufferBaseDigest2.m_bufPos = i2 + 1;
            bArr[i2] = b2;
        }
    }

    public class ImmediateProcessor implements ProcessingBuffer {
        private ImmediateProcessor() {
        }

        @Override // org.bouncycastle.crypto.digests.BufferBaseDigest.ProcessingBuffer
        public boolean isLengthExceedingBlockSize(int i2, int i3) {
            return i2 >= i3;
        }

        @Override // org.bouncycastle.crypto.digests.BufferBaseDigest.ProcessingBuffer
        public boolean isLengthWithinAvailableSpace(int i2, int i3) {
            return i2 < i3;
        }

        @Override // org.bouncycastle.crypto.digests.BufferBaseDigest.ProcessingBuffer
        public void update(byte b2) {
            BufferBaseDigest bufferBaseDigest = BufferBaseDigest.this;
            byte[] bArr = bufferBaseDigest.m_buf;
            int i2 = bufferBaseDigest.m_bufPos;
            bArr[i2] = b2;
            int i3 = i2 + 1;
            bufferBaseDigest.m_bufPos = i3;
            if (i3 == bufferBaseDigest.BlockSize) {
                bufferBaseDigest.processBytes(bArr, 0);
                BufferBaseDigest.this.m_bufPos = 0;
            }
        }
    }

    public interface ProcessingBuffer {
        boolean isLengthExceedingBlockSize(int i2, int i3);

        boolean isLengthWithinAvailableSpace(int i2, int i3);

        void update(byte b2);
    }

    public static class ProcessingBufferType {
        public static final int BUFFERED = 0;
        public static final int IMMEDIATE = 1;
        private final int ord;
        public static final ProcessingBufferType Buffered = new ProcessingBufferType(0);
        public static final ProcessingBufferType Immediate = new ProcessingBufferType(1);

        public ProcessingBufferType(int i2) {
            this.ord = i2;
        }
    }

    public BufferBaseDigest(ProcessingBufferType processingBufferType, int i2) {
        ProcessingBuffer bufferedProcessor;
        this.BlockSize = i2;
        this.m_buf = new byte[i2];
        int i3 = processingBufferType.ord;
        if (i3 == 0) {
            bufferedProcessor = new BufferedProcessor();
        } else if (i3 != 1) {
            return;
        } else {
            bufferedProcessor = new ImmediateProcessor();
        }
        this.processor = bufferedProcessor;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i2) {
        ensureSufficientOutputBuffer(bArr, i2);
        finish(bArr, i2);
        reset();
        return this.DigestSize;
    }

    public void ensureSufficientInputBuffer(byte[] bArr, int i2, int i3) {
        if (i2 + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
    }

    public void ensureSufficientOutputBuffer(byte[] bArr, int i2) {
        if (this.DigestSize + i2 > bArr.length) {
            throw new OutputLengthException("output buffer is too short");
        }
    }

    public abstract void finish(byte[] bArr, int i2);

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return this.algorithmName;
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.BlockSize;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.DigestSize;
    }

    public abstract void processBytes(byte[] bArr, int i2);

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        Arrays.clear(this.m_buf);
        this.m_bufPos = 0;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b2) {
        this.processor.update(b2);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i2, int i3) {
        ensureSufficientInputBuffer(bArr, i2, i3);
        int i4 = this.BlockSize - this.m_bufPos;
        if (this.processor.isLengthWithinAvailableSpace(i3, i4)) {
            System.arraycopy(bArr, i2, this.m_buf, this.m_bufPos, i3);
            this.m_bufPos += i3;
            return;
        }
        int i5 = this.m_bufPos;
        if (i5 > 0) {
            System.arraycopy(bArr, i2, this.m_buf, i5, i4);
            i2 += i4;
            i3 -= i4;
            processBytes(this.m_buf, 0);
        }
        while (this.processor.isLengthExceedingBlockSize(i3, this.BlockSize)) {
            processBytes(bArr, i2);
            int i6 = this.BlockSize;
            i2 += i6;
            i3 -= i6;
        }
        System.arraycopy(bArr, i2, this.m_buf, 0, i3);
        this.m_bufPos = i3;
    }
}
