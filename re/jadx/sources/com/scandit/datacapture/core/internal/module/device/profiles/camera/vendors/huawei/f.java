package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.huawei;

/* JADX INFO: loaded from: classes19.dex */
public final class f extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f6012d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6013e = "(?:huawei )?(?:vns-l).+";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6014f = true;

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6013e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6014f;
    }
}
