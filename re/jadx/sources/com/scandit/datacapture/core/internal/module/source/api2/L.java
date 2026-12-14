package com.scandit.datacapture.core.internal.module.source.api2;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.SurfaceHolder;
import com.amazon.bivisandroidkeyattestationsource.Constants;
import com.scandit.datacapture.core.internal.sdk.source.api2.CameraCharacteristicsWrapper;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class L implements CameraCharacteristicsWrapper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Size[] f6472b = {new Size(1920, 1080), new Size(1280, Constants.KM_TAG_DEVICE_UNIQUE_ATTESTATION)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraCharacteristics f6473a;

    public L(CameraCharacteristics cameraCharacteristics) {
        Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
        this.f6473a = cameraCharacteristics;
    }

    public final Object get(CameraCharacteristics.Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f6473a.get(key);
    }

    public final Size[] getAvailableHighResYuvResolutions() {
        Object objM21538constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
            Intrinsics.checkNotNullExpressionValue(key, "SCALER_STREAM_CONFIGURATION_MAP");
            Intrinsics.checkNotNullParameter(key, "key");
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f6473a.get(key);
            objM21538constructorimpl = Result.m21538constructorimpl(streamConfigurationMap != null ? streamConfigurationMap.getHighResolutionOutputSizes(35) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Size[] sizeArr = (Size[]) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
        return sizeArr == null ? new Size[0] : sizeArr;
    }

    public final List getAvailablePreviewResolution() {
        Object objM21538constructorimpl;
        Size[] outputSizes;
        try {
            Result.Companion companion = Result.Companion;
            CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
            Intrinsics.checkNotNullExpressionValue(key, "SCALER_STREAM_CONFIGURATION_MAP");
            Intrinsics.checkNotNullParameter(key, "key");
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f6473a.get(key);
            objM21538constructorimpl = Result.m21538constructorimpl((streamConfigurationMap == null || (outputSizes = streamConfigurationMap.getOutputSizes(SurfaceHolder.class)) == null) ? null : ArraysKt___ArraysKt.sortedWith(outputSizes, new K()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        List list = (List) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
        return list == null ? ArraysKt___ArraysKt.toList(f6472b) : list;
    }

    public final Size[] getAvailableYuvResolutions() {
        Object objM21538constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
            Intrinsics.checkNotNullExpressionValue(key, "SCALER_STREAM_CONFIGURATION_MAP");
            Intrinsics.checkNotNullParameter(key, "key");
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f6473a.get(key);
            objM21538constructorimpl = Result.m21538constructorimpl(streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(35) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Size[] sizeArr = (Size[]) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
        return sizeArr == null ? f6472b : sizeArr;
    }
}
