package com.scandit.datacapture.core.internal.module.source.api2;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import com.scandit.datacapture.core.internal.module.source.DirectByteBufferCache;
import com.scandit.datacapture.core.internal.module.source.M;
import com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameterKey;
import com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters;
import com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.api2.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3134u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.scandit.datacapture.core.internal.module.source.K f6618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3133s f6619b = new C3133s(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DirectByteBufferCache f6620c = new DirectByteBufferCache();

    public C3134u(int i2) {
        this.f6618a = new com.scandit.datacapture.core.internal.module.source.K(i2);
    }

    public static final void a(C3134u c3134u, NativeCameraCaptureParameters nativeCameraCaptureParameters, E e2, CameraApi2Info cameraApi2Info) {
        M m2;
        c3134u.getClass();
        if (e2 != null) {
            TotalCaptureResult totalCaptureResult = ((F) e2).f6468a;
            Long l2 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
            Float fValueOf = l2 != null ? Float.valueOf((float) (l2.longValue() * 1.0E-9d)) : null;
            if (fValueOf != null) {
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.EXPOSURE_TIME, fValueOf.floatValue());
            }
            Float f2 = (Float) totalCaptureResult.get(CaptureResult.LENS_APERTURE);
            if (f2 != null) {
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.F_NUMBER, f2.floatValue());
            }
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
            boolean z2 = true;
            if (num == null) {
                m2 = M.INACTIVE;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.CONTROL_AF_MODE);
                    Integer num3 = (Integer) totalCaptureResult.get(CaptureResult.LENS_STATE);
                    Float f3 = (Float) totalCaptureResult.get(CaptureResult.LENS_FOCUS_DISTANCE);
                    Float f4 = (Float) totalCaptureResult.getRequest().get(CaptureRequest.LENS_FOCUS_DISTANCE);
                    if (num2 == null || num3 == null || f3 == null || f4 == null) {
                        m2 = M.MISSING_CAMERA_SUPPORT;
                    } else if (num2.intValue() != 0) {
                        m2 = M.INACTIVE;
                    } else if (num3.intValue() == 1) {
                        m2 = M.ACTIVE_SCAN;
                    } else {
                        m2 = Math.abs(f4.floatValue() - f3.floatValue()) < 0.05f ? M.FOCUS_DISTANCE_APPLIED : M.MISSING_CAMERA_SUPPORT;
                    }
                } else if (iIntValue == 3) {
                    m2 = M.ACTIVE_SCAN;
                } else if (iIntValue != 4) {
                    m2 = iIntValue != 5 ? M.INACTIVE : M.NOT_FOCUSED_LOCKED;
                } else {
                    m2 = M.FOCUSED_LOCKED;
                }
            }
            Float f5 = m2 == M.FOCUS_DISTANCE_APPLIED ? (Float) totalCaptureResult.getRequest().get(CaptureRequest.LENS_FOCUS_DISTANCE) : (Float) totalCaptureResult.get(CaptureResult.LENS_FOCUS_DISTANCE);
            if (f5 != null) {
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.LENS_FOCUSING_DISTANCE, f5.floatValue());
            }
            float[] fArr = (float[]) totalCaptureResult.get(CaptureResult.LENS_INTRINSIC_CALIBRATION);
            if (fArr != null) {
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.FOCAL_LENGTH_IN_PIXELS_X, fArr[0]);
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.FOCAL_LENGTH_IN_PIXELS_Y, fArr[1]);
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.PRINCIPAL_POINT_IN_PIXELS_X, fArr[2]);
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.PRINCIPAL_POINT_IN_PIXELS_Y, fArr[3]);
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.AXIS_SKEW, fArr[4]);
            }
            Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
            if (num4 != null) {
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.ISO, num4.intValue());
            }
            Integer num5 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
            if (num5 != null) {
                nativeCameraCaptureParameters.insertFloat(NativeCameraCaptureParameterKey.EXPOSURE_BIAS_VALUE, cameraApi2Info.getCompensationStep().floatValue() * num5.intValue());
            }
            Integer num6 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
            if (num6 != null) {
                int iIntValue2 = num6.intValue();
                if (iIntValue2 != 4 && iIntValue2 != 3) {
                    z2 = false;
                }
                nativeCameraCaptureParameters.insertBool(NativeCameraCaptureParameterKey.FLASH_ENABLED, z2);
            }
        }
    }
}
