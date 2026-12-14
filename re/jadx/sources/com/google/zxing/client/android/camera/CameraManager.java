package com.google.zxing.client.android.camera;

import android.app.Application;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.SurfaceHolder;
import com.google.zxing.client.android.CaptureFragment;
import com.google.zxing.client.android.DecodeHandler;
import com.google.zxing.client.android.camera.open.OpenCameraInterface;
import java.io.IOException;

/* JADX INFO: loaded from: classes15.dex */
public final class CameraManager {
    private static final float FRAME_PADDING_X = 20.0f;
    private static final float FRAME_PADDING_Y = 27.0f;
    protected static final String TAG = "CameraManager";
    public AutoFocusManager autoFocusManager;
    public Camera camera;
    public final CaptureFragment captureFragment;
    public final CameraConfigurationManager configManager;
    public final Context context;
    public Rect framingRect;
    public Rect framingRectInPreview;
    public boolean initialized;
    public byte[] previewBuffer;
    public final PreviewCallback previewCallback;
    public boolean previewing;
    public Rect requestedFramingRect;

    public CameraManager(Application application, CaptureFragment captureFragment) {
        this.context = application;
        this.captureFragment = captureFragment;
        CameraConfigurationManager cameraConfigurationManager = new CameraConfigurationManager(application);
        this.configManager = cameraConfigurationManager;
        this.previewCallback = new PreviewCallback(cameraConfigurationManager);
    }

    public final Rect getFramingRect() {
        if (this.framingRect == null) {
            if (this.camera == null || this.configManager.screenResolution == null) {
                return null;
            }
            float f2 = this.context.getResources().getDisplayMetrics().density;
            CaptureFragment captureFragment = this.captureFragment;
            float width = (captureFragment.getView().getWidth() / f2) - 40.0f;
            float height = (captureFragment.getView().getHeight() / f2) - 54.0f;
            float f3 = 20.0f * f2;
            float f4 = FRAME_PADDING_Y * f2;
            this.framingRect = new Rect((int) f3, (int) f4, (int) ((width * f2) + f3), (int) ((height * f2) + f4));
        }
        return this.framingRect;
    }

    public final synchronized Rect getFramingRectInPreview() {
        try {
            if (this.framingRectInPreview == null) {
                Rect framingRect = getFramingRect();
                if (framingRect == null) {
                    return null;
                }
                Rect rect = new Rect(framingRect);
                CameraConfigurationManager cameraConfigurationManager = this.configManager;
                Point point = cameraConfigurationManager.cameraResolution;
                Point point2 = cameraConfigurationManager.screenResolution;
                if (point != null && point2 != null) {
                    if (cameraConfigurationManager.cameraAngle >= 180) {
                        Rect rect2 = new Rect();
                        rect2.left = Math.abs(point2.x - rect.right);
                        rect2.right = Math.abs(point2.x - rect.left);
                        rect2.top = Math.abs(point2.y - rect.bottom);
                        rect2.bottom = Math.abs(point2.y - rect.top);
                        rect = rect2;
                    }
                    if (this.configManager.cameraAngle % 180 != 0) {
                        point2 = new Point(point2.y, point2.x);
                    }
                    int i2 = rect.top;
                    int i3 = point.y;
                    int i4 = point2.y;
                    rect.top = (i2 * i3) / i4;
                    rect.bottom = (rect.bottom * i3) / i4;
                    int i5 = rect.left;
                    int i6 = point.x;
                    int i7 = point2.x;
                    rect.left = (i5 * i6) / i7;
                    rect.right = (rect.right * i6) / i7;
                    int iHeight = rect.height();
                    int iWidth = rect.width();
                    if (this.configManager.cameraAngle % 180 != 0) {
                        point = new Point(point.y, point.x);
                    }
                    rect.top = Math.abs((point.y - iHeight) / 2);
                    rect.bottom = Math.abs((point.y + iHeight) / 2);
                    rect.left = Math.abs((point.x - iWidth) / 2);
                    rect.right = Math.abs((point.x + iWidth) / 2);
                    this.framingRectInPreview = rect;
                }
                return null;
            }
            return this.framingRectInPreview;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void openDriver(SurfaceHolder surfaceHolder, int i2) throws IOException {
        try {
            Camera cameraOpen = this.camera;
            if (cameraOpen == null) {
                cameraOpen = OpenCameraInterface.open();
                if (cameraOpen == null) {
                    throw new IOException();
                }
                this.camera = cameraOpen;
            }
            this.configManager.setCameraAngle(cameraOpen, i2);
            cameraOpen.setPreviewDisplay(surfaceHolder);
            String strFlatten = null;
            if (!this.initialized) {
                this.initialized = true;
                this.configManager.initFromCameraParameters(cameraOpen);
                Rect rect = this.requestedFramingRect;
                if (rect != null) {
                    setManualFramingRect(rect);
                    this.requestedFramingRect = null;
                }
            }
            Camera.Parameters parameters = cameraOpen.getParameters();
            if (parameters != null) {
                strFlatten = parameters.flatten();
            }
            try {
                this.configManager.setDesiredCameraParameters(false, cameraOpen);
            } catch (RuntimeException unused) {
                String str = TAG;
                Log.w(str, "Camera rejected parameters. Setting only minimal safe-mode parameters");
                Log.i(str, "Resetting to saved camera params: " + strFlatten);
                if (strFlatten != null) {
                    parameters = cameraOpen.getParameters();
                    parameters.unflatten(strFlatten);
                    try {
                        cameraOpen.setParameters(parameters);
                        this.configManager.setDesiredCameraParameters(true, cameraOpen);
                    } catch (RuntimeException unused2) {
                        Log.w(TAG, "Camera rejected even safe-mode parameters! No configuration");
                    }
                }
            }
            int bitsPerPixel = ImageFormat.getBitsPerPixel(parameters.getPreviewFormat());
            Point point = this.configManager.cameraResolution;
            this.previewBuffer = new byte[((point.x * point.y) * bitsPerPixel) / 8];
            cameraOpen.setPreviewCallbackWithBuffer(this.previewCallback);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void requestPreviewFrame(DecodeHandler decodeHandler, int i2) {
        Camera camera = this.camera;
        if (camera != null && this.previewing) {
            PreviewCallback previewCallback = this.previewCallback;
            previewCallback.previewHandler = decodeHandler;
            previewCallback.previewMessage = i2;
            camera.addCallbackBuffer(this.previewBuffer);
        }
    }

    public final synchronized void setManualFramingRect(Rect rect) {
        try {
            if (this.initialized) {
                Point point = this.configManager.screenResolution;
                if (rect.left < 0) {
                    rect.left = 0;
                }
                if (rect.top < 0) {
                    rect.top = 0;
                }
                int i2 = rect.right;
                int i3 = point.x;
                if (i2 > i3) {
                    rect.right = i3;
                }
                int i4 = rect.bottom;
                int i5 = point.y;
                if (i4 > i5) {
                    rect.bottom = i5;
                }
                this.framingRect = rect;
                this.framingRectInPreview = null;
            } else {
                this.requestedFramingRect = rect;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void setTorch(boolean z2) {
        String flashMode;
        try {
            Camera camera = this.camera;
            boolean z3 = false;
            if (camera != null && camera.getParameters() != null && (flashMode = camera.getParameters().getFlashMode()) != null && ("on".equals(flashMode) || "torch".equals(flashMode))) {
                z3 = true;
            }
            if (z2 != z3 && this.camera != null) {
                AutoFocusManager autoFocusManager = this.autoFocusManager;
                if (autoFocusManager != null) {
                    autoFocusManager.stop();
                }
                CameraConfigurationManager cameraConfigurationManager = this.configManager;
                Camera camera2 = this.camera;
                Camera.Parameters parameters = camera2.getParameters();
                CameraConfigurationUtils.setTorch(parameters, z2);
                if (!PreferenceManager.getDefaultSharedPreferences(cameraConfigurationManager.context).getBoolean("preferences_disable_exposure", true)) {
                    CameraConfigurationUtils.setBestExposure(parameters, z2);
                }
                camera2.setParameters(parameters);
                AutoFocusManager autoFocusManager2 = this.autoFocusManager;
                if (autoFocusManager2 != null) {
                    autoFocusManager2.start();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
