package com.amazon.accesspointdxcore.modules.odin.packagemanager.dao;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class PackageEntity {

    @SerializedName("att")
    private final List<PackageAttributeEntity> attributes;

    @SerializedName("dim")
    private final Long dimensionId;

    @SerializedName("isup")
    private Boolean isStateUpdate;

    @SerializedName("lut")
    private Long lastUpdatedTimeStamp;

    @SerializedName("pid")
    private String packageId;

    @SerializedName("ps")
    private String packageState;

    @SerializedName("pss")
    private String packageSubstate;

    @SerializedName("pr")
    private Integer priority;

    @SerializedName("pp")
    private String purpose;

    @SerializedName("scid")
    private String scannableId;

    @SerializedName("sid")
    private String slotId;

    @SerializedName("uhor")
    private String unsuccessfulHandOffReason;

    public static class PackageEntityBuilder {
        private List<PackageAttributeEntity> attributes;
        private Long dimensionId;
        private Boolean isStateUpdate;
        private Long lastUpdatedTimeStamp;
        private String packageId;
        private String packageState;
        private String packageSubstate;
        private Integer priority;
        private String purpose;
        private String scannableId;
        private String slotId;
        private String unsuccessfulHandOffReason;

        public PackageEntityBuilder attributes(List<PackageAttributeEntity> list) {
            this.attributes = list;
            return this;
        }

        public PackageEntity build() {
            return new PackageEntity(this.scannableId, this.purpose, this.packageId, this.packageState, this.packageSubstate, this.priority, this.dimensionId, this.attributes, this.slotId, this.lastUpdatedTimeStamp, this.unsuccessfulHandOffReason, this.isStateUpdate);
        }

        public PackageEntityBuilder dimensionId(Long l2) {
            this.dimensionId = l2;
            return this;
        }

        public PackageEntityBuilder isStateUpdate(Boolean bool) {
            this.isStateUpdate = bool;
            return this;
        }

        public PackageEntityBuilder lastUpdatedTimeStamp(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("lastUpdatedTimeStamp is marked non-null but is null");
            }
            this.lastUpdatedTimeStamp = l2;
            return this;
        }

        public PackageEntityBuilder packageId(String str) {
            if (str == null) {
                throw new NullPointerException("packageId is marked non-null but is null");
            }
            this.packageId = str;
            return this;
        }

        public PackageEntityBuilder packageState(String str) {
            if (str == null) {
                throw new NullPointerException("packageState is marked non-null but is null");
            }
            this.packageState = str;
            return this;
        }

        public PackageEntityBuilder packageSubstate(String str) {
            if (str == null) {
                throw new NullPointerException("packageSubstate is marked non-null but is null");
            }
            this.packageSubstate = str;
            return this;
        }

        public PackageEntityBuilder priority(Integer num) {
            this.priority = num;
            return this;
        }

        public PackageEntityBuilder purpose(String str) {
            if (str == null) {
                throw new NullPointerException("purpose is marked non-null but is null");
            }
            this.purpose = str;
            return this;
        }

        public PackageEntityBuilder scannableId(String str) {
            if (str == null) {
                throw new NullPointerException("scannableId is marked non-null but is null");
            }
            this.scannableId = str;
            return this;
        }

        public PackageEntityBuilder slotId(String str) {
            this.slotId = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PackageEntity.PackageEntityBuilder(scannableId=");
            sb.append(this.scannableId);
            sb.append(", purpose=");
            sb.append(this.purpose);
            sb.append(", packageId=");
            sb.append(this.packageId);
            sb.append(", packageState=");
            sb.append(this.packageState);
            sb.append(", packageSubstate=");
            sb.append(this.packageSubstate);
            sb.append(", priority=");
            sb.append(this.priority);
            sb.append(", dimensionId=");
            sb.append(this.dimensionId);
            sb.append(", attributes=");
            sb.append(this.attributes);
            sb.append(", slotId=");
            sb.append(this.slotId);
            sb.append(", lastUpdatedTimeStamp=");
            sb.append(this.lastUpdatedTimeStamp);
            sb.append(", unsuccessfulHandOffReason=");
            sb.append(this.unsuccessfulHandOffReason);
            sb.append(", isStateUpdate=");
            return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, this.isStateUpdate, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public PackageEntityBuilder unsuccessfulHandOffReason(String str) {
            this.unsuccessfulHandOffReason = str;
            return this;
        }
    }

    public PackageEntity(String str, String str2, String str3, String str4, String str5, Integer num, Long l2, List<PackageAttributeEntity> list, String str6, Long l3, String str7, Boolean bool) {
        if (str == null) {
            throw new NullPointerException("scannableId is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("purpose is marked non-null but is null");
        }
        if (str3 == null) {
            throw new NullPointerException("packageId is marked non-null but is null");
        }
        if (str4 == null) {
            throw new NullPointerException("packageState is marked non-null but is null");
        }
        if (str5 == null) {
            throw new NullPointerException("packageSubstate is marked non-null but is null");
        }
        if (l3 == null) {
            throw new NullPointerException("lastUpdatedTimeStamp is marked non-null but is null");
        }
        this.scannableId = str;
        this.purpose = str2;
        this.packageId = str3;
        this.packageState = str4;
        this.packageSubstate = str5;
        this.priority = num;
        this.dimensionId = l2;
        this.attributes = list;
        this.slotId = str6;
        this.lastUpdatedTimeStamp = l3;
        this.unsuccessfulHandOffReason = str7;
        this.isStateUpdate = bool;
    }

    public static PackageEntityBuilder builder() {
        return new PackageEntityBuilder();
    }

    public List<PackageAttributeEntity> getAttributes() {
        return this.attributes;
    }

    public Long getDimensionId() {
        return this.dimensionId;
    }

    public Boolean getIsStateUpdate() {
        return this.isStateUpdate;
    }

    public Long getLastUpdatedTimeStamp() {
        return this.lastUpdatedTimeStamp;
    }

    public String getPackageId() {
        return this.packageId;
    }

    public String getPackageState() {
        return this.packageState;
    }

    public String getPackageSubstate() {
        return this.packageSubstate;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public String getPurpose() {
        return this.purpose;
    }

    public String getScannableId() {
        return this.scannableId;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public String getUnsuccessfulHandOffReason() {
        return this.unsuccessfulHandOffReason;
    }

    public String toString() {
        return "PackageEntity(scannableId=" + getScannableId() + ", purpose=" + getPurpose() + ", packageId=" + getPackageId() + ", packageState=" + getPackageState() + ", packageSubstate=" + getPackageSubstate() + ", priority=" + getPriority() + ", dimensionId=" + getDimensionId() + ", attributes=" + getAttributes() + ", slotId=" + getSlotId() + ", lastUpdatedTimeStamp=" + getLastUpdatedTimeStamp() + ", unsuccessfulHandOffReason=" + getUnsuccessfulHandOffReason() + ", isStateUpdate=" + getIsStateUpdate() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
