package com.google.zxing.client.android.camera.open;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: loaded from: classes15.dex */
public final class OpenCameraInterface {
    private static final String TAG = "com.google.zxing.client.android.camera.open.OpenCameraInterface";

    private OpenCameraInterface() {
    }

    public static Camera open() {
        return open(-1);
    }

    public static Camera open(int i2) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w(TAG, "No cameras!");
            return null;
        }
        boolean z2 = i2 >= 0;
        if (!z2) {
            i2 = 0;
            while (i2 < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i2, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i2++;
            }
        }
        if (i2 < numberOfCameras) {
            Log.i(TAG, "Opening camera #" + i2);
            return Camera.open(i2);
        }
        if (!z2) {
            Log.i(TAG, "No camera facing back; returning camera #0");
            return Camera.open(0);
        }
        Log.w(TAG, "Requested camera does not exist: " + i2);
        return null;
    }
}
