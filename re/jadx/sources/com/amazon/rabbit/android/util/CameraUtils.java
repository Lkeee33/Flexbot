package com.amazon.rabbit.android.util;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.view.WindowManager;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.withpersona.sdk2.camera.camera2.Camera2UtilsKt;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
public class CameraUtils {
    private static final String BOTH_CAMERAS = "BOTH_CAMERAS";
    private static final String CAMERA_1 = "CAMERA1";
    private static final String CAMERA_2 = "CAMERA2";
    private static final String NO_CAMERA = "NO_CAMERA";
    private static final int NO_CAMERA1_FOUND = -1;
    private static final String TAG = "CameraUtils";
    private final Context mContext;
    private final MobileAnalyticsHelper mMobileAnalyticsHelper;

    public static class CameraWidthSizeComparator implements Comparator<Camera.Size>, Serializable {
        private CameraWidthSizeComparator() {
        }

        public /* synthetic */ CameraWidthSizeComparator(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(Camera.Size size, Camera.Size size2) {
            return size.width - size2.width;
        }
    }

    @Inject
    public CameraUtils(Context context, MobileAnalyticsHelper mobileAnalyticsHelper) {
        this.mContext = context;
        this.mMobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    private int getCamera1IdForCameraDirection(int i2) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i3 = 0; i3 < numberOfCameras; i3++) {
            Camera.getCameraInfo(i3, cameraInfo);
            if (cameraInfo.facing == i2) {
                return i3;
            }
        }
        return -1;
    }

    private String getCamera2IdForCameraDirection(int i2) {
        CameraManager cameraManager = (CameraManager) this.mContext.getSystemService(Camera2UtilsKt.LOG_CATEGORY_CAMERA);
        if (cameraManager == null) {
            RLog.i(TAG, "Camera manager was null, cannot check camera2 for direction %d", Integer.valueOf(i2));
            return null;
        }
        try {
            for (String str : cameraManager.getCameraIdList()) {
                Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == i2) {
                    return str;
                }
            }
        } catch (CameraAccessException e2) {
            RLog.i(TAG, "Encountered camera access exception checking if camera2 for direction %d exists", Integer.valueOf(i2), e2);
        }
        return null;
    }

    public int getBackFacingCameraId() {
        return getCamera1IdForCameraDirection(0);
    }

    public int getFrontFacingCameraId() {
        int camera1IdForCameraDirection = getCamera1IdForCameraDirection(1);
        String camera2IdForCameraDirection = getCamera2IdForCameraDirection(0);
        RLog.i(TAG, "[Camera] CameraUtils: getFrontFacingCameraId, camera1=%d, camera2=%s", Integer.valueOf(camera1IdForCameraDirection), camera2IdForCameraDirection);
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_OPEN_CAMERA);
        if (camera1IdForCameraDirection == -1 && camera2IdForCameraDirection != null) {
            rabbitMetric.addAttribute(EventAttributes.HARDWARE, CAMERA_2);
        } else if (camera1IdForCameraDirection != -1 && camera2IdForCameraDirection != null) {
            rabbitMetric.addAttribute(EventAttributes.HARDWARE, BOTH_CAMERAS);
        } else if (camera1IdForCameraDirection != -1) {
            rabbitMetric.addAttribute(EventAttributes.HARDWARE, CAMERA_1);
        } else {
            rabbitMetric.addAttribute(EventAttributes.HARDWARE, NO_CAMERA);
        }
        this.mMobileAnalyticsHelper.record(rabbitMetric);
        return camera1IdForCameraDirection;
    }

    public Camera.Size getOptimalSize(List<Camera.Size> list, int i2) {
        if (i2 == 0) {
            RLog.wtf(TAG, "Device reported a device height of 0");
        }
        int i3 = 0;
        if (list.size() == 1) {
            return list.get(0);
        }
        Collections.sort(list, new CameraWidthSizeComparator(i3));
        for (int i4 = 1; i4 < list.size(); i4++) {
            if (list.get(i4).width > i2) {
                return list.get(i4 - 1);
            }
        }
        return (Camera.Size) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, list);
    }

    public Camera.Size getOptimalSizeRespectingRatio(List<Camera.Size> list, int i2, int i3) {
        if (i3 == 0) {
            RLog.wtf(TAG, "Found imageWidth of 0");
            return null;
        }
        Collections.sort(list, new CameraWidthSizeComparator(0));
        double d2 = ((double) i2) / ((double) i3);
        Camera.Size size = list.get(0);
        double d3 = 100.0d;
        for (Camera.Size size2 : list) {
            int i4 = size2.width;
            if (i4 <= i2) {
                double dAbs = Math.abs(d2 - (((double) i4) / ((double) size2.height)));
                if (dAbs <= d3) {
                    size = size2;
                    d3 = dAbs;
                }
            }
        }
        return size;
    }

    public Camera.Size getSquareOptimalSize(List<Camera.Size> list, int i2) {
        Camera.Size size = null;
        double d2 = Double.MAX_VALUE;
        for (int i3 = 1; i3 < list.size(); i3++) {
            Camera.Size size2 = list.get(i3);
            int i4 = size2.width;
            int i5 = size2.height;
            if (i4 == i5) {
                return size2;
            }
            double d3 = (((double) i5) / ((double) i4)) - 1.0d;
            if (d3 < d2 && d3 > 0.0d) {
                size = size2;
                d2 = d3;
            }
        }
        return size != null ? size : getOptimalSize(list, i2);
    }

    public int getVerticalCameraOrientation(WindowManager windowManager, int i2) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i2, cameraInfo);
        int rotation = windowManager.getDefaultDisplay().getRotation();
        int i3 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i3 = 90;
            } else if (rotation == 2) {
                i3 = 180;
            } else if (rotation == 3) {
                i3 = 270;
            }
        }
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i3) % 360)) % 360 : ((cameraInfo.orientation - i3) + 360) % 360;
    }

    public boolean hasFrontFacingCamera() {
        return getFrontFacingCameraId() != -1;
    }

    public void setDefaultCameraParams(Camera camera, Camera.Size size) {
        RLog.i(TAG, "[Camera] CameraUtils: setDefaultCameraParams, previewSize=%dx%d", Integer.valueOf(size.width), Integer.valueOf(size.height));
        Camera.Parameters parameters = camera.getParameters();
        parameters.setPictureFormat(256);
        parameters.setJpegQuality(100);
        parameters.setPreviewSize(size.width, size.height);
        Camera.Size squareOptimalSize = getSquareOptimalSize(parameters.getSupportedPictureSizes(), size.width);
        parameters.setPictureSize(squareOptimalSize.width, squareOptimalSize.height);
        camera.setParameters(parameters);
    }
}
