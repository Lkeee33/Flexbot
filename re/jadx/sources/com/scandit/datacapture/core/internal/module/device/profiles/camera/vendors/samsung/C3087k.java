package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3087k extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3087k f6160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f6161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6162g;

    static {
        C3087k c3087k = new C3087k();
        f6160e = c3087k;
        f6161f = "(sm-a530|sm-a730).*";
        f6162g = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(c3087k.f5911d, false, 0.0f, false, false, 0, 125);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b, com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6162g;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6161f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean g() {
        return true;
    }
}
