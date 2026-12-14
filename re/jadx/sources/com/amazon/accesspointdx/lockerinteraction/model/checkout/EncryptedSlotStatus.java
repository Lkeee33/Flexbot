package com.amazon.accesspointdx.lockerinteraction.model.checkout;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class EncryptedSlotStatus {

    @SerializedName("sb")
    private String encryptedStatusBytes;

    @SerializedName("sid")
    private String sessionId;

    public static class EncryptedSlotStatusBuilder {
        private String encryptedStatusBytes;
        private String sessionId;

        public EncryptedSlotStatus build() {
            return new EncryptedSlotStatus(this.sessionId, this.encryptedStatusBytes);
        }

        public EncryptedSlotStatusBuilder encryptedStatusBytes(String str) {
            if (str == null) {
                throw new NullPointerException("encryptedStatusBytes is marked non-null but is null");
            }
            this.encryptedStatusBytes = str;
            return this;
        }

        public EncryptedSlotStatusBuilder sessionId(String str) {
            if (str == null) {
                throw new NullPointerException("sessionId is marked non-null but is null");
            }
            this.sessionId = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("EncryptedSlotStatus.EncryptedSlotStatusBuilder(sessionId=");
            sb.append(this.sessionId);
            sb.append(", encryptedStatusBytes=");
            return G$$ExternalSyntheticOutline0.m(sb, this.encryptedStatusBytes, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public EncryptedSlotStatus(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("sessionId is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("encryptedStatusBytes is marked non-null but is null");
        }
        this.sessionId = str;
        this.encryptedStatusBytes = str2;
    }

    public static EncryptedSlotStatusBuilder builder() {
        return new EncryptedSlotStatusBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof EncryptedSlotStatus;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EncryptedSlotStatus)) {
            return false;
        }
        EncryptedSlotStatus encryptedSlotStatus = (EncryptedSlotStatus) obj;
        if (!encryptedSlotStatus.canEqual(this)) {
            return false;
        }
        String sessionId = getSessionId();
        String sessionId2 = encryptedSlotStatus.getSessionId();
        if (sessionId != null ? !sessionId.equals(sessionId2) : sessionId2 != null) {
            return false;
        }
        String encryptedStatusBytes = getEncryptedStatusBytes();
        String encryptedStatusBytes2 = encryptedSlotStatus.getEncryptedStatusBytes();
        return encryptedStatusBytes != null ? encryptedStatusBytes.equals(encryptedStatusBytes2) : encryptedStatusBytes2 == null;
    }

    public String getEncryptedStatusBytes() {
        return this.encryptedStatusBytes;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        String sessionId = getSessionId();
        int iHashCode = sessionId == null ? 43 : sessionId.hashCode();
        String encryptedStatusBytes = getEncryptedStatusBytes();
        return ((iHashCode + 59) * 59) + (encryptedStatusBytes != null ? encryptedStatusBytes.hashCode() : 43);
    }

    public String toString() {
        return "EncryptedSlotStatus(sessionId=" + getSessionId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
