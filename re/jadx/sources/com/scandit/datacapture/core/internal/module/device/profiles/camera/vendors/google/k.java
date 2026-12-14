package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.google;

import com.scandit.datacapture.core.internal.module.source.NativeFocusStrategy;

/* JADX INFO: loaded from: classes19.dex */
public final class k extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f5982d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5983e = "Pixel 8 Pro";

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final NativeFocusStrategy e() {
        return NativeFocusStrategy.FORCE_CONTINUOUS;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f5983e;
    }
}
