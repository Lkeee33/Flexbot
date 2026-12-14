package com.amazon.accesspointdx.lockerinteraction.model.checkout;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.callercontext.ContextChain;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class CheckOutData {

    @SerializedName("apid")
    private String accessPointId;

    @SerializedName("ct")
    private Long createdTime;

    @SerializedName(ContextChain.TAG_PRODUCT)
    private List<CheckOutPackage> packages;

    @SerializedName("slots")
    private List<CheckOutSlot> slots;

    @SerializedName("ver")
    private Double version;

    public static class CheckOutDataBuilder {
        private String accessPointId;
        private Long createdTime;
        private List<CheckOutPackage> packages;
        private List<CheckOutSlot> slots;
        private Double version;

        public CheckOutDataBuilder accessPointId(String str) {
            if (str == null) {
                throw new NullPointerException("accessPointId is marked non-null but is null");
            }
            this.accessPointId = str;
            return this;
        }

        public CheckOutData build() {
            return new CheckOutData(this.version, this.createdTime, this.packages, this.slots, this.accessPointId);
        }

        public CheckOutDataBuilder createdTime(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("createdTime is marked non-null but is null");
            }
            this.createdTime = l2;
            return this;
        }

        public CheckOutDataBuilder packages(List<CheckOutPackage> list) {
            if (list == null) {
                throw new NullPointerException("packages is marked non-null but is null");
            }
            this.packages = list;
            return this;
        }

        public CheckOutDataBuilder slots(List<CheckOutSlot> list) {
            if (list == null) {
                throw new NullPointerException("slots is marked non-null but is null");
            }
            this.slots = list;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CheckOutData.CheckOutDataBuilder(version=");
            sb.append(this.version);
            sb.append(", createdTime=");
            sb.append(this.createdTime);
            sb.append(", packages=");
            sb.append(this.packages);
            sb.append(", slots=");
            sb.append(this.slots);
            sb.append(", accessPointId=");
            return G$$ExternalSyntheticOutline0.m(sb, this.accessPointId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public CheckOutDataBuilder version(Double d2) {
            if (d2 == null) {
                throw new NullPointerException("version is marked non-null but is null");
            }
            this.version = d2;
            return this;
        }
    }

    public CheckOutData(Double d2, Long l2, List<CheckOutPackage> list, List<CheckOutSlot> list2, String str) {
        if (d2 == null) {
            throw new NullPointerException("version is marked non-null but is null");
        }
        if (l2 == null) {
            throw new NullPointerException("createdTime is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("packages is marked non-null but is null");
        }
        if (list2 == null) {
            throw new NullPointerException("slots is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("accessPointId is marked non-null but is null");
        }
        this.version = d2;
        this.createdTime = l2;
        this.packages = list;
        this.slots = list2;
        this.accessPointId = str;
    }

    public static CheckOutDataBuilder builder() {
        return new CheckOutDataBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof CheckOutData;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckOutData)) {
            return false;
        }
        CheckOutData checkOutData = (CheckOutData) obj;
        if (!checkOutData.canEqual(this)) {
            return false;
        }
        Double version = getVersion();
        Double version2 = checkOutData.getVersion();
        if (version != null ? !version.equals(version2) : version2 != null) {
            return false;
        }
        Long createdTime = getCreatedTime();
        Long createdTime2 = checkOutData.getCreatedTime();
        if (createdTime != null ? !createdTime.equals(createdTime2) : createdTime2 != null) {
            return false;
        }
        List<CheckOutPackage> packages = getPackages();
        List<CheckOutPackage> packages2 = checkOutData.getPackages();
        if (packages != null ? !packages.equals(packages2) : packages2 != null) {
            return false;
        }
        List<CheckOutSlot> slots = getSlots();
        List<CheckOutSlot> slots2 = checkOutData.getSlots();
        if (slots != null ? !slots.equals(slots2) : slots2 != null) {
            return false;
        }
        String accessPointId = getAccessPointId();
        String accessPointId2 = checkOutData.getAccessPointId();
        return accessPointId != null ? accessPointId.equals(accessPointId2) : accessPointId2 == null;
    }

    public String getAccessPointId() {
        return this.accessPointId;
    }

    public Long getCreatedTime() {
        return this.createdTime;
    }

    public List<CheckOutPackage> getPackages() {
        return this.packages;
    }

    public List<CheckOutSlot> getSlots() {
        return this.slots;
    }

    public Double getVersion() {
        return this.version;
    }

    public int hashCode() {
        Double version = getVersion();
        int iHashCode = version == null ? 43 : version.hashCode();
        Long createdTime = getCreatedTime();
        int iHashCode2 = ((iHashCode + 59) * 59) + (createdTime == null ? 43 : createdTime.hashCode());
        List<CheckOutPackage> packages = getPackages();
        int iHashCode3 = (iHashCode2 * 59) + (packages == null ? 43 : packages.hashCode());
        List<CheckOutSlot> slots = getSlots();
        int i2 = iHashCode3 * 59;
        int iHashCode4 = slots == null ? 43 : slots.hashCode();
        String accessPointId = getAccessPointId();
        return ((i2 + iHashCode4) * 59) + (accessPointId != null ? accessPointId.hashCode() : 43);
    }

    public String toString() {
        return "CheckOutData(version=" + getVersion() + ", createdTime=" + getCreatedTime() + ", packages=" + getPackages() + ", slots=" + getSlots() + ", accessPointId=" + getAccessPointId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
