package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

import com.scandit.datacapture.core.internal.module.source.NativeCameraApi;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3089m extends com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3089m f6166d = new C3089m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6167e = "sm-t575.*";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final NativeCameraApi f6168f = NativeCameraApi.CAMERA2;

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.standard.a, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6167e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final NativeCameraApi j() {
        return f6168f;
    }
}
