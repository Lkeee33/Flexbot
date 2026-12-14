package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

import com.scandit.datacapture.core.internal.module.source.NativeFocusStrategy;

/* JADX INFO: loaded from: classes19.dex */
public final class W extends com.scandit.datacapture.core.internal.module.device.profiles.camera.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final W f6111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6113e;

    static {
        W w2 = new W();
        f6111c = w2;
        f6112d = "sm-g736u|sm-g736u1|sm-g736b";
        f6113e = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(w2.f5900a, false, 0.0f, false, false, 1, 63);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6113e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final NativeFocusStrategy e() {
        return NativeFocusStrategy.CONTINUOUS_UNTIL_NO_SCAN;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6112d;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean i() {
        return true;
    }
}
