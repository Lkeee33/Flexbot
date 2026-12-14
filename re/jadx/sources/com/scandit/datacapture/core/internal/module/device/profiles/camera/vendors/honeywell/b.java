package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.honeywell;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f5991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f5993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f5994g;

    static {
        b bVar = new b();
        f5991d = bVar;
        f5992e = "ct60";
        f5993f = f.a(bVar.f5900a, false, 0.0f, false, true, 0, 95);
        f5994g = true;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f5993f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f5992e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f5994g;
    }
}
