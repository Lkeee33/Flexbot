package com.amazon.client.metrics.thirdparty.batch.queue;

/* JADX INFO: loaded from: classes23.dex */
public class SerializedBatch {
    private byte[] mBatchContent;
    private long mTimestamp;

    public SerializedBatch(byte[] bArr) {
        this.mBatchContent = bArr;
        this.mTimestamp = System.currentTimeMillis();
    }

    public SerializedBatch(byte[] bArr, long j2) {
        this.mBatchContent = bArr;
        this.mTimestamp = j2;
    }

    public long getLength() {
        byte[] bArr = this.mBatchContent;
        if (bArr == null) {
            return 0L;
        }
        return bArr.length;
    }

    public byte[] getSerializedBytes() {
        return this.mBatchContent;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }
}
