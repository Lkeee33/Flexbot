package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.scandit;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f6208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f6210f;

    static {
        a aVar = new a();
        f6208d = aVar;
        f6209e = "scandit-default-continuous-custom_metering_disabled.*";
        f6210f = f.a(aVar.f5900a, false, 0.0f, true, false, 0, 109);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f6210f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6209e;
    }
}
