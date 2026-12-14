package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.sony;

import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f6224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f6226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f6227g;

    static {
        a aVar = new a();
        f6224d = aVar;
        f6225e = "501so|e6603|e6653|so-01h|sov32|e5803|e5823|so-02h|e6853|so-03h|e6833|e6883|e6633|e6683";
        f6226f = f.a(aVar.f5900a, false, 0.0f, false, false, 0, 121);
        f6227g = true;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f6226f;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6225e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final boolean h() {
        return f6227g;
    }
}
