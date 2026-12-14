package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

import android.hardware.Camera;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class U extends com.scandit.datacapture.core.internal.module.device.profiles.camera.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U f6106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6108e;

    static {
        U u2 = new U();
        f6106c = u2;
        f6107d = "sm-t320.*";
        f6108e = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(u2.f5900a, false, -1.0f, false, false, 0, 115);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6108e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final void a(Camera.Parameters camParams) {
        Intrinsics.checkNotNullParameter(camParams, "camParams");
        camParams.set("sharpness", 0);
        camParams.set("mce", "disable");
        camParams.set("contrast", 0);
        com.scandit.datacapture.core.internal.module.device.profiles.camera.e.a(camParams, Math.max(f6108e.f5905d, -1.0f));
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6107d;
    }
}
