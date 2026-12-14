package com.amazon.weblab.mobile.settings;

import com.amazon.lastmile.incidentreport.models.Platform;

/* JADX INFO: loaded from: classes18.dex */
public enum MobileWeblabOS {
    ANDROID(Platform.ANDROID),
    FIRE_OS("FIRE-OS");

    private final String value;

    MobileWeblabOS(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
