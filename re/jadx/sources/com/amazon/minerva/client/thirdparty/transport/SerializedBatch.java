package com.amazon.minerva.client.thirdparty.transport;

/* JADX INFO: loaded from: classes26.dex */
public class SerializedBatch {
    private byte[] batchContent;
    private String fileName;

    public SerializedBatch(byte[] bArr, String str) {
        this.batchContent = bArr;
        this.fileName = str;
    }

    public byte[] getBatchContent() {
        return this.batchContent;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getRegion() {
        return this.fileName.split("_", 3)[1];
    }
}
