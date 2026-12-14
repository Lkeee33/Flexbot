package com.amazon.accesspointdxcore.modules.odin.model;

import com.amazon.accesspointdxcore.model.common.PackageStatus;
import com.amazon.accesspointdxcore.model.common.enums.PackagePurpose;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class Package implements Cloneable {
    private Boolean isStateUpdated;
    private Long lastUpdatedTimeStamp;
    private String packageId;
    private PackageStatus packageStatus;
    private Integer priority;
    private PackagePurpose purpose;
    private String scannableId;
    private String slotId;
    private SlotPreference slotPreference;
    private String unsuccessfulHandOffReason;

    public static class PackageBuilder {
        private Boolean isStateUpdated;
        private Long lastUpdatedTimeStamp;
        private String packageId;
        private PackageStatus packageStatus;
        private Integer priority;
        private PackagePurpose purpose;
        private String scannableId;
        private String slotId;
        private SlotPreference slotPreference;
        private String unsuccessfulHandOffReason;

        public Package build() {
            return new Package(this.scannableId, this.purpose, this.packageStatus, this.slotId, this.packageId, this.priority, this.slotPreference, this.unsuccessfulHandOffReason, this.isStateUpdated, this.lastUpdatedTimeStamp);
        }

        public PackageBuilder isStateUpdated(Boolean bool) {
            this.isStateUpdated = bool;
            return this;
        }

        public PackageBuilder lastUpdatedTimeStamp(Long l2) {
            this.lastUpdatedTimeStamp = l2;
            return this;
        }

        public PackageBuilder packageId(String str) {
            if (str == null) {
                throw new NullPointerException("packageId is marked non-null but is null");
            }
            this.packageId = str;
            return this;
        }

        public PackageBuilder packageStatus(PackageStatus packageStatus) {
            if (packageStatus == null) {
                throw new NullPointerException("packageStatus is marked non-null but is null");
            }
            this.packageStatus = packageStatus;
            return this;
        }

        public PackageBuilder priority(Integer num) {
            this.priority = num;
            return this;
        }

        public PackageBuilder purpose(PackagePurpose packagePurpose) {
            if (packagePurpose == null) {
                throw new NullPointerException("purpose is marked non-null but is null");
            }
            this.purpose = packagePurpose;
            return this;
        }

        public PackageBuilder scannableId(String str) {
            if (str == null) {
                throw new NullPointerException("scannableId is marked non-null but is null");
            }
            this.scannableId = str;
            return this;
        }

        public PackageBuilder slotId(String str) {
            this.slotId = str;
            return this;
        }

        public PackageBuilder slotPreference(SlotPreference slotPreference) {
            this.slotPreference = slotPreference;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Package.PackageBuilder(scannableId=");
            sb.append(this.scannableId);
            sb.append(", purpose=");
            sb.append(this.purpose);
            sb.append(", packageStatus=");
            sb.append(this.packageStatus);
            sb.append(", slotId=");
            sb.append(this.slotId);
            sb.append(", packageId=");
            sb.append(this.packageId);
            sb.append(", priority=");
            sb.append(this.priority);
            sb.append(", slotPreference=");
            sb.append(this.slotPreference);
            sb.append(", unsuccessfulHandOffReason=");
            sb.append(this.unsuccessfulHandOffReason);
            sb.append(", isStateUpdated=");
            sb.append(this.isStateUpdated);
            sb.append(", lastUpdatedTimeStamp=");
            return j$a$$ExternalSyntheticOutline0.m(sb, this.lastUpdatedTimeStamp, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public PackageBuilder unsuccessfulHandOffReason(String str) {
            this.unsuccessfulHandOffReason = str;
            return this;
        }
    }

    public Package(String str, PackagePurpose packagePurpose, PackageStatus packageStatus, String str2, String str3, Integer num, SlotPreference slotPreference, String str4, Boolean bool, Long l2) {
        if (str == null) {
            throw new NullPointerException("scannableId is marked non-null but is null");
        }
        if (packagePurpose == null) {
            throw new NullPointerException("purpose is marked non-null but is null");
        }
        if (packageStatus == null) {
            throw new NullPointerException("packageStatus is marked non-null but is null");
        }
        if (str3 == null) {
            throw new NullPointerException("packageId is marked non-null but is null");
        }
        this.scannableId = str;
        this.purpose = packagePurpose;
        this.packageStatus = packageStatus;
        this.slotId = str2;
        this.packageId = str3;
        this.priority = num;
        this.slotPreference = slotPreference;
        this.unsuccessfulHandOffReason = str4;
        this.isStateUpdated = bool;
        this.lastUpdatedTimeStamp = l2;
    }

    public static PackageBuilder builder() {
        return new PackageBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Package;
    }

    public Object clone() throws CloneNotSupportedException {
        return (Package) super.clone();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Package)) {
            return false;
        }
        Package r5 = (Package) obj;
        if (!r5.canEqual(this)) {
            return false;
        }
        Integer priority = getPriority();
        Integer priority2 = r5.getPriority();
        if (priority != null ? !priority.equals(priority2) : priority2 != null) {
            return false;
        }
        Boolean isStateUpdated = getIsStateUpdated();
        Boolean isStateUpdated2 = r5.getIsStateUpdated();
        if (isStateUpdated != null ? !isStateUpdated.equals(isStateUpdated2) : isStateUpdated2 != null) {
            return false;
        }
        Long lastUpdatedTimeStamp = getLastUpdatedTimeStamp();
        Long lastUpdatedTimeStamp2 = r5.getLastUpdatedTimeStamp();
        if (lastUpdatedTimeStamp != null ? !lastUpdatedTimeStamp.equals(lastUpdatedTimeStamp2) : lastUpdatedTimeStamp2 != null) {
            return false;
        }
        String scannableId = getScannableId();
        String scannableId2 = r5.getScannableId();
        if (scannableId != null ? !scannableId.equals(scannableId2) : scannableId2 != null) {
            return false;
        }
        PackagePurpose purpose = getPurpose();
        PackagePurpose purpose2 = r5.getPurpose();
        if (purpose != null ? !purpose.equals(purpose2) : purpose2 != null) {
            return false;
        }
        PackageStatus packageStatus = getPackageStatus();
        PackageStatus packageStatus2 = r5.getPackageStatus();
        if (packageStatus != null ? !packageStatus.equals(packageStatus2) : packageStatus2 != null) {
            return false;
        }
        String slotId = getSlotId();
        String slotId2 = r5.getSlotId();
        if (slotId != null ? !slotId.equals(slotId2) : slotId2 != null) {
            return false;
        }
        String packageId = getPackageId();
        String packageId2 = r5.getPackageId();
        if (packageId != null ? !packageId.equals(packageId2) : packageId2 != null) {
            return false;
        }
        SlotPreference slotPreference = getSlotPreference();
        SlotPreference slotPreference2 = r5.getSlotPreference();
        if (slotPreference != null ? !slotPreference.equals(slotPreference2) : slotPreference2 != null) {
            return false;
        }
        String unsuccessfulHandOffReason = getUnsuccessfulHandOffReason();
        String unsuccessfulHandOffReason2 = r5.getUnsuccessfulHandOffReason();
        return unsuccessfulHandOffReason != null ? unsuccessfulHandOffReason.equals(unsuccessfulHandOffReason2) : unsuccessfulHandOffReason2 == null;
    }

    public Boolean getIsStateUpdated() {
        return this.isStateUpdated;
    }

    public Long getLastUpdatedTimeStamp() {
        return this.lastUpdatedTimeStamp;
    }

    public String getPackageId() {
        return this.packageId;
    }

    public PackageStatus getPackageStatus() {
        return this.packageStatus;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public PackagePurpose getPurpose() {
        return this.purpose;
    }

    public String getScannableId() {
        return this.scannableId;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public SlotPreference getSlotPreference() {
        return this.slotPreference;
    }

    public String getUnsuccessfulHandOffReason() {
        return this.unsuccessfulHandOffReason;
    }

    public int hashCode() {
        Integer priority = getPriority();
        int iHashCode = priority == null ? 43 : priority.hashCode();
        Boolean isStateUpdated = getIsStateUpdated();
        int iHashCode2 = ((iHashCode + 59) * 59) + (isStateUpdated == null ? 43 : isStateUpdated.hashCode());
        Long lastUpdatedTimeStamp = getLastUpdatedTimeStamp();
        int iHashCode3 = (iHashCode2 * 59) + (lastUpdatedTimeStamp == null ? 43 : lastUpdatedTimeStamp.hashCode());
        String scannableId = getScannableId();
        int iHashCode4 = (iHashCode3 * 59) + (scannableId == null ? 43 : scannableId.hashCode());
        PackagePurpose purpose = getPurpose();
        int iHashCode5 = (iHashCode4 * 59) + (purpose == null ? 43 : purpose.hashCode());
        PackageStatus packageStatus = getPackageStatus();
        int iHashCode6 = (iHashCode5 * 59) + (packageStatus == null ? 43 : packageStatus.hashCode());
        String slotId = getSlotId();
        int iHashCode7 = (iHashCode6 * 59) + (slotId == null ? 43 : slotId.hashCode());
        String packageId = getPackageId();
        int iHashCode8 = (iHashCode7 * 59) + (packageId == null ? 43 : packageId.hashCode());
        SlotPreference slotPreference = getSlotPreference();
        int i2 = iHashCode8 * 59;
        int iHashCode9 = slotPreference == null ? 43 : slotPreference.hashCode();
        String unsuccessfulHandOffReason = getUnsuccessfulHandOffReason();
        return ((i2 + iHashCode9) * 59) + (unsuccessfulHandOffReason != null ? unsuccessfulHandOffReason.hashCode() : 43);
    }

    public void setIsStateUpdated(Boolean bool) {
        this.isStateUpdated = bool;
    }

    public void setLastUpdatedTimeStamp(Long l2) {
        this.lastUpdatedTimeStamp = l2;
    }

    public void setPackageStatus(PackageStatus packageStatus) {
        if (packageStatus == null) {
            throw new NullPointerException("packageStatus is marked non-null but is null");
        }
        this.packageStatus = packageStatus;
    }

    public void setSlotId(String str) {
        this.slotId = str;
    }

    public void setUnsuccessfulHandOffReason(String str) {
        this.unsuccessfulHandOffReason = str;
    }

    public String toString() {
        return "Package(scannableId=" + getScannableId() + ", purpose=" + getPurpose() + ", packageStatus=" + getPackageStatus() + ", slotId=" + getSlotId() + ", packageId=" + getPackageId() + ", priority=" + getPriority() + ", slotPreference=" + getSlotPreference() + ", unsuccessfulHandOffReason=" + getUnsuccessfulHandOffReason() + ", isStateUpdated=" + getIsStateUpdated() + ", lastUpdatedTimeStamp=" + getLastUpdatedTimeStamp() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
