package com.amazon.weblab.mobile.service;

/* JADX INFO: loaded from: classes18.dex */
public enum MobileWeblabDomain {
    PROD("production"),
    PILOT("pilot"),
    DEVELOPMENT("development");

    String domainValue;

    MobileWeblabDomain(String str) {
        this.domainValue = str;
    }

    public String getDomainValue() {
        return this.domainValue;
    }
}
