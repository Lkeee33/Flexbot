package com.amazon.accesspointdxcore.model.common;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class Slot implements Cloneable {
    private List<String> attributes;
    private Long dimensionId;
    private EncryptedSlotData encryptedSlotData;
    private String inactiveReason;
    private Boolean isActive;
    private Boolean isOccupied;
    private Boolean isUsable;
    private Long lastUpdatedTimestamp;
    private String localSlotId;
    private String moduleId;
    private String slotId;

    public static class SlotBuilder {
        private List<String> attributes;
        private Long dimensionId;
        private EncryptedSlotData encryptedSlotData;
        private String inactiveReason;
        private Boolean isActive;
        private Boolean isOccupied;
        private Boolean isUsable;
        private Long lastUpdatedTimestamp;
        private String localSlotId;
        private String moduleId;
        private String slotId;

        public SlotBuilder attributes(List<String> list) {
            this.attributes = list;
            return this;
        }

        public Slot build() {
            return new Slot(this.slotId, this.isActive, this.isUsable, this.isOccupied, this.inactiveReason, this.moduleId, this.localSlotId, this.attributes, this.dimensionId, this.encryptedSlotData, this.lastUpdatedTimestamp);
        }

        public SlotBuilder dimensionId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("dimensionId is marked non-null but is null");
            }
            this.dimensionId = l2;
            return this;
        }

        public SlotBuilder encryptedSlotData(EncryptedSlotData encryptedSlotData) {
            this.encryptedSlotData = encryptedSlotData;
            return this;
        }

        public SlotBuilder inactiveReason(String str) {
            this.inactiveReason = str;
            return this;
        }

        public SlotBuilder isActive(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isActive is marked non-null but is null");
            }
            this.isActive = bool;
            return this;
        }

        public SlotBuilder isOccupied(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isOccupied is marked non-null but is null");
            }
            this.isOccupied = bool;
            return this;
        }

        public SlotBuilder isUsable(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isUsable is marked non-null but is null");
            }
            this.isUsable = bool;
            return this;
        }

        public SlotBuilder lastUpdatedTimestamp(Long l2) {
            this.lastUpdatedTimestamp = l2;
            return this;
        }

        public SlotBuilder localSlotId(String str) {
            if (str == null) {
                throw new NullPointerException("localSlotId is marked non-null but is null");
            }
            this.localSlotId = str;
            return this;
        }

        public SlotBuilder moduleId(String str) {
            if (str == null) {
                throw new NullPointerException("moduleId is marked non-null but is null");
            }
            this.moduleId = str;
            return this;
        }

        public SlotBuilder slotId(String str) {
            if (str == null) {
                throw new NullPointerException("slotId is marked non-null but is null");
            }
            this.slotId = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Slot.SlotBuilder(slotId=");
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
            sb.append(", encryptedSlotData=");
            sb.append(this.encryptedSlotData);
            sb.append(", lastUpdatedTimestamp=");
            return j$a$$ExternalSyntheticOutline0.m(sb, this.lastUpdatedTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public Slot(String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, String str4, List<String> list, Long l2, EncryptedSlotData encryptedSlotData, Long l3) {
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
        this.slotId = str;
        this.isActive = bool;
        this.isUsable = bool2;
        this.isOccupied = bool3;
        this.inactiveReason = str2;
        this.moduleId = str3;
        this.localSlotId = str4;
        this.attributes = list;
        this.dimensionId = l2;
        this.encryptedSlotData = encryptedSlotData;
        this.lastUpdatedTimestamp = l3;
    }

    public static SlotBuilder builder() {
        return new SlotBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Slot;
    }

    public Object clone() throws CloneNotSupportedException {
        return (Slot) super.clone();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Slot)) {
            return false;
        }
        Slot slot = (Slot) obj;
        if (!slot.canEqual(this)) {
            return false;
        }
        Boolean isActive = getIsActive();
        Boolean isActive2 = slot.getIsActive();
        if (isActive != null ? !isActive.equals(isActive2) : isActive2 != null) {
            return false;
        }
        Boolean isUsable = getIsUsable();
        Boolean isUsable2 = slot.getIsUsable();
        if (isUsable != null ? !isUsable.equals(isUsable2) : isUsable2 != null) {
            return false;
        }
        Boolean isOccupied = getIsOccupied();
        Boolean isOccupied2 = slot.getIsOccupied();
        if (isOccupied != null ? !isOccupied.equals(isOccupied2) : isOccupied2 != null) {
            return false;
        }
        Long dimensionId = getDimensionId();
        Long dimensionId2 = slot.getDimensionId();
        if (dimensionId != null ? !dimensionId.equals(dimensionId2) : dimensionId2 != null) {
            return false;
        }
        Long lastUpdatedTimestamp = getLastUpdatedTimestamp();
        Long lastUpdatedTimestamp2 = slot.getLastUpdatedTimestamp();
        if (lastUpdatedTimestamp != null ? !lastUpdatedTimestamp.equals(lastUpdatedTimestamp2) : lastUpdatedTimestamp2 != null) {
            return false;
        }
        String slotId = getSlotId();
        String slotId2 = slot.getSlotId();
        if (slotId != null ? !slotId.equals(slotId2) : slotId2 != null) {
            return false;
        }
        String inactiveReason = getInactiveReason();
        String inactiveReason2 = slot.getInactiveReason();
        if (inactiveReason != null ? !inactiveReason.equals(inactiveReason2) : inactiveReason2 != null) {
            return false;
        }
        String moduleId = getModuleId();
        String moduleId2 = slot.getModuleId();
        if (moduleId != null ? !moduleId.equals(moduleId2) : moduleId2 != null) {
            return false;
        }
        String localSlotId = getLocalSlotId();
        String localSlotId2 = slot.getLocalSlotId();
        if (localSlotId != null ? !localSlotId.equals(localSlotId2) : localSlotId2 != null) {
            return false;
        }
        List<String> attributes = getAttributes();
        List<String> attributes2 = slot.getAttributes();
        if (attributes != null ? !attributes.equals(attributes2) : attributes2 != null) {
            return false;
        }
        EncryptedSlotData encryptedSlotData = getEncryptedSlotData();
        EncryptedSlotData encryptedSlotData2 = slot.getEncryptedSlotData();
        return encryptedSlotData != null ? encryptedSlotData.equals(encryptedSlotData2) : encryptedSlotData2 == null;
    }

    public int getAttributeCount() {
        List<String> list = this.attributes;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<String> getAttributes() {
        return this.attributes;
    }

    public Long getDimensionId() {
        return this.dimensionId;
    }

    public EncryptedSlotData getEncryptedSlotData() {
        return this.encryptedSlotData;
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

    public Boolean getIsUsableAndActive() {
        return Boolean.valueOf(this.isUsable.booleanValue() && this.isActive.booleanValue());
    }

    public Long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getLocalSlotId() {
        return this.localSlotId;
    }

    public String getModuleId() {
        return this.moduleId;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public int hashCode() {
        Boolean isActive = getIsActive();
        int iHashCode = isActive == null ? 43 : isActive.hashCode();
        Boolean isUsable = getIsUsable();
        int iHashCode2 = ((iHashCode + 59) * 59) + (isUsable == null ? 43 : isUsable.hashCode());
        Boolean isOccupied = getIsOccupied();
        int iHashCode3 = (iHashCode2 * 59) + (isOccupied == null ? 43 : isOccupied.hashCode());
        Long dimensionId = getDimensionId();
        int iHashCode4 = (iHashCode3 * 59) + (dimensionId == null ? 43 : dimensionId.hashCode());
        Long lastUpdatedTimestamp = getLastUpdatedTimestamp();
        int iHashCode5 = (iHashCode4 * 59) + (lastUpdatedTimestamp == null ? 43 : lastUpdatedTimestamp.hashCode());
        String slotId = getSlotId();
        int iHashCode6 = (iHashCode5 * 59) + (slotId == null ? 43 : slotId.hashCode());
        String inactiveReason = getInactiveReason();
        int iHashCode7 = (iHashCode6 * 59) + (inactiveReason == null ? 43 : inactiveReason.hashCode());
        String moduleId = getModuleId();
        int iHashCode8 = (iHashCode7 * 59) + (moduleId == null ? 43 : moduleId.hashCode());
        String localSlotId = getLocalSlotId();
        int iHashCode9 = (iHashCode8 * 59) + (localSlotId == null ? 43 : localSlotId.hashCode());
        List<String> attributes = getAttributes();
        int i2 = iHashCode9 * 59;
        int iHashCode10 = attributes == null ? 43 : attributes.hashCode();
        EncryptedSlotData encryptedSlotData = getEncryptedSlotData();
        return ((i2 + iHashCode10) * 59) + (encryptedSlotData != null ? encryptedSlotData.hashCode() : 43);
    }

    public void setEncryptedSlotData(EncryptedSlotData encryptedSlotData) {
        this.encryptedSlotData = encryptedSlotData;
    }

    public void setInactiveReason(String str) {
        this.inactiveReason = str;
    }

    public void setIsActive(Boolean bool) {
        if (bool == null) {
            throw new NullPointerException("isActive is marked non-null but is null");
        }
        this.isActive = bool;
    }

    public void setIsOccupied(Boolean bool) {
        if (bool == null) {
            throw new NullPointerException("isOccupied is marked non-null but is null");
        }
        this.isOccupied = bool;
    }

    public void setIsUsable(Boolean bool) {
        if (bool == null) {
            throw new NullPointerException("isUsable is marked non-null but is null");
        }
        this.isUsable = bool;
    }

    public void setLastUpdatedTimestamp(Long l2) {
        this.lastUpdatedTimestamp = l2;
    }

    public String toString() {
        return "Slot(slotId=" + getSlotId() + ", isActive=" + getIsActive() + ", isUsable=" + getIsUsable() + ", isOccupied=" + getIsOccupied() + ", inactiveReason=" + getInactiveReason() + ", moduleId=" + getModuleId() + ", localSlotId=" + getLocalSlotId() + ", attributes=" + getAttributes() + ", dimensionId=" + getDimensionId() + ", encryptedSlotData=" + getEncryptedSlotData() + ", lastUpdatedTimestamp=" + getLastUpdatedTimestamp() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
