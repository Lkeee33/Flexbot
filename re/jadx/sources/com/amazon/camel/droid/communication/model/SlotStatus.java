package com.amazon.camel.droid.communication.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Arrays;

/* JADX INFO: loaded from: classes23.dex */
public class SlotStatus {
    private String encryptedNotificationDataBytes;
    private Boolean isFull;
    private Boolean isOpen;
    private byte[] retrievalKeyInfo;

    public static class SlotStatusBuilder {
        private String encryptedNotificationDataBytes;
        private Boolean isFull;
        private Boolean isOpen;
        private byte[] retrievalKeyInfo;

        public SlotStatus build() {
            return new SlotStatus(this.isFull, this.isOpen, this.retrievalKeyInfo, this.encryptedNotificationDataBytes);
        }

        public SlotStatusBuilder encryptedNotificationDataBytes(String str) {
            this.encryptedNotificationDataBytes = str;
            return this;
        }

        public SlotStatusBuilder isFull(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isFull is marked non-null but is null");
            }
            this.isFull = bool;
            return this;
        }

        public SlotStatusBuilder isOpen(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isOpen is marked non-null but is null");
            }
            this.isOpen = bool;
            return this;
        }

        public SlotStatusBuilder retrievalKeyInfo(byte[] bArr) {
            this.retrievalKeyInfo = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SlotStatus.SlotStatusBuilder(isFull=");
            sb.append(this.isFull);
            sb.append(", isOpen=");
            sb.append(this.isOpen);
            sb.append(", retrievalKeyInfo=");
            sb.append(Arrays.toString(this.retrievalKeyInfo));
            sb.append(", encryptedNotificationDataBytes=");
            return G$$ExternalSyntheticOutline0.m(sb, this.encryptedNotificationDataBytes, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SlotStatus(Boolean bool, Boolean bool2, byte[] bArr, String str) {
        if (bool == null) {
            throw new NullPointerException("isFull is marked non-null but is null");
        }
        if (bool2 == null) {
            throw new NullPointerException("isOpen is marked non-null but is null");
        }
        this.isFull = bool;
        this.isOpen = bool2;
        this.retrievalKeyInfo = bArr;
        this.encryptedNotificationDataBytes = str;
    }

    public static SlotStatusBuilder builder() {
        return new SlotStatusBuilder();
    }

    public String getEncryptedNotificationDataBytes() {
        return this.encryptedNotificationDataBytes;
    }

    public Boolean getIsFull() {
        return this.isFull;
    }

    public Boolean getIsOpen() {
        return this.isOpen;
    }

    public byte[] getRetrievalKeyInfo() {
        byte[] bArr = this.retrievalKeyInfo;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public String toString() {
        return "SlotStatus(isFull=" + getIsFull() + ", isOpen=" + getIsOpen() + ", retrievalKeyInfo=" + Arrays.toString(getRetrievalKeyInfo()) + ", encryptedNotificationDataBytes=" + getEncryptedNotificationDataBytes() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
