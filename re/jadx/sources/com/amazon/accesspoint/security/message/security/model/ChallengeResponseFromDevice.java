package com.amazon.accesspoint.security.message.security.model;

import com.amazon.accesspoint.security.message.SecurityMessageType;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;

/* JADX INFO: loaded from: classes22.dex */
public class ChallengeResponseFromDevice extends SecurityMessage {

    @JsonProperty(WeightUnit.GRAMS)
    private byte[] signedNonce;

    public static class ChallengeResponseFromDeviceBuilder {
        private SecurityMessageType securityMessageType;
        private byte[] signedNonce;
        private int version;

        public ChallengeResponseFromDevice build() {
            return new ChallengeResponseFromDevice(this.securityMessageType, this.version, this.signedNonce);
        }

        public ChallengeResponseFromDeviceBuilder securityMessageType(SecurityMessageType securityMessageType) {
            this.securityMessageType = securityMessageType;
            return this;
        }

        public ChallengeResponseFromDeviceBuilder signedNonce(byte[] bArr) {
            this.signedNonce = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
            return this;
        }

        public ChallengeResponseFromDeviceBuilder version(int i2) {
            this.version = i2;
            return this;
        }
    }

    private ChallengeResponseFromDevice() {
    }

    public ChallengeResponseFromDevice(SecurityMessageType securityMessageType, int i2, byte[] bArr) {
        super(securityMessageType, i2);
        this.signedNonce = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public static ChallengeResponseFromDeviceBuilder builder() {
        return new ChallengeResponseFromDeviceBuilder();
    }

    public byte[] getSignedNonce() {
        byte[] bArr = this.signedNonce;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }
}
