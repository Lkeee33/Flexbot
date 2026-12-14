package com.amazon.texmexconfig.models;

import com.amazon.mobile.attestation.AttestationMetricValue;

/* JADX INFO: loaded from: classes18.dex */
public enum ResponseTypes {
    UPDATE("update"),
    RESET(AttestationMetricValue.FLOW_RESET),
    SUCCESS("success"),
    ERROR("error"),
    EMPTY("empty");

    private String type;

    ResponseTypes(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    public boolean isEqualsIgnoreCase(String str) {
        return str.equalsIgnoreCase(getType());
    }
}
