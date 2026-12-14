package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

import com.scandit.datacapture.core.internal.module.source.NativeFocusStrategy;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3081e extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3081e f6141d = new C3081e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6142e = "sm-a525f(/ds)?|sm-a525m(/ds)?|sm-a526b(/ds)?|sm-a5260|sm-a526w|sm-a526u1?";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6143f = true;

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final NativeFocusStrategy e() {
        return NativeFocusStrategy.AUTO;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6142e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean g() {
        return true;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean i() {
        return f6143f;
    }
}
