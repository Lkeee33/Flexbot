package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.sonim;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class c extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f6220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f6222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f6223g;

    static {
        c cVar = new c();
        f6220d = cVar;
        f6221e = "xp8800";
        f6222f = f.a(cVar.f5900a, false, 0.0f, false, true, 0, 95);
        f6223g = true;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f6222f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6221e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6223g;
    }
}
