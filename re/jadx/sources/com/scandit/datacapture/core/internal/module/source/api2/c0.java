package com.scandit.datacapture.core.internal.module.source.api2;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraDevice f6506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CameraCaptureSession f6507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Surface f6508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageReader f6509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B0 f6510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f6511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CaptureRequest f6512g;

    public c0(CameraDevice cameraDevice, CameraCaptureSession androidSession, Surface previewSurface, ImageReader yuvImageReader, B0 imageAvailableListener, Handler handler, CaptureRequest cleanupRequest) {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(androidSession, "androidSession");
        Intrinsics.checkNotNullParameter(previewSurface, "previewSurface");
        Intrinsics.checkNotNullParameter(yuvImageReader, "yuvImageReader");
        Intrinsics.checkNotNullParameter(imageAvailableListener, "imageAvailableListener");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(cleanupRequest, "cleanupRequest");
        this.f6506a = cameraDevice;
        this.f6507b = androidSession;
        this.f6508c = previewSurface;
        this.f6509d = yuvImageReader;
        this.f6510e = imageAvailableListener;
        this.f6511f = handler;
        this.f6512g = cleanupRequest;
    }

    public final boolean a() {
        CameraCaptureSession cameraCaptureSession = this.f6507b;
        try {
            cameraCaptureSession.abortCaptures();
            cameraCaptureSession.capture(this.f6512g, new C3120b0(), this.f6511f);
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException | SecurityException unused) {
            return false;
        }
    }

    public final boolean a(l0 requestSettings) {
        C3122d callback = C3122d.f6513a;
        Intrinsics.checkNotNullParameter(requestSettings, "requestSettings");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            CameraDevice cameraDevice = this.f6506a;
            Surface surface = this.f6508c;
            Surface surface2 = this.f6509d.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface2, "getSurface(...)");
            this.f6507b.capture(requestSettings.a(D.a(cameraDevice, surface, surface2)), new G(callback), this.f6511f);
            return true;
        } catch (CameraAccessException e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            e2.printStackTrace();
            return false;
        } catch (IllegalArgumentException e3) {
            Intrinsics.checkNotNullParameter(e3, "e");
            e3.printStackTrace();
            return false;
        } catch (IllegalStateException e4) {
            Intrinsics.checkNotNullParameter(e4, "e");
            e4.printStackTrace();
            return false;
        } catch (SecurityException e5) {
            Intrinsics.checkNotNullParameter(e5, "e");
            e5.printStackTrace();
            return false;
        }
    }

    public final boolean a(l0 requestSettings, C3121c callback) {
        Intrinsics.checkNotNullParameter(requestSettings, "requestSettings");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            CameraDevice cameraDevice = this.f6506a;
            Surface surface = this.f6508c;
            Surface surface2 = this.f6509d.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface2, "getSurface(...)");
            this.f6507b.setRepeatingRequest(requestSettings.a(D.a(cameraDevice, surface, surface2)), new G(callback), this.f6511f);
            return true;
        } catch (CameraAccessException e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            e2.printStackTrace();
            return false;
        } catch (IllegalArgumentException e3) {
            Intrinsics.checkNotNullParameter(e3, "e");
            e3.printStackTrace();
            return false;
        } catch (IllegalStateException e4) {
            Intrinsics.checkNotNullParameter(e4, "e");
            e4.printStackTrace();
            return false;
        } catch (SecurityException e5) {
            Intrinsics.checkNotNullParameter(e5, "e");
            e5.printStackTrace();
            return false;
        }
    }

    public final void b() {
        CameraCaptureSession cameraCaptureSession = this.f6507b;
        try {
            cameraCaptureSession.abortCaptures();
            cameraCaptureSession.close();
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException | SecurityException unused) {
        }
        this.f6509d.getSurface().release();
    }
}
