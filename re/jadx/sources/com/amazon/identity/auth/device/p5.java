package com.amazon.identity.auth.device;

import com.amazon.identity.kcpsdk.common.FIRSErrorType;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FIRSErrorType f2195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2196b;

    public p5(FIRSErrorType fIRSErrorType, String str) {
        this.f2195a = fIRSErrorType;
        this.f2196b = str;
    }

    public final String a() {
        return this.f2196b;
    }

    public final FIRSErrorType b() {
        return this.f2195a;
    }
}
