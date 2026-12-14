package com.amazon.rabbit.android.shared.view;

import android.content.Context;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.amazon.rabbit.android.log.RLog;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {
    private static final String TAG = "CameraPreview";
    private Camera mCamera;
    private SurfaceHolder mHolder;
    private boolean safeToTakePicture;

    public CameraPreview(Context context, Camera camera) {
        super(context);
        this.safeToTakePicture = false;
        this.mCamera = camera;
        SurfaceHolder holder = getHolder();
        this.mHolder = holder;
        holder.addCallback(this);
    }

    public boolean isSafeToTakePicture() {
        return this.safeToTakePicture;
    }

    public void setSafeToTakePicture(boolean z2) {
        this.safeToTakePicture = z2;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        try {
            this.mCamera.setPreviewDisplay(this.mHolder);
            this.safeToTakePicture = true;
        } catch (IOException e2) {
            RLog.e(TAG, "Error starting camera preview.", e2);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }
}
