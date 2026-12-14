package com.amazon.camel.droid.discovery.model;

/* JADX INFO: loaded from: classes23.dex */
public enum ProvisioningStatus {
    UNPROVISIONED(0),
    PROVISIONED(1),
    UNKNOWN(2);

    private Integer value;

    ProvisioningStatus(Integer num) {
        this.value = num;
    }

    public static ProvisioningStatus get(Integer num) {
        for (ProvisioningStatus provisioningStatus : values()) {
            if (provisioningStatus.getValue().equals(num)) {
                return provisioningStatus;
            }
        }
        return UNKNOWN;
    }

    public Integer getValue() {
        return this.value;
    }
}
