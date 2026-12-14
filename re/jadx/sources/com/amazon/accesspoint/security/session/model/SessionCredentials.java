package com.amazon.accesspoint.security.session.model;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes22.dex */
public class SessionCredentials {
    private Integer cipherSuiteId;
    private final byte[] cloudDigitalSignature;
    private final byte[] cloudSessionId;
    private final byte[] encryptedCloudEncryptionKey;
    private final byte[] encryptedLocalEncryptionKey;
    private final String secondarySessionKey;
    private final byte[] sessionExpirationTimestamp;
    private final String targetPublicKey;

    public static class SessionCredentialsBuilder {
        private Integer cipherSuiteId;
        private byte[] cloudDigitalSignature;
        private byte[] cloudSessionId;
        private byte[] encryptedCloudEncryptionKey;
        private byte[] encryptedLocalEncryptionKey;
        private String secondarySessionKey;
        private byte[] sessionExpirationTimestamp;
        private String targetPublicKey;

        public SessionCredentials build() {
            return new SessionCredentials(this.encryptedCloudEncryptionKey, this.encryptedLocalEncryptionKey, this.sessionExpirationTimestamp, this.cloudSessionId, this.cloudDigitalSignature, this.cipherSuiteId, this.secondarySessionKey, this.targetPublicKey);
        }

        public SessionCredentialsBuilder cipherSuiteId(Integer num) {
            if (num == null) {
                throw new NullPointerException("cipherSuiteId is marked non-null but is null");
            }
            this.cipherSuiteId = num;
            return this;
        }

        public SessionCredentialsBuilder cloudDigitalSignature(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("cloudDigitalSignature is marked non-null but is null");
            }
            this.cloudDigitalSignature = Arrays.copyOf(bArr, bArr.length);
            return this;
        }

        public SessionCredentialsBuilder cloudSessionId(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("cloudSessionId is marked non-null but is null");
            }
            this.cloudSessionId = Arrays.copyOf(bArr, bArr.length);
            return this;
        }

        public SessionCredentialsBuilder encryptedCloudEncryptionKey(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("encryptedCloudEncryptionKey is marked non-null but is null");
            }
            this.encryptedCloudEncryptionKey = Arrays.copyOf(bArr, bArr.length);
            return this;
        }

        public SessionCredentialsBuilder encryptedLocalEncryptionKey(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("encryptedLocalEncryptionKey is marked non-null but is null");
            }
            this.encryptedLocalEncryptionKey = Arrays.copyOf(bArr, bArr.length);
            return this;
        }

        public SessionCredentialsBuilder secondarySessionKey(String str) {
            if (str == null) {
                throw new NullPointerException("secondarySessionKey is marked non-null but is null");
            }
            this.secondarySessionKey = str;
            return this;
        }

        public SessionCredentialsBuilder sessionExpirationTimestamp(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("sessionExpirationTimestamp is marked non-null but is null");
            }
            this.sessionExpirationTimestamp = Arrays.copyOf(bArr, bArr.length);
            return this;
        }

        public SessionCredentialsBuilder targetPublicKey(String str) {
            if (str == null) {
                throw new NullPointerException("targetPublicKey is marked non-null but is null");
            }
            this.targetPublicKey = str;
            return this;
        }

        public String toString() {
            String string = Arrays.toString(this.encryptedCloudEncryptionKey);
            String string2 = Arrays.toString(this.encryptedLocalEncryptionKey);
            String string3 = Arrays.toString(this.sessionExpirationTimestamp);
            String string4 = Arrays.toString(this.cloudSessionId);
            String string5 = Arrays.toString(this.cloudDigitalSignature);
            Integer num = this.cipherSuiteId;
            String str = this.secondarySessionKey;
            String str2 = this.targetPublicKey;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SessionCredentials.SessionCredentialsBuilder(encryptedCloudEncryptionKey=", string, ", encryptedLocalEncryptionKey=", string2, ", sessionExpirationTimestamp=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, string3, ", cloudSessionId=", string4, ", cloudDigitalSignature=");
            FtsTableInfo$$ExternalSyntheticOutline0.m(num, string5, ", cipherSuiteId=", ", secondarySessionKey=", sbM);
            return C0742g$$ExternalSyntheticOutline0.m(sbM, str, ", targetPublicKey=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SessionCredentials(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, Integer num, String str, String str2) {
        if (bArr == null) {
            throw new NullPointerException("encryptedCloudEncryptionKey is marked non-null but is null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("encryptedLocalEncryptionKey is marked non-null but is null");
        }
        if (bArr3 == null) {
            throw new NullPointerException("sessionExpirationTimestamp is marked non-null but is null");
        }
        if (bArr4 == null) {
            throw new NullPointerException("cloudSessionId is marked non-null but is null");
        }
        if (bArr5 == null) {
            throw new NullPointerException("cloudDigitalSignature is marked non-null but is null");
        }
        if (num == null) {
            throw new NullPointerException("cipherSuiteId is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("secondarySessionKey is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("targetPublicKey is marked non-null but is null");
        }
        this.encryptedCloudEncryptionKey = bArr;
        this.encryptedLocalEncryptionKey = bArr2;
        this.sessionExpirationTimestamp = bArr3;
        this.cloudSessionId = bArr4;
        this.cloudDigitalSignature = bArr5;
        this.cipherSuiteId = num;
        this.secondarySessionKey = str;
        this.targetPublicKey = str2;
    }

    public static SessionCredentialsBuilder builder() {
        return new SessionCredentialsBuilder();
    }

    public Integer getCipherSuiteId() {
        return this.cipherSuiteId;
    }

    public byte[] getCloudDigitialSignature() {
        byte[] bArr = this.cloudDigitalSignature;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public byte[] getCloudSessionId() {
        byte[] bArr = this.cloudSessionId;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public byte[] getEncryptedCloudEncryptionKey() {
        byte[] bArr = this.encryptedCloudEncryptionKey;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public byte[] getEncryptedLocalEncryptionKey() {
        byte[] bArr = this.encryptedLocalEncryptionKey;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public String getSecondarySessionKey() {
        return this.secondarySessionKey;
    }

    public byte[] getSessionExpirationTimestamp() {
        byte[] bArr = this.sessionExpirationTimestamp;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public String getTargetPublicKey() {
        return this.targetPublicKey;
    }
}
