package com.scandit.datacapture.core.internal.module.source.api2;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Rational;
import com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class i0 implements CameraApi2Info {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f6534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rational f6536d;

    public i0(CameraCharacteristics cameraCharacteristics, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
        this.f6533a = id;
        this.f6534b = new L(cameraCharacteristics);
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        Intrinsics.checkNotNullExpressionValue(key, "LENS_FACING");
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = (Integer) cameraCharacteristics.get(key);
        this.f6535c = num != null ? num.intValue() : 1;
        CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP;
        Intrinsics.checkNotNullExpressionValue(key2, "CONTROL_AE_COMPENSATION_STEP");
        Intrinsics.checkNotNullParameter(key2, "key");
        Rational rational = (Rational) cameraCharacteristics.get(key2);
        if (rational == null) {
            throw new IllegalArgumentException("Exposure compensation step should be non-null on all devices.");
        }
        this.f6536d = rational;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info
    public final L getCharacteristics() {
        return this.f6534b;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info
    public final Rational getCompensationStep() {
        return this.f6536d;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info
    public final int getFacing() {
        return this.f6535c;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info
    public final int getFocusCalibration() {
        L l2 = this.f6534b;
        l2.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_FOCUS_DISTANCE_CALIBRATION;
        Intrinsics.checkNotNullExpressionValue(key, "LENS_INFO_FOCUS_DISTANCE_CALIBRATION");
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = (Integer) l2.f6473a.get(key);
        if (num != null && num.intValue() == 0) {
            return 0;
        }
        if (num != null && num.intValue() == 1) {
            return 2;
        }
        return (num != null && num.intValue() == 2) ? 3 : 0;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info
    public final String getId() {
        return this.f6533a;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2Info
    public final boolean isTimestampRealtime() {
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE;
        Intrinsics.checkNotNullExpressionValue(key, "SENSOR_INFO_TIMESTAMP_SOURCE");
        L l2 = this.f6534b;
        l2.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = (Integer) l2.f6473a.get(key);
        return num != null && num.intValue() == 1;
    }
}
