package com.amazon.accesspointdxcore.modules.odin.slotmanager.dao;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class SlotEntity {

    @SerializedName("att")
    private List<String> attributes;

    @SerializedName("dim")
    private Long dimensionId;

    @SerializedName("esb")
    private String encryptedStatusBytes;

    @SerializedName("ir")
    private String inactiveReason;

    @SerializedName("ia")
    private Boolean isActive;

    @SerializedName("io")
    private Boolean isOccupied;

    @SerializedName("iu")
    private Boolean isUsable;

    @SerializedName("lut")
    private Long lastUpdatedTimeStamp;

    @SerializedName("lid")
    private String localSlotId;

    @SerializedName("m")
    private String moduleId;

    @SerializedName("rtk")
    private byte[] retrievalKeyInfo;

    @SerializedName("snd")
    private String sessionId;

    @SerializedName("sid")
    private String slotId;

    public static class SlotEntityBuilder {
        private List<String> attributes;
        private Long dimensionId;
        private String encryptedStatusBytes;
        private String inactiveReason;
        private Boolean isActive;
        private Boolean isOccupied;
        private Boolean isUsable;
        private Long lastUpdatedTimeStamp;
        private String localSlotId;
        private String moduleId;
        private byte[] retrievalKeyInfo;
        private String sessionId;
        private String slotId;

        public SlotEntityBuilder attributes(List<String> list) {
            this.attributes = list;
            return this;
        }

        public SlotEntity build() {
            return new SlotEntity(this.slotId, this.isActive, this.isUsable, this.isOccupied, this.inactiveReason, this.moduleId, this.localSlotId, this.attributes, this.dimensionId, this.lastUpdatedTimeStamp, this.encryptedStatusBytes, this.retrievalKeyInfo, this.sessionId);
        }

        public SlotEntityBuilder dimensionId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("dimensionId is marked non-null but is null");
            }
            this.dimensionId = l2;
            return this;
        }

        public SlotEntityBuilder encryptedStatusBytes(String str) {
            this.encryptedStatusBytes = str;
            return this;
        }

        public SlotEntityBuilder inactiveReason(String str) {
            this.inactiveReason = str;
            return this;
        }

        public SlotEntityBuilder isActive(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isActive is marked non-null but is null");
            }
            this.isActive = bool;
            return this;
        }

        public SlotEntityBuilder isOccupied(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isOccupied is marked non-null but is null");
            }
            this.isOccupied = bool;
            return this;
        }

        public SlotEntityBuilder isUsable(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isUsable is marked non-null but is null");
            }
            this.isUsable = bool;
            return this;
        }

        public SlotEntityBuilder lastUpdatedTimeStamp(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("lastUpdatedTimeStamp is marked non-null but is null");
            }
            this.lastUpdatedTimeStamp = l2;
            return this;
        }

        public SlotEntityBuilder localSlotId(String str) {
            if (str == null) {
                throw new NullPointerException("localSlotId is marked non-null but is null");
            }
            this.localSlotId = str;
            return this;
        }

        public SlotEntityBuilder moduleId(String str) {
            if (str == null) {
                throw new NullPointerException("moduleId is marked non-null but is null");
            }
            this.moduleId = str;
            return this;
        }

        public SlotEntityBuilder retrievalKeyInfo(byte[] bArr) {
            this.retrievalKeyInfo = bArr;
            return this;
        }

        public SlotEntityBuilder sessionId(String str) {
            this.sessionId = str;
            return this;
        }

        public SlotEntityBuilder slotId(String str) {
            if (str == null) {
                throw new NullPointerException("slotId is marked non-null but is null");
            }
            this.slotId = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SlotEntity.SlotEntityBuilder(slotId=");
            sb.append(this.slotId);
            sb.append(", isActive=");
            sb.append(this.isActive);
            sb.append(", isUsable=");
            sb.append(this.isUsable);
            sb.append(", isOccupied=");
            sb.append(this.isOccupied);
            sb.append(", inactiveReason=");
            sb.append(this.inactiveReason);
            sb.append(", moduleId=");
            sb.append(this.moduleId);
            sb.append(", localSlotId=");
            sb.append(this.localSlotId);
            sb.append(", attributes=");
            sb.append(this.attributes);
            sb.append(", dimensionId=");
            sb.append(this.dimensionId);
            sb.append(", lastUpdatedTimeStamp=");
            sb.append(this.lastUpdatedTimeStamp);
            sb.append(", encryptedStatusBytes=");
            sb.append(this.encryptedStatusBytes);
            sb.append(", retrievalKeyInfo=");
            sb.append(Arrays.toString(this.retrievalKeyInfo));
            sb.append(", sessionId=");
            return G$$ExternalSyntheticOutline0.m(sb, this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SlotEntity(String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, String str4, List<String> list, Long l2, Long l3, String str5, byte[] bArr, String str6) {
        if (str == null) {
            throw new NullPointerException("slotId is marked non-null but is null");
        }
        if (bool == null) {
            throw new NullPointerException("isActive is marked non-null but is null");
        }
        if (bool2 == null) {
            throw new NullPointerException("isUsable is marked non-null but is null");
        }
        if (bool3 == null) {
            throw new NullPointerException("isOccupied is marked non-null but is null");
        }
        if (str3 == null) {
            throw new NullPointerException("moduleId is marked non-null but is null");
        }
        if (str4 == null) {
            throw new NullPointerException("localSlotId is marked non-null but is null");
        }
        if (l2 == null) {
            throw new NullPointerException("dimensionId is marked non-null but is null");
        }
        if (l3 == null) {
            throw new NullPointerException("lastUpdatedTimeStamp is marked non-null but is null");
        }
        this.slotId = str;
        this.isActive = bool;
        this.isUsable = bool2;
        this.isOccupied = bool3;
        this.inactiveReason = str2;
        this.moduleId = str3;
        this.localSlotId = str4;
        this.attributes = list;
        this.dimensionId = l2;
        this.lastUpdatedTimeStamp = l3;
        this.encryptedStatusBytes = str5;
        this.retrievalKeyInfo = bArr;
        this.sessionId = str6;
    }

    public static SlotEntityBuilder builder() {
        return new SlotEntityBuilder();
    }

    public List<String> getAttributes() {
        return this.attributes;
    }

    public Long getDimensionId() {
        return this.dimensionId;
    }

    public String getEncryptedStatusBytes() {
        return this.encryptedStatusBytes;
    }

    public String getInactiveReason() {
        return this.inactiveReason;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Boolean getIsOccupied() {
        return this.isOccupied;
    }

    public Boolean getIsUsable() {
        return this.isUsable;
    }

    public Long getLastUpdatedTimeStamp() {
        return this.lastUpdatedTimeStamp;
    }

    public String getLocalSlotId() {
        return this.localSlotId;
    }

    public String getModuleId() {
        return this.moduleId;
    }

    public byte[] getRetrievalKeyInfo() {
        byte[] bArr = this.retrievalKeyInfo;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public String toString() {
        return "SlotEntity(slotId=" + getSlotId() + ", isActive=" + getIsActive() + ", isUsable=" + getIsUsable() + ", isOccupied=" + getIsOccupied() + ", inactiveReason=" + getInactiveReason() + ", moduleId=" + getModuleId() + ", localSlotId=" + getLocalSlotId() + ", attributes=" + getAttributes() + ", dimensionId=" + getDimensionId() + ", lastUpdatedTimeStamp=" + getLastUpdatedTimeStamp() + ", encryptedStatusBytes=" + getEncryptedStatusBytes() + ", retrievalKeyInfo=" + Arrays.toString(getRetrievalKeyInfo()) + ", sessionId=" + getSessionId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
