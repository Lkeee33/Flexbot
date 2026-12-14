package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

/* JADX INFO: loaded from: classes19.dex */
public final class I extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I f6077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f6080g;

    static {
        I i2 = new I();
        f6077d = i2;
        f6078e = "gt-i9500|gt-i9502|gt-i9505|sc-04e|sch-i545|sch-i959|sch-r970|sgh-i337|sgh-m919|shv-e300k|shv-e300s|sph-l720";
        f6079f = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(i2.f5900a, false, -1.0f, false, false, 0, 119);
        f6080g = true;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6079f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6078e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6080g;
    }
}
