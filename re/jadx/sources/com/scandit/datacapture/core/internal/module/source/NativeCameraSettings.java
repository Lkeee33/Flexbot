package com.scandit.datacapture.core.internal.module.source;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.core.source.VideoResolution;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeCameraSettings {
    final int api;
    final Size2 arbitraryVideoResolution;
    final boolean chooseClosestResolutionTo12MPForFourThreeAspectRatio;
    final boolean colorCorrection;
    final boolean dynamicResolution;
    final boolean dynamicResolutionLogging;
    final int dynamicResolutionLowFps;
    final int dynamicResolutionMeasuringIntervalMillis;
    final NativeEdgeEnhancement edgeEnhancementMode;
    final boolean enableSensorPixelModeMaximumResolution;
    final float exposureTargetBias;
    final NativeFocusSettings focus;
    final int manualUntilCaptureTimeout;
    final float maxFrameRate;
    final float minFrameRate;
    final NativeNoiseReduction noiseReductionMode;
    final boolean overwriteWithHighestResolution;
    final NativeVideoAspectRatio preferredAspectRatio;
    final NativePreferredFrameRateRange preferredFrameRateRange;
    final VideoResolution preferredResolution;
    final NativeJsonValue properties;
    final boolean quadHd;
    final NativeRegionStrategy regionControlStrategy;
    final NativeTonemapCurve toneMappingCurve;
    final float torchLevel;
    final boolean useDepth;
    final boolean usesCameraApi2Features;
    final float zoomFactor;
    final float zoomGestureZoomFactor;

    public NativeCameraSettings(VideoResolution videoResolution, float f2, float f3, float f4, float f5, NativeFocusSettings nativeFocusSettings, int i2, boolean z2, boolean z3, float f6, boolean z4, NativeTonemapCurve nativeTonemapCurve, NativeNoiseReduction nativeNoiseReduction, NativeEdgeEnhancement nativeEdgeEnhancement, NativeRegionStrategy nativeRegionStrategy, float f7, NativeVideoAspectRatio nativeVideoAspectRatio, Size2 size2, boolean z5, boolean z6, boolean z7, int i3, int i4, boolean z8, boolean z9, NativeJsonValue nativeJsonValue, NativePreferredFrameRateRange nativePreferredFrameRateRange, int i5, boolean z10) {
        this.preferredResolution = videoResolution;
        this.minFrameRate = f2;
        this.maxFrameRate = f3;
        this.zoomFactor = f4;
        this.zoomGestureZoomFactor = f5;
        this.focus = nativeFocusSettings;
        this.api = i2;
        this.usesCameraApi2Features = z2;
        this.overwriteWithHighestResolution = z3;
        this.exposureTargetBias = f6;
        this.colorCorrection = z4;
        this.toneMappingCurve = nativeTonemapCurve;
        this.noiseReductionMode = nativeNoiseReduction;
        this.edgeEnhancementMode = nativeEdgeEnhancement;
        this.regionControlStrategy = nativeRegionStrategy;
        this.torchLevel = f7;
        this.preferredAspectRatio = nativeVideoAspectRatio;
        this.arbitraryVideoResolution = size2;
        this.chooseClosestResolutionTo12MPForFourThreeAspectRatio = z5;
        this.quadHd = z6;
        this.dynamicResolution = z7;
        this.dynamicResolutionLowFps = i3;
        this.dynamicResolutionMeasuringIntervalMillis = i4;
        this.dynamicResolutionLogging = z8;
        this.enableSensorPixelModeMaximumResolution = z9;
        this.properties = nativeJsonValue;
        this.preferredFrameRateRange = nativePreferredFrameRateRange;
        this.manualUntilCaptureTimeout = i5;
        this.useDepth = z10;
    }

    public boolean equals(Object obj) {
        Size2 size2;
        NativeJsonValue nativeJsonValue;
        NativePreferredFrameRateRange nativePreferredFrameRateRange;
        if (!(obj instanceof NativeCameraSettings)) {
            return false;
        }
        NativeCameraSettings nativeCameraSettings = (NativeCameraSettings) obj;
        return this.preferredResolution == nativeCameraSettings.preferredResolution && this.minFrameRate == nativeCameraSettings.minFrameRate && this.maxFrameRate == nativeCameraSettings.maxFrameRate && this.zoomFactor == nativeCameraSettings.zoomFactor && this.zoomGestureZoomFactor == nativeCameraSettings.zoomGestureZoomFactor && this.focus.equals(nativeCameraSettings.focus) && this.api == nativeCameraSettings.api && this.usesCameraApi2Features == nativeCameraSettings.usesCameraApi2Features && this.overwriteWithHighestResolution == nativeCameraSettings.overwriteWithHighestResolution && this.exposureTargetBias == nativeCameraSettings.exposureTargetBias && this.colorCorrection == nativeCameraSettings.colorCorrection && this.toneMappingCurve == nativeCameraSettings.toneMappingCurve && this.noiseReductionMode == nativeCameraSettings.noiseReductionMode && this.edgeEnhancementMode == nativeCameraSettings.edgeEnhancementMode && this.regionControlStrategy == nativeCameraSettings.regionControlStrategy && this.torchLevel == nativeCameraSettings.torchLevel && this.preferredAspectRatio == nativeCameraSettings.preferredAspectRatio && (((size2 = this.arbitraryVideoResolution) == null && nativeCameraSettings.arbitraryVideoResolution == null) || (size2 != null && size2.equals(nativeCameraSettings.arbitraryVideoResolution))) && this.chooseClosestResolutionTo12MPForFourThreeAspectRatio == nativeCameraSettings.chooseClosestResolutionTo12MPForFourThreeAspectRatio && this.quadHd == nativeCameraSettings.quadHd && this.dynamicResolution == nativeCameraSettings.dynamicResolution && this.dynamicResolutionLowFps == nativeCameraSettings.dynamicResolutionLowFps && this.dynamicResolutionMeasuringIntervalMillis == nativeCameraSettings.dynamicResolutionMeasuringIntervalMillis && this.dynamicResolutionLogging == nativeCameraSettings.dynamicResolutionLogging && this.enableSensorPixelModeMaximumResolution == nativeCameraSettings.enableSensorPixelModeMaximumResolution && ((((nativeJsonValue = this.properties) == null && nativeCameraSettings.properties == null) || (nativeJsonValue != null && nativeJsonValue.equals(nativeCameraSettings.properties))) && ((((nativePreferredFrameRateRange = this.preferredFrameRateRange) == null && nativeCameraSettings.preferredFrameRateRange == null) || (nativePreferredFrameRateRange != null && nativePreferredFrameRateRange.equals(nativeCameraSettings.preferredFrameRateRange))) && this.manualUntilCaptureTimeout == nativeCameraSettings.manualUntilCaptureTimeout && this.useDepth == nativeCameraSettings.useDepth));
    }

    public int getApi() {
        return this.api;
    }

    public Size2 getArbitraryVideoResolution() {
        return this.arbitraryVideoResolution;
    }

    public boolean getChooseClosestResolutionTo12MPForFourThreeAspectRatio() {
        return this.chooseClosestResolutionTo12MPForFourThreeAspectRatio;
    }

    public boolean getColorCorrection() {
        return this.colorCorrection;
    }

    public boolean getDynamicResolution() {
        return this.dynamicResolution;
    }

    public boolean getDynamicResolutionLogging() {
        return this.dynamicResolutionLogging;
    }

    public int getDynamicResolutionLowFps() {
        return this.dynamicResolutionLowFps;
    }

    public int getDynamicResolutionMeasuringIntervalMillis() {
        return this.dynamicResolutionMeasuringIntervalMillis;
    }

    public NativeEdgeEnhancement getEdgeEnhancementMode() {
        return this.edgeEnhancementMode;
    }

    public boolean getEnableSensorPixelModeMaximumResolution() {
        return this.enableSensorPixelModeMaximumResolution;
    }

    public float getExposureTargetBias() {
        return this.exposureTargetBias;
    }

    public NativeFocusSettings getFocus() {
        return this.focus;
    }

    public int getManualUntilCaptureTimeout() {
        return this.manualUntilCaptureTimeout;
    }

    public float getMaxFrameRate() {
        return this.maxFrameRate;
    }

    public float getMinFrameRate() {
        return this.minFrameRate;
    }

    public NativeNoiseReduction getNoiseReductionMode() {
        return this.noiseReductionMode;
    }

    public boolean getOverwriteWithHighestResolution() {
        return this.overwriteWithHighestResolution;
    }

    public NativeVideoAspectRatio getPreferredAspectRatio() {
        return this.preferredAspectRatio;
    }

    public NativePreferredFrameRateRange getPreferredFrameRateRange() {
        return this.preferredFrameRateRange;
    }

    public VideoResolution getPreferredResolution() {
        return this.preferredResolution;
    }

    public NativeJsonValue getProperties() {
        return this.properties;
    }

    public boolean getQuadHd() {
        return this.quadHd;
    }

    public NativeRegionStrategy getRegionControlStrategy() {
        return this.regionControlStrategy;
    }

    public NativeTonemapCurve getToneMappingCurve() {
        return this.toneMappingCurve;
    }

    public float getTorchLevel() {
        return this.torchLevel;
    }

    public boolean getUseDepth() {
        return this.useDepth;
    }

    public boolean getUsesCameraApi2Features() {
        return this.usesCameraApi2Features;
    }

    public float getZoomFactor() {
        return this.zoomFactor;
    }

    public float getZoomGestureZoomFactor() {
        return this.zoomGestureZoomFactor;
    }

    public int hashCode() {
        int iHashCode = (this.preferredAspectRatio.hashCode() + Format$$ExternalSyntheticOutline0.m(this.torchLevel, (this.regionControlStrategy.hashCode() + ((this.edgeEnhancementMode.hashCode() + ((this.noiseReductionMode.hashCode() + ((this.toneMappingCurve.hashCode() + ((Format$$ExternalSyntheticOutline0.m(this.exposureTargetBias, (((((((this.focus.hashCode() + Format$$ExternalSyntheticOutline0.m(this.zoomGestureZoomFactor, Format$$ExternalSyntheticOutline0.m(this.zoomFactor, Format$$ExternalSyntheticOutline0.m(this.maxFrameRate, Format$$ExternalSyntheticOutline0.m(this.minFrameRate, (this.preferredResolution.hashCode() + ErrorCode.SYNC_EES) * 31, 31), 31), 31), 31)) * 31) + this.api) * 31) + (this.usesCameraApi2Features ? 1 : 0)) * 31) + (this.overwriteWithHighestResolution ? 1 : 0)) * 31, 31) + (this.colorCorrection ? 1 : 0)) * 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31;
        Size2 size2 = this.arbitraryVideoResolution;
        int iHashCode2 = (((((((((((((((iHashCode + (size2 == null ? 0 : size2.hashCode())) * 31) + (this.chooseClosestResolutionTo12MPForFourThreeAspectRatio ? 1 : 0)) * 31) + (this.quadHd ? 1 : 0)) * 31) + (this.dynamicResolution ? 1 : 0)) * 31) + this.dynamicResolutionLowFps) * 31) + this.dynamicResolutionMeasuringIntervalMillis) * 31) + (this.dynamicResolutionLogging ? 1 : 0)) * 31) + (this.enableSensorPixelModeMaximumResolution ? 1 : 0)) * 31;
        NativeJsonValue nativeJsonValue = this.properties;
        int iHashCode3 = (iHashCode2 + (nativeJsonValue == null ? 0 : nativeJsonValue.hashCode())) * 31;
        NativePreferredFrameRateRange nativePreferredFrameRateRange = this.preferredFrameRateRange;
        return ((((iHashCode3 + (nativePreferredFrameRateRange != null ? nativePreferredFrameRateRange.hashCode() : 0)) * 31) + this.manualUntilCaptureTimeout) * 31) + (this.useDepth ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeCameraSettings{preferredResolution=");
        sb.append(this.preferredResolution);
        sb.append(",minFrameRate=");
        sb.append(this.minFrameRate);
        sb.append(",maxFrameRate=");
        sb.append(this.maxFrameRate);
        sb.append(",zoomFactor=");
        sb.append(this.zoomFactor);
        sb.append(",zoomGestureZoomFactor=");
        sb.append(this.zoomGestureZoomFactor);
        sb.append(",focus=");
        sb.append(this.focus);
        sb.append(",api=");
        sb.append(this.api);
        sb.append(",usesCameraApi2Features=");
        sb.append(this.usesCameraApi2Features);
        sb.append(",overwriteWithHighestResolution=");
        sb.append(this.overwriteWithHighestResolution);
        sb.append(",exposureTargetBias=");
        sb.append(this.exposureTargetBias);
        sb.append(",colorCorrection=");
        sb.append(this.colorCorrection);
        sb.append(",toneMappingCurve=");
        sb.append(this.toneMappingCurve);
        sb.append(",noiseReductionMode=");
        sb.append(this.noiseReductionMode);
        sb.append(",edgeEnhancementMode=");
        sb.append(this.edgeEnhancementMode);
        sb.append(",regionControlStrategy=");
        sb.append(this.regionControlStrategy);
        sb.append(",torchLevel=");
        sb.append(this.torchLevel);
        sb.append(",preferredAspectRatio=");
        sb.append(this.preferredAspectRatio);
        sb.append(",arbitraryVideoResolution=");
        sb.append(this.arbitraryVideoResolution);
        sb.append(",chooseClosestResolutionTo12MPForFourThreeAspectRatio=");
        sb.append(this.chooseClosestResolutionTo12MPForFourThreeAspectRatio);
        sb.append(",quadHd=");
        sb.append(this.quadHd);
        sb.append(",dynamicResolution=");
        sb.append(this.dynamicResolution);
        sb.append(",dynamicResolutionLowFps=");
        sb.append(this.dynamicResolutionLowFps);
        sb.append(",dynamicResolutionMeasuringIntervalMillis=");
        sb.append(this.dynamicResolutionMeasuringIntervalMillis);
        sb.append(",dynamicResolutionLogging=");
        sb.append(this.dynamicResolutionLogging);
        sb.append(",enableSensorPixelModeMaximumResolution=");
        sb.append(this.enableSensorPixelModeMaximumResolution);
        sb.append(",properties=");
        sb.append(this.properties);
        sb.append(",preferredFrameRateRange=");
        sb.append(this.preferredFrameRateRange);
        sb.append(",manualUntilCaptureTimeout=");
        sb.append(this.manualUntilCaptureTimeout);
        sb.append(",useDepth=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.useDepth, VectorFormat.DEFAULT_SUFFIX);
    }
}
