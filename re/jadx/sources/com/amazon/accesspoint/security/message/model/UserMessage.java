package com.amazon.accesspoint.security.message.model;

import com.facebook.common.callercontext.ContextChain;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;

/* JADX INFO: loaded from: classes22.dex */
public class UserMessage {

    @JsonProperty(ContextChain.TAG_PRODUCT)
    private final byte[] cloudPayload;

    @JsonProperty("q")
    private final byte[] localPayload;

    @JsonProperty("o")
    private final byte[] userHeader;

    public UserMessage(@JsonProperty("o") byte[] bArr, @JsonProperty(ContextChain.TAG_PRODUCT) byte[] bArr2, @JsonProperty("q") byte[] bArr3) {
        this.userHeader = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.cloudPayload = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : null;
        this.localPayload = bArr3 != null ? Arrays.copyOf(bArr3, bArr3.length) : null;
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

    public byte[] getUserHeader() {
        byte[] bArr = this.userHeader;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }
}
