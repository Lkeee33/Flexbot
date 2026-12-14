package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.kyocera;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f6026d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6027e = "(?:kyocera-)?(?:e6820|e6810)";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6028f = true;

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6027e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6028f;
    }
}
