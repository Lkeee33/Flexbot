package com.amazon.camel.droid.discovery.model;

import com.amazon.camel.droid.blemanager.BLERemoteGattServer;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class LockerModuleInfo {
    private AdvertisementStatus advertisementStatus;
    private BLERemoteGattServer gattServer;
    private Integer id;
    private Long moduleId;
    private Integer protocolVersion;
    private ProvisioningStatus provisioningStatus;

    public static class LockerModuleInfoBuilder {
        private AdvertisementStatus advertisementStatus;
        private BLERemoteGattServer gattServer;
        private Integer id;
        private Long moduleId;
        private Integer protocolVersion;
        private ProvisioningStatus provisioningStatus;

        public LockerModuleInfoBuilder advertisementStatus(AdvertisementStatus advertisementStatus) {
            if (advertisementStatus == null) {
                throw new NullPointerException("advertisementStatus is marked non-null but is null");
            }
            this.advertisementStatus = advertisementStatus;
            return this;
        }

        public LockerModuleInfo build() {
            return new LockerModuleInfo(this.moduleId, this.id, this.provisioningStatus, this.advertisementStatus, this.protocolVersion, this.gattServer);
        }

        public LockerModuleInfoBuilder gattServer(BLERemoteGattServer bLERemoteGattServer) {
            if (bLERemoteGattServer == null) {
                throw new NullPointerException("gattServer is marked non-null but is null");
            }
            this.gattServer = bLERemoteGattServer;
            return this;
        }

        public LockerModuleInfoBuilder id(Integer num) {
            if (num == null) {
                throw new NullPointerException("id is marked non-null but is null");
            }
            this.id = num;
            return this;
        }

        public LockerModuleInfoBuilder moduleId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("moduleId is marked non-null but is null");
            }
            this.moduleId = l2;
            return this;
        }

        public LockerModuleInfoBuilder protocolVersion(Integer num) {
            if (num == null) {
                throw new NullPointerException("protocolVersion is marked non-null but is null");
            }
            this.protocolVersion = num;
            return this;
        }

        public LockerModuleInfoBuilder provisioningStatus(ProvisioningStatus provisioningStatus) {
            if (provisioningStatus == null) {
                throw new NullPointerException("provisioningStatus is marked non-null but is null");
            }
            this.provisioningStatus = provisioningStatus;
            return this;
        }

        public String toString() {
            return "LockerModuleInfo.LockerModuleInfoBuilder(moduleId=" + this.moduleId + ", id=" + this.id + ", provisioningStatus=" + this.provisioningStatus + ", advertisementStatus=" + this.advertisementStatus + ", protocolVersion=" + this.protocolVersion + ", gattServer=" + this.gattServer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public LockerModuleInfo(Long l2, Integer num, ProvisioningStatus provisioningStatus, AdvertisementStatus advertisementStatus, Integer num2, BLERemoteGattServer bLERemoteGattServer) {
        if (l2 == null) {
            throw new NullPointerException("moduleId is marked non-null but is null");
        }
        if (num == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        if (provisioningStatus == null) {
            throw new NullPointerException("provisioningStatus is marked non-null but is null");
        }
        if (advertisementStatus == null) {
            throw new NullPointerException("advertisementStatus is marked non-null but is null");
        }
        if (num2 == null) {
            throw new NullPointerException("protocolVersion is marked non-null but is null");
        }
        if (bLERemoteGattServer == null) {
            throw new NullPointerException("gattServer is marked non-null but is null");
        }
        this.moduleId = l2;
        this.id = num;
        this.provisioningStatus = provisioningStatus;
        this.advertisementStatus = advertisementStatus;
        this.protocolVersion = num2;
        this.gattServer = bLERemoteGattServer;
    }

    public static LockerModuleInfoBuilder builder() {
        return new LockerModuleInfoBuilder();
    }

    public AdvertisementStatus getAdvertisementStatus() {
        return this.advertisementStatus;
    }

    public BLERemoteGattServer getGattServer() {
        return this.gattServer;
    }

    public Integer getId() {
        return this.id;
    }

    public Long getModuleId() {
        return this.moduleId;
    }

    public Integer getProtocolVersion() {
        return this.protocolVersion;
    }

    public ProvisioningStatus getProvisioningStatus() {
        return this.provisioningStatus;
    }

    public String toString() {
        return "LockerModuleInfo(moduleId=" + getModuleId() + ", id=" + getId() + ", provisioningStatus=" + getProvisioningStatus() + ", advertisementStatus=" + getAdvertisementStatus() + ", protocolVersion=" + getProtocolVersion() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
