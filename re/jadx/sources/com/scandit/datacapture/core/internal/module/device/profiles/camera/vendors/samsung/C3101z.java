package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3101z extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3101z f6204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f6207g;

    static {
        C3101z c3101z = new C3101z();
        f6204d = c3101z;
        f6205e = "sm-n920.*";
        f6206f = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(c3101z.f5900a, false, 0.0f, true, false, 0, 111);
        f6207g = true;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6206f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6205e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6207g;
    }
}
