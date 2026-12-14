package com.amazon.accesspointdx.lockerinteraction.model.checkin;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class SecurityCredentials {

    @SerializedName("csid")
    private Integer cipherSuiteId;

    @SerializedName("ds")
    private String digitalSignature;

    @SerializedName("epsk")
    private String encryptedPrimarySessionKey;

    @SerializedName("essk")
    private String encryptedSecondarySessionKey;

    @SerializedName("ssk")
    private String secondarySessionKey;

    @SerializedName("tpk")
    private String targetPublicKey;

    public static class SecurityCredentialsBuilder {
        private Integer cipherSuiteId;
        private String digitalSignature;
        private String encryptedPrimarySessionKey;
        private String encryptedSecondarySessionKey;
        private String secondarySessionKey;
        private String targetPublicKey;

        public SecurityCredentials build() {
            return new SecurityCredentials(this.targetPublicKey, this.secondarySessionKey, this.encryptedSecondarySessionKey, this.encryptedPrimarySessionKey, this.digitalSignature, this.cipherSuiteId);
        }

        public SecurityCredentialsBuilder cipherSuiteId(Integer num) {
            if (num == null) {
                throw new NullPointerException("cipherSuiteId is marked non-null but is null");
            }
            this.cipherSuiteId = num;
            return this;
        }

        public SecurityCredentialsBuilder digitalSignature(String str) {
            if (str == null) {
                throw new NullPointerException("digitalSignature is marked non-null but is null");
            }
            this.digitalSignature = str;
            return this;
        }

        public SecurityCredentialsBuilder encryptedPrimarySessionKey(String str) {
            if (str == null) {
                throw new NullPointerException("encryptedPrimarySessionKey is marked non-null but is null");
            }
            this.encryptedPrimarySessionKey = str;
            return this;
        }

        public SecurityCredentialsBuilder encryptedSecondarySessionKey(String str) {
            if (str == null) {
                throw new NullPointerException("encryptedSecondarySessionKey is marked non-null but is null");
            }
            this.encryptedSecondarySessionKey = str;
            return this;
        }

        public SecurityCredentialsBuilder secondarySessionKey(String str) {
            if (str == null) {
                throw new NullPointerException("secondarySessionKey is marked non-null but is null");
            }
            this.secondarySessionKey = str;
            return this;
        }

        public SecurityCredentialsBuilder targetPublicKey(String str) {
            if (str == null) {
                throw new NullPointerException("targetPublicKey is marked non-null but is null");
            }
            this.targetPublicKey = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SecurityCredentials.SecurityCredentialsBuilder(targetPublicKey=");
            sb.append(this.targetPublicKey);
            sb.append(", secondarySessionKey=");
            sb.append(this.secondarySessionKey);
            sb.append(", encryptedSecondarySessionKey=");
            sb.append(this.encryptedSecondarySessionKey);
            sb.append(", encryptedPrimarySessionKey=");
            sb.append(this.encryptedPrimarySessionKey);
            sb.append(", digitalSignature=");
            sb.append(this.digitalSignature);
            sb.append(", cipherSuiteId=");
            return Transition$$ExternalSyntheticLambda2.m(sb, this.cipherSuiteId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SecurityCredentials(String str, String str2, String str3, String str4, String str5, Integer num) {
        if (str == null) {
            throw new NullPointerException("targetPublicKey is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("secondarySessionKey is marked non-null but is null");
        }
        if (str3 == null) {
            throw new NullPointerException("encryptedSecondarySessionKey is marked non-null but is null");
        }
        if (str4 == null) {
            throw new NullPointerException("encryptedPrimarySessionKey is marked non-null but is null");
        }
        if (str5 == null) {
            throw new NullPointerException("digitalSignature is marked non-null but is null");
        }
        if (num == null) {
            throw new NullPointerException("cipherSuiteId is marked non-null but is null");
        }
        this.targetPublicKey = str;
        this.secondarySessionKey = str2;
        this.encryptedSecondarySessionKey = str3;
        this.encryptedPrimarySessionKey = str4;
        this.digitalSignature = str5;
        this.cipherSuiteId = num;
    }

    public static SecurityCredentialsBuilder builder() {
        return new SecurityCredentialsBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof SecurityCredentials;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecurityCredentials)) {
            return false;
        }
        SecurityCredentials securityCredentials = (SecurityCredentials) obj;
        if (!securityCredentials.canEqual(this)) {
            return false;
        }
        Integer cipherSuiteId = getCipherSuiteId();
        Integer cipherSuiteId2 = securityCredentials.getCipherSuiteId();
        if (cipherSuiteId != null ? !cipherSuiteId.equals(cipherSuiteId2) : cipherSuiteId2 != null) {
            return false;
        }
        String targetPublicKey = getTargetPublicKey();
        String targetPublicKey2 = securityCredentials.getTargetPublicKey();
        if (targetPublicKey != null ? !targetPublicKey.equals(targetPublicKey2) : targetPublicKey2 != null) {
            return false;
        }
        String secondarySessionKey = getSecondarySessionKey();
        String secondarySessionKey2 = securityCredentials.getSecondarySessionKey();
        if (secondarySessionKey != null ? !secondarySessionKey.equals(secondarySessionKey2) : secondarySessionKey2 != null) {
            return false;
        }
        String encryptedSecondarySessionKey = getEncryptedSecondarySessionKey();
        String encryptedSecondarySessionKey2 = securityCredentials.getEncryptedSecondarySessionKey();
        if (encryptedSecondarySessionKey != null ? !encryptedSecondarySessionKey.equals(encryptedSecondarySessionKey2) : encryptedSecondarySessionKey2 != null) {
            return false;
        }
        String encryptedPrimarySessionKey = getEncryptedPrimarySessionKey();
        String encryptedPrimarySessionKey2 = securityCredentials.getEncryptedPrimarySessionKey();
        if (encryptedPrimarySessionKey != null ? !encryptedPrimarySessionKey.equals(encryptedPrimarySessionKey2) : encryptedPrimarySessionKey2 != null) {
            return false;
        }
        String digitalSignature = getDigitalSignature();
        String digitalSignature2 = securityCredentials.getDigitalSignature();
        return digitalSignature != null ? digitalSignature.equals(digitalSignature2) : digitalSignature2 == null;
    }

    public Integer getCipherSuiteId() {
        return this.cipherSuiteId;
    }

    public String getDigitalSignature() {
        return this.digitalSignature;
    }

    public String getEncryptedPrimarySessionKey() {
        return this.encryptedPrimarySessionKey;
    }

    public String getEncryptedSecondarySessionKey() {
        return this.encryptedSecondarySessionKey;
    }

    public String getSecondarySessionKey() {
        return this.secondarySessionKey;
    }

    public String getTargetPublicKey() {
        return this.targetPublicKey;
    }

    public int hashCode() {
        Integer cipherSuiteId = getCipherSuiteId();
        int iHashCode = cipherSuiteId == null ? 43 : cipherSuiteId.hashCode();
        String targetPublicKey = getTargetPublicKey();
        int iHashCode2 = ((iHashCode + 59) * 59) + (targetPublicKey == null ? 43 : targetPublicKey.hashCode());
        String secondarySessionKey = getSecondarySessionKey();
        int iHashCode3 = (iHashCode2 * 59) + (secondarySessionKey == null ? 43 : secondarySessionKey.hashCode());
        String encryptedSecondarySessionKey = getEncryptedSecondarySessionKey();
        int iHashCode4 = (iHashCode3 * 59) + (encryptedSecondarySessionKey == null ? 43 : encryptedSecondarySessionKey.hashCode());
        String encryptedPrimarySessionKey = getEncryptedPrimarySessionKey();
        int i2 = iHashCode4 * 59;
        int iHashCode5 = encryptedPrimarySessionKey == null ? 43 : encryptedPrimarySessionKey.hashCode();
        String digitalSignature = getDigitalSignature();
        return ((i2 + iHashCode5) * 59) + (digitalSignature != null ? digitalSignature.hashCode() : 43);
    }
}
