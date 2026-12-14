package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

import com.scandit.datacapture.core.internal.module.source.NativeFocusStrategy;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3082f extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3082f f6144d = new C3082f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6145e = "SM-A528B";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6146f = true;

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final NativeFocusStrategy e() {
        return NativeFocusStrategy.AUTO;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6145e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean i() {
        return f6146f;
    }
}
