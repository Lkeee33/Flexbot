package com.amazon.rabbit.android.data.ptrs.model;

/* JADX INFO: loaded from: classes3.dex */
public enum TransportRequestType {
    EXECUTION,
    PLACEHOLDER,
    UNKNOWN;

    public static TransportRequestType fromServiceModel(com.amazon.rabbit.itinerarycontract.tr.TransportRequestType transportRequestType) {
        return valueOf(transportRequestType.name());
    }

    public boolean isExecution() {
        return equals(EXECUTION);
    }

    public boolean isPlaceHolder() {
        return equals(PLACEHOLDER);
    }

    public boolean isUnknown() {
        return equals(UNKNOWN);
    }
}
