package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

/* JADX INFO: loaded from: classes19.dex */
public final class A extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final A f6055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f6056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6057g;

    static {
        A a2 = new A();
        f6055e = a2;
        f6056f = "sm-n950.*";
        f6057g = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(a2.f5911d, false, 0.0f, false, false, 0, 125);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b, com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6057g;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.b, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6056f;
    }
}
