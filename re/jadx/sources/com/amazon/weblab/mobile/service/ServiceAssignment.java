package com.amazon.weblab.mobile.service;

/* JADX INFO: loaded from: classes18.dex */
final class ServiceAssignment {
    private String mAllocationVersion;
    private boolean mMayTrigger;
    private String mTreatment;
    private String mWeblabName;

    public ServiceAssignment(String str, String str2, String str3, boolean z2) {
        this.mWeblabName = str;
        this.mTreatment = str2;
        this.mAllocationVersion = str3;
        this.mMayTrigger = z2;
    }

    public boolean getMayTrigger() {
        return this.mMayTrigger;
    }

    public String getTreatment() {
        return this.mTreatment;
    }

    public String getVersion() {
        return this.mAllocationVersion;
    }

    public String getWeblabName() {
        return this.mWeblabName;
    }
}
