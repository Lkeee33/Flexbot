package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.huawei;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f6001d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6002e = "(?:(?:ane-).+)|(?:hwv32)";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6003f = true;

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6002e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6003f;
    }
}
