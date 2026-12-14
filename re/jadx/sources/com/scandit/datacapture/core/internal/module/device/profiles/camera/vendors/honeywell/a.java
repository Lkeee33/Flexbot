package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.honeywell;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f5990f;

    static {
        a aVar = new a();
        f5988d = aVar;
        f5989e = "ct40";
        f5990f = f.a(aVar.f5900a, false, 0.0f, false, true, 0, 95);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f5990f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f5989e;
    }
}
