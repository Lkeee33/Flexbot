package com.amazon.camel.droid.serializers.readers.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes23.dex */
public class Payload {
    private byte[] data;
    private boolean firstPayload;
    private Integer messageByteLength;
    private int messageID;

    public Payload() {
    }

    public Payload(int i2, boolean z2, Integer num, byte[] bArr) {
        this.messageID = i2;
        this.firstPayload = z2;
        this.messageByteLength = num;
        this.data = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public byte[] getData() {
        byte[] bArr = this.data;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public Integer getMessageByteLength() {
        return this.messageByteLength;
    }

    public int getMessageID() {
        return this.messageID;
    }

    public boolean isFirstPayload() {
        return this.firstPayload;
    }

    public void setData(byte[] bArr) {
        this.data = (byte[]) bArr.clone();
    }

    public void setFirstPayload(boolean z2) {
        this.firstPayload = z2;
    }

    public void setMessageByteLength(Integer num) {
        this.messageByteLength = num;
    }

    public void setMessageID(int i2) {
        this.messageID = i2;
    }
}
