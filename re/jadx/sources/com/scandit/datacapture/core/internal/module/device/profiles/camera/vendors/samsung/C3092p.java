package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3092p extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3092p f6175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6177f;

    static {
        C3092p c3092p = new C3092p();
        f6175d = c3092p;
        f6176e = "sm-g355.*";
        f6177f = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(c3092p.f5900a, true, 0.0f, false, false, 0, 120);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6177f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6176e;
    }
}
