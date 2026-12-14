package com.google.zxing.client.android.camera;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;

/* JADX INFO: loaded from: classes15.dex */
public final class PreviewCallback implements Camera.PreviewCallback {
    private static final String TAG = "PreviewCallback";
    public final CameraConfigurationManager configManager;
    public Handler previewHandler;
    public int previewMessage;

    public PreviewCallback(CameraConfigurationManager cameraConfigurationManager) {
        this.configManager = cameraConfigurationManager;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        Point point = this.configManager.cameraResolution;
        Handler handler = this.previewHandler;
        if (point == null || handler == null) {
            return;
        }
        handler.obtainMessage(this.previewMessage, point.x, point.y, bArr).sendToTarget();
        this.previewHandler = null;
    }
}
