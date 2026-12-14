package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.huawei;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6000f;

    static {
        a aVar = new a();
        f5998d = aVar;
        f5999e = "mha-l29|mha-l09|mha-al00|mha-tl00";
        f6000f = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(aVar.f5900a, false, 0.0f, true, false, 0, 111);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6000f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f5999e;
    }
}
