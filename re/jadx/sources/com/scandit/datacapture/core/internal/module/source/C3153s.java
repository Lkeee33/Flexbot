package com.scandit.datacapture.core.internal.module.source;

import android.hardware.Camera;
import com.scandit.datacapture.core.internal.module.common.geometry.NativeAxis;
import com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameterKey;
import com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters;
import com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3153s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3155w f6741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3154t f6742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f6745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f6746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HandlerC3152q f6747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f6748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f6749i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6750j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s$$ExternalSyntheticLambda0 f6751k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.hardware.Camera$PreviewCallback, com.scandit.datacapture.core.internal.module.source.s$$ExternalSyntheticLambda0] */
    public C3153s(C3155w cameraWrapper, InterfaceC3154t cameraInfo, int i2, int i3, H frameDataCallback, n delegate) {
        Intrinsics.checkNotNullParameter(cameraWrapper, "cameraWrapper");
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        Intrinsics.checkNotNullParameter(frameDataCallback, "frameDataCallback");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f6741a = cameraWrapper;
        this.f6742b = cameraInfo;
        this.f6743c = i2;
        this.f6744d = i3;
        this.f6745e = frameDataCallback;
        this.f6746f = delegate;
        this.f6747g = new HandlerC3152q(this);
        this.f6748h = new K(3);
        this.f6749i = new r(this);
        this.f6750j = true;
        ?? r3 = new Camera.PreviewCallback() { // from class: com.scandit.datacapture.core.internal.module.source.s$$ExternalSyntheticLambda0
            @Override // android.hardware.Camera.PreviewCallback
            public final void onPreviewFrame(byte[] bArr, Camera camera) {
                C3153s.a(this.f$0, bArr, camera);
            }
        };
        this.f6751k = r3;
        Camera camera = cameraWrapper.f6752a;
        if (camera != 0) {
            camera.setPreviewCallbackWithBuffer(r3);
        }
        for (int i4 = 0; i4 < 3; i4++) {
            a(new byte[((this.f6743c * this.f6744d) * 12) / 8]);
        }
    }

    public static final void a(C3153s this$0, byte[] bArr, Camera camera) {
        long j2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bArr == null) {
            return;
        }
        this$0.getClass();
        n nVar = this$0.f6746f;
        NativeCameraFrameData nativeCameraFrameData = null;
        if (bArr.length == ((this$0.f6743c * this$0.f6744d) * 12) / 8) {
            K k2 = this$0.f6748h;
            NativeCameraFrameData nativeCameraFrameData2 = !k2.f6419b.isEmpty() ? (NativeCameraFrameData) k2.f6419b.pop() : null;
            if (nativeCameraFrameData2 != null) {
                NativeCameraCaptureParameters captureParameters = nativeCameraFrameData2.getCaptureParameters();
                if (captureParameters != null) {
                    Intrinsics.checkNotNull(captureParameters);
                    captureParameters.clear();
                } else {
                    captureParameters = NativeCameraCaptureParameters.create();
                }
                NativeCameraCaptureParameters nativeCameraCaptureParameters = captureParameters;
                int i2 = this$0.f6743c;
                int i3 = this$0.f6744d;
                r rVar = this$0.f6749i;
                int cameraToNativeDeviceOrientation = nVar.getCameraToNativeDeviceOrientation();
                NativeAxis nativeAxis = nVar.shouldMirrorAroundYAxis() ? NativeAxis.Y : NativeAxis.NONE;
                Intrinsics.checkNotNull(nativeCameraCaptureParameters);
                InterfaceC3154t cameraInfo = this$0.f6742b;
                Intrinsics.checkNotNullParameter(nativeCameraCaptureParameters, "<this>");
                Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
                NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey = NativeCameraCaptureParameterKey.POSITION;
                int i4 = ((c0) cameraInfo).f6640c;
                if (i4 != 0) {
                    j2 = i4 != 1 ? -1L : 2L;
                } else {
                    j2 = 1;
                }
                nativeCameraCaptureParameters.insertInt64(nativeCameraCaptureParameterKey, j2);
                nativeCameraFrameData2.update(i2, i3, bArr, rVar, cameraToNativeDeviceOrientation, nativeAxis, nativeCameraCaptureParameters, null);
                nativeCameraFrameData = nativeCameraFrameData2;
            }
        }
        if (nativeCameraFrameData != null) {
            nativeCameraFrameData.retain();
            try {
                if (this$0.f6750j) {
                    this$0.f6745e.invoke(nativeCameraFrameData);
                }
            } finally {
                nativeCameraFrameData.release();
            }
        }
    }

    public final void a(byte[] bArr) {
        Camera camera;
        if (bArr.length != ((this.f6743c * this.f6744d) * 12) / 8 || (camera = this.f6741a.f6752a) == null) {
            return;
        }
        camera.addCallbackBuffer(bArr);
    }
}
