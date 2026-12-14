package com.amazon.identity.auth.device;

import com.amazon.identity.kcpsdk.auth.RegisterDeviceErrorType;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RegisterDeviceErrorType f2320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2321b;

    public ra(RegisterDeviceErrorType registerDeviceErrorType, String str) {
        this.f2320a = registerDeviceErrorType;
        this.f2321b = str;
    }

    public final String a() {
        return this.f2321b;
    }

    public final RegisterDeviceErrorType b() {
        return this.f2320a;
    }
}
