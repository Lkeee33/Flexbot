package com.budiyev.android.codescanner;

import android.hardware.Camera;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes26.dex */
public final class DecoderWrapper {
    public final boolean mAutoFocusSupported;
    public final Camera mCamera;
    public final Decoder mDecoder;
    public final int mDisplayOrientation;
    public final boolean mFlashSupported;
    public final Point mImageSize;
    public final Point mPreviewSize;
    public final boolean mReverseHorizontal;
    public final Point mViewSize;

    public DecoderWrapper(@NonNull Camera camera, @NonNull Camera.CameraInfo cameraInfo, @NonNull Decoder decoder, @NonNull Point point, @NonNull Point point2, @NonNull Point point3, int i2, boolean z2, boolean z3) {
        this.mCamera = camera;
        this.mDecoder = decoder;
        this.mImageSize = point;
        this.mPreviewSize = point2;
        this.mViewSize = point3;
        this.mDisplayOrientation = i2;
        this.mReverseHorizontal = cameraInfo.facing == 1;
        this.mAutoFocusSupported = z2;
        this.mFlashSupported = z3;
    }
}
