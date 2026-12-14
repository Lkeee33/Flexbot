package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

/* JADX INFO: loaded from: classes19.dex */
public final class K extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K f6084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6086f;

    static {
        K k2 = new K();
        f6084d = k2;
        f6085e = "sm-g920.*|scv31|404sc|sm-g890a";
        f6086f = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(k2.f5900a, false, -1.0f, false, false, 0, 119);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6086f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6085e;
    }
}
