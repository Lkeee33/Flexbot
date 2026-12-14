package com.scandit.datacapture.core.internal.module.source;

import android.hardware.Camera;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c0 implements InterfaceC3154t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6641d;

    public c0(String cameraId, Camera.CameraInfo cameraInfo) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        this.f6638a = cameraId;
        this.f6639b = cameraInfo.canDisableShutterSound;
        this.f6640c = cameraInfo.facing;
        this.f6641d = cameraInfo.orientation;
    }
}
