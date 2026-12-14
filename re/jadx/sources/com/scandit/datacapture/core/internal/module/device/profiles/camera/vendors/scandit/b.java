package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.scandit;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f6211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f6213f;

    static {
        b bVar = new b();
        f6211d = bVar;
        f6212e = "scandit-default-continuous.*";
        f6213f = f.a(bVar.f5900a, false, 0.0f, false, false, 0, 125);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f6213f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6212e;
    }
}
