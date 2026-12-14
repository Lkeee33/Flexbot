package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

/* JADX INFO: loaded from: classes19.dex */
public final class P extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final P f6096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f6097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6098g;

    static {
        P p2 = new P();
        f6096e = p2;
        f6097f = "sm-g955.*";
        f6098g = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(p2.f5911d, false, 0.0f, true, false, 0, 111);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b, com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6098g;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6097f;
    }
}
