package com.amazon.accesspoint.security.message.security.model;

import com.amazon.accesspoint.security.message.SecurityMessageType;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;

/* JADX INFO: loaded from: classes22.dex */
public class ChallengeRequestForDevice extends SecurityMessage {

    @JsonProperty("e")
    private byte[] randomNonce;

    public static class ChallengeRequestForDeviceBuilder {
        private byte[] randomNonce;
        private SecurityMessageType securityMessageType;
        private int version;

        public ChallengeRequestForDevice build() {
            return new ChallengeRequestForDevice(this.securityMessageType, this.version, this.randomNonce);
        }

        public ChallengeRequestForDeviceBuilder randomNonce(byte[] bArr) {
            this.randomNonce = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
            return this;
        }

        public ChallengeRequestForDeviceBuilder securityMessageType(SecurityMessageType securityMessageType) {
            this.securityMessageType = securityMessageType;
            return this;
        }

        public ChallengeRequestForDeviceBuilder version(int i2) {
            this.version = i2;
            return this;
        }
    }

    private ChallengeRequestForDevice() {
    }

    public ChallengeRequestForDevice(SecurityMessageType securityMessageType, int i2, byte[] bArr) {
        super(securityMessageType, i2);
        this.randomNonce = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public static ChallengeRequestForDeviceBuilder builder() {
        return new ChallengeRequestForDeviceBuilder();
    }

    public byte[] getRandomNonce() {
        byte[] bArr = this.randomNonce;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }
}
