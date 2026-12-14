package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.motorola;

import android.hardware.Camera;
import com.scandit.datacapture.core.internal.module.device.profiles.camera.e;
import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f6035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f6037e;

    static {
        a aVar = new a();
        f6035c = aVar;
        f6036d = "moto g \\(4\\)|motog3";
        f6037e = f.a(aVar.f5900a, false, 0.0f, false, false, 0, 125);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f6037e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final void a(Camera.Parameters camParams) {
        Intrinsics.checkNotNullParameter(camParams, "camParams");
        camParams.set("sharpness", WebrtcBuildVersion.maint_version);
        e.a(camParams, Math.max(f6037e.f5905d, -1.0f));
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6036d;
    }
}
