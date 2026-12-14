package com.amazon.accesspointdx.lockerinteraction.model.checkout;

import com.amazon.accesspointdx.lockerinteraction.model.common.Slot;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class CheckOutSlot extends Slot {

    @SerializedName("ess")
    private EncryptedSlotStatus encryptedSlotStatus;

    @SerializedName("inre")
    private String inactiveReason;

    @SerializedName("ac")
    private Boolean isActive;

    @SerializedName("lu")
    private Long lastUpdatedTimestamp;

    public static class CheckOutSlotBuilder {
        private EncryptedSlotStatus encryptedSlotStatus;
        private String id;
        private String inactiveReason;
        private Boolean isActive;
        private Long lastUpdatedTimestamp;

        public CheckOutSlot build() {
            return new CheckOutSlot(this.id, this.isActive, this.inactiveReason, this.encryptedSlotStatus, this.lastUpdatedTimestamp);
        }

        public CheckOutSlotBuilder encryptedSlotStatus(EncryptedSlotStatus encryptedSlotStatus) {
            this.encryptedSlotStatus = encryptedSlotStatus;
            return this;
        }

        public CheckOutSlotBuilder id(String str) {
            this.id = str;
            return this;
        }

        public CheckOutSlotBuilder inactiveReason(String str) {
            this.inactiveReason = str;
            return this;
        }

        public CheckOutSlotBuilder isActive(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isActive is marked non-null but is null");
            }
            this.isActive = bool;
            return this;
        }

        public CheckOutSlotBuilder lastUpdatedTimestamp(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("lastUpdatedTimestamp is marked non-null but is null");
            }
            this.lastUpdatedTimestamp = l2;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CheckOutSlot.CheckOutSlotBuilder(id=");
            sb.append(this.id);
            sb.append(", isActive=");
            sb.append(this.isActive);
            sb.append(", inactiveReason=");
            sb.append(this.inactiveReason);
            sb.append(", encryptedSlotStatus=");
            sb.append(this.encryptedSlotStatus);
            sb.append(", lastUpdatedTimestamp=");
            return j$a$$ExternalSyntheticOutline0.m(sb, this.lastUpdatedTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public CheckOutSlot(String str, Boolean bool, String str2, EncryptedSlotStatus encryptedSlotStatus, Long l2) {
        super(str);
        if (bool == null) {
            throw new NullPointerException("isActive is marked non-null but is null");
        }
        if (l2 == null) {
            throw new NullPointerException("lastUpdatedTimestamp is marked non-null but is null");
        }
        this.isActive = bool;
        this.inactiveReason = str2;
        this.encryptedSlotStatus = encryptedSlotStatus;
        this.lastUpdatedTimestamp = l2;
    }

    public static CheckOutSlotBuilder builder() {
        return new CheckOutSlotBuilder();
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public boolean canEqual(Object obj) {
        return obj instanceof CheckOutSlot;
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckOutSlot)) {
            return false;
        }
        CheckOutSlot checkOutSlot = (CheckOutSlot) obj;
        if (!checkOutSlot.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        Boolean isActive = getIsActive();
        Boolean isActive2 = checkOutSlot.getIsActive();
        if (isActive != null ? !isActive.equals(isActive2) : isActive2 != null) {
            return false;
        }
        Long lastUpdatedTimestamp = getLastUpdatedTimestamp();
        Long lastUpdatedTimestamp2 = checkOutSlot.getLastUpdatedTimestamp();
        if (lastUpdatedTimestamp != null ? !lastUpdatedTimestamp.equals(lastUpdatedTimestamp2) : lastUpdatedTimestamp2 != null) {
            return false;
        }
        String inactiveReason = getInactiveReason();
        String inactiveReason2 = checkOutSlot.getInactiveReason();
        if (inactiveReason != null ? !inactiveReason.equals(inactiveReason2) : inactiveReason2 != null) {
            return false;
        }
        EncryptedSlotStatus encryptedSlotStatus = getEncryptedSlotStatus();
        EncryptedSlotStatus encryptedSlotStatus2 = checkOutSlot.getEncryptedSlotStatus();
        return encryptedSlotStatus != null ? encryptedSlotStatus.equals(encryptedSlotStatus2) : encryptedSlotStatus2 == null;
    }

    public EncryptedSlotStatus getEncryptedSlotStatus() {
        return this.encryptedSlotStatus;
    }

    public String getInactiveReason() {
        return this.inactiveReason;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public int hashCode() {
        int iHashCode = super.hashCode();
        Boolean isActive = getIsActive();
        int iHashCode2 = (iHashCode * 59) + (isActive == null ? 43 : isActive.hashCode());
        Long lastUpdatedTimestamp = getLastUpdatedTimestamp();
        int iHashCode3 = (iHashCode2 * 59) + (lastUpdatedTimestamp == null ? 43 : lastUpdatedTimestamp.hashCode());
        String inactiveReason = getInactiveReason();
        int i2 = iHashCode3 * 59;
        int iHashCode4 = inactiveReason == null ? 43 : inactiveReason.hashCode();
        EncryptedSlotStatus encryptedSlotStatus = getEncryptedSlotStatus();
        return ((i2 + iHashCode4) * 59) + (encryptedSlotStatus != null ? encryptedSlotStatus.hashCode() : 43);
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public String toString() {
        return "CheckOutSlot(super=" + super.toString() + ", isActive=" + getIsActive() + ", inactiveReason=" + getInactiveReason() + ", lastUpdatedTimestamp=" + getLastUpdatedTimestamp() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
