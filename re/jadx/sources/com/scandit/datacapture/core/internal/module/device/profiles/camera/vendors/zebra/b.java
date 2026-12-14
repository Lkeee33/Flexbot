package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.zebra;

import com.scandit.datacapture.core.internal.module.source.NativeFocusStrategy;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f6237d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6238e = "TC52.*";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6239f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f6240g = true;

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final NativeFocusStrategy e() {
        return NativeFocusStrategy.FORCE_RETRIGGER;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6238e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6240g;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean i() {
        return f6239f;
    }
}
