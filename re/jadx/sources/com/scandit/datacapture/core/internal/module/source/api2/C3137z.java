package com.scandit.datacapture.core.internal.module.source.api2;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.view.Surface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.api2.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3137z {
    public static CaptureRequest a(CameraDevice cameraDevice, Surface surface) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
        builderCreateCaptureRequest.addTarget(surface);
        builderCreateCaptureRequest.set(CaptureRequest.FLASH_MODE, 0);
        CaptureRequest captureRequestBuild = builderCreateCaptureRequest.build();
        Intrinsics.checkNotNullExpressionValue(captureRequestBuild, "build(...)");
        return captureRequestBuild;
    }

    public static final ImageReader a(h0 h0Var) {
        ImageReader imageReaderNewInstance = ImageReader.newInstance(h0Var.f6530a, h0Var.f6531b, 35, 2);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
        return imageReaderNewInstance;
    }
}
