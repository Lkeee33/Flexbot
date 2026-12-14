package com.amazon.identity.auth.device.api;

import com.amazon.fireos.sdk.annotations.FireOsSdk;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class AccountChangeEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1128b;

    public AccountChangeEvent(String str, String str2) {
        this.f1127a = str;
        this.f1128b = str2;
    }

    @FireOsSdk
    public String getCurrentAccount() {
        return this.f1128b;
    }

    @FireOsSdk
    public String getPreviousAccount() {
        return this.f1127a;
    }
}
