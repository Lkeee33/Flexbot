package com.amazon.camel.droid.serializers.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes23.dex */
public class Message {
    private byte[] cloudPayload;
    private byte[] localPayload;

    public Message(byte[] bArr, byte[] bArr2) {
        this.cloudPayload = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.localPayload = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : null;
    }

    public byte[] getCloudPayload() {
        byte[] bArr = this.cloudPayload;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public byte[] getLocalPayload() {
        byte[] bArr = this.localPayload;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }
}
