package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.google;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f5963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f5965f;

    static {
        d dVar = new d();
        f5963d = dVar;
        f5964e = "nexus 4";
        f5965f = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(dVar.f5900a, false, 0.0f, true, false, 0, 111);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f5965f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f5964e;
    }
}
