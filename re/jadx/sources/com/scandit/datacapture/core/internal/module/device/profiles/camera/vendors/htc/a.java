package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.htc;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f5997f;

    static {
        a aVar = new a();
        f5995d = aVar;
        f5996e = "htc one x";
        f5997f = f.a(aVar.f5900a, true, 0.0f, false, false, 0, 122);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f5997f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f5996e;
    }
}
