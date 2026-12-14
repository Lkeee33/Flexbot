package com.amazon.accesspointdx.lockerinteraction.model.checkout;

import com.amazon.accesspointdx.lockerinteraction.model.common.Package;
import com.amazon.accesspointdx.lockerinteraction.model.common.PackagePurpose;
import com.amazon.accesspointdx.lockerinteraction.model.common.PackageReference;
import com.amazon.accesspointdx.lockerinteraction.model.common.PackageState;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class CheckOutPackage extends Package {

    @SerializedName("isup")
    private Boolean isStateUpdated;

    @SerializedName("lu")
    private Long lastUpdatedTimestamp;

    @SerializedName("udar")
    private String unsuccessfulDeliveryAttemptReason;

    @SerializedName("upar")
    private String unsuccessfulPickupAttemptReason;

    public static class CheckOutPackageBuilder {
        private String id;
        private Boolean isStateUpdated;
        private Long lastUpdatedTimestamp;
        private PackagePurpose purpose;
        private List<PackageReference> references;
        private String slotId;
        private PackageState state;
        private String substate;
        private String unsuccessfulDeliveryAttemptReason;
        private String unsuccessfulPickupAttemptReason;

        public CheckOutPackage build() {
            return new CheckOutPackage(this.id, this.purpose, this.state, this.substate, this.references, this.slotId, this.unsuccessfulDeliveryAttemptReason, this.unsuccessfulPickupAttemptReason, this.lastUpdatedTimestamp, this.isStateUpdated);
        }

        public CheckOutPackageBuilder id(String str) {
            this.id = str;
            return this;
        }

        public CheckOutPackageBuilder isStateUpdated(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("isStateUpdated is marked non-null but is null");
            }
            this.isStateUpdated = bool;
            return this;
        }

        public CheckOutPackageBuilder lastUpdatedTimestamp(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("lastUpdatedTimestamp is marked non-null but is null");
            }
            this.lastUpdatedTimestamp = l2;
            return this;
        }

        public CheckOutPackageBuilder purpose(PackagePurpose packagePurpose) {
            this.purpose = packagePurpose;
            return this;
        }

        public CheckOutPackageBuilder references(List<PackageReference> list) {
            this.references = list;
            return this;
        }

        public CheckOutPackageBuilder slotId(String str) {
            this.slotId = str;
            return this;
        }

        public CheckOutPackageBuilder state(PackageState packageState) {
            this.state = packageState;
            return this;
        }

        public CheckOutPackageBuilder substate(String str) {
            this.substate = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CheckOutPackage.CheckOutPackageBuilder(id=");
            sb.append(this.id);
            sb.append(", purpose=");
            sb.append(this.purpose);
            sb.append(", state=");
            sb.append(this.state);
            sb.append(", substate=");
            sb.append(this.substate);
            sb.append(", references=");
            sb.append(this.references);
            sb.append(", slotId=");
            sb.append(this.slotId);
            sb.append(", unsuccessfulDeliveryAttemptReason=");
            sb.append(this.unsuccessfulDeliveryAttemptReason);
            sb.append(", unsuccessfulPickupAttemptReason=");
            sb.append(this.unsuccessfulPickupAttemptReason);
            sb.append(", lastUpdatedTimestamp=");
            sb.append(this.lastUpdatedTimestamp);
            sb.append(", isStateUpdated=");
            return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, this.isStateUpdated, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public CheckOutPackageBuilder unsuccessfulDeliveryAttemptReason(String str) {
            this.unsuccessfulDeliveryAttemptReason = str;
            return this;
        }

        public CheckOutPackageBuilder unsuccessfulPickupAttemptReason(String str) {
            this.unsuccessfulPickupAttemptReason = str;
            return this;
        }
    }

    public CheckOutPackage(String str, PackagePurpose packagePurpose, PackageState packageState, String str2, List<PackageReference> list, String str3, String str4, String str5, Long l2, Boolean bool) {
        super(str, packagePurpose, packageState, str2, list, str3);
        if (l2 == null) {
            throw new NullPointerException("lastUpdatedTimestamp is marked non-null but is null");
        }
        if (bool == null) {
            throw new NullPointerException("isStateUpdated is marked non-null but is null");
        }
        this.unsuccessfulDeliveryAttemptReason = str4;
        this.unsuccessfulPickupAttemptReason = str5;
        this.lastUpdatedTimestamp = l2;
        this.isStateUpdated = bool;
    }

    public static CheckOutPackageBuilder builder() {
        return new CheckOutPackageBuilder();
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Package
    public boolean canEqual(Object obj) {
        return obj instanceof CheckOutPackage;
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Package
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckOutPackage)) {
            return false;
        }
        CheckOutPackage checkOutPackage = (CheckOutPackage) obj;
        if (!checkOutPackage.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        Long lastUpdatedTimestamp = getLastUpdatedTimestamp();
        Long lastUpdatedTimestamp2 = checkOutPackage.getLastUpdatedTimestamp();
        if (lastUpdatedTimestamp != null ? !lastUpdatedTimestamp.equals(lastUpdatedTimestamp2) : lastUpdatedTimestamp2 != null) {
            return false;
        }
        Boolean isStateUpdated = getIsStateUpdated();
        Boolean isStateUpdated2 = checkOutPackage.getIsStateUpdated();
        if (isStateUpdated != null ? !isStateUpdated.equals(isStateUpdated2) : isStateUpdated2 != null) {
            return false;
        }
        String unsuccessfulDeliveryAttemptReason = getUnsuccessfulDeliveryAttemptReason();
        String unsuccessfulDeliveryAttemptReason2 = checkOutPackage.getUnsuccessfulDeliveryAttemptReason();
        if (unsuccessfulDeliveryAttemptReason != null ? !unsuccessfulDeliveryAttemptReason.equals(unsuccessfulDeliveryAttemptReason2) : unsuccessfulDeliveryAttemptReason2 != null) {
            return false;
        }
        String unsuccessfulPickupAttemptReason = getUnsuccessfulPickupAttemptReason();
        String unsuccessfulPickupAttemptReason2 = checkOutPackage.getUnsuccessfulPickupAttemptReason();
        return unsuccessfulPickupAttemptReason != null ? unsuccessfulPickupAttemptReason.equals(unsuccessfulPickupAttemptReason2) : unsuccessfulPickupAttemptReason2 == null;
    }

    public Boolean getIsStateUpdated() {
        return this.isStateUpdated;
    }

    public Long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getUnsuccessfulDeliveryAttemptReason() {
        return this.unsuccessfulDeliveryAttemptReason;
    }

    public String getUnsuccessfulPickupAttemptReason() {
        return this.unsuccessfulPickupAttemptReason;
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Package
    public int hashCode() {
        int iHashCode = super.hashCode();
        Long lastUpdatedTimestamp = getLastUpdatedTimestamp();
        int iHashCode2 = (iHashCode * 59) + (lastUpdatedTimestamp == null ? 43 : lastUpdatedTimestamp.hashCode());
        Boolean isStateUpdated = getIsStateUpdated();
        int iHashCode3 = (iHashCode2 * 59) + (isStateUpdated == null ? 43 : isStateUpdated.hashCode());
        String unsuccessfulDeliveryAttemptReason = getUnsuccessfulDeliveryAttemptReason();
        int i2 = iHashCode3 * 59;
        int iHashCode4 = unsuccessfulDeliveryAttemptReason == null ? 43 : unsuccessfulDeliveryAttemptReason.hashCode();
        String unsuccessfulPickupAttemptReason = getUnsuccessfulPickupAttemptReason();
        return ((i2 + iHashCode4) * 59) + (unsuccessfulPickupAttemptReason != null ? unsuccessfulPickupAttemptReason.hashCode() : 43);
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Package
    public String toString() {
        return "CheckOutPackage(super=" + super.toString() + ", unsuccessfulDeliveryAttemptReason=" + getUnsuccessfulDeliveryAttemptReason() + ", unsuccessfulPickupAttemptReason=" + getUnsuccessfulPickupAttemptReason() + ", lastUpdatedTimestamp=" + getLastUpdatedTimestamp() + ", isStateUpdated=" + getIsStateUpdated() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
