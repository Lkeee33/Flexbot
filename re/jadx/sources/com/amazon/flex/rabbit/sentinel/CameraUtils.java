package com.amazon.flex.rabbit.sentinel;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.withpersona.sdk2.camera.camera2.Camera2UtilsKt;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes23.dex */
@Singleton
public class CameraUtils {
    private static final String CAMERA_CHECK_ERROR = "CAMERA_CHECK_ERROR";
    private static final String NO_CAMERA = "NO_FRONT_CAMERA";
    private static final String TAG = "CameraUtils";
    private final Context mContext;
    private final MobileAnalyticsHelper mMobileAnalyticsHelper;

    public CameraUtils(Context context) {
        this.mContext = context;
        this.mMobileAnalyticsHelper = null;
    }

    @Inject
    public CameraUtils(Context context, MobileAnalyticsHelper mobileAnalyticsHelper) {
        this.mContext = context;
        this.mMobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    private void recordCameraCheckMetric(boolean z2, String str) {
        if (this.mMobileAnalyticsHelper == null) {
            return;
        }
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_OPEN_CAMERA);
        if (z2) {
            rabbitMetric.addMetric(EventMetrics.SUCCESS, (Number) Double.valueOf(1.0d));
        } else {
            rabbitMetric.addMetric(EventMetrics.SUCCESS, (Number) Double.valueOf(0.0d));
            rabbitMetric.addAttribute(EventAttributes.ERROR_TYPE, str);
        }
        this.mMobileAnalyticsHelper.record(rabbitMetric);
    }

    public boolean hasFrontFacingCamera() {
        CameraManager cameraManager = (CameraManager) this.mContext.getSystemService(Camera2UtilsKt.LOG_CATEGORY_CAMERA);
        if (cameraManager == null) {
            RLog.i(TAG, "Camera manager was null, cannot check for front camera");
            recordCameraCheckMetric(false, NO_CAMERA);
            return false;
        }
        try {
            for (String str : cameraManager.getCameraIdList()) {
                Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == 0) {
                    recordCameraCheckMetric(true, null);
                    return true;
                }
            }
            recordCameraCheckMetric(false, NO_CAMERA);
            return false;
        } catch (CameraAccessException e2) {
            RLog.i(TAG, "Encountered camera access exception checking for front camera", e2);
            recordCameraCheckMetric(false, CAMERA_CHECK_ERROR);
            return false;
        }
    }
}
