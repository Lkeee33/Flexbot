package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.panasonic;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.e;
import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f6051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f6053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6054f;

    static {
        a aVar = new a();
        f6051c = aVar;
        f6052d = "fz-n1";
        f6053e = f.a(aVar.f5900a, false, 0.0f, false, false, 0, 125);
        f6054f = true;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f6053e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6052d;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6054f;
    }
}
