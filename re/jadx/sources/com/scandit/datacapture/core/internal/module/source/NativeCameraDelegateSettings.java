package com.scandit.datacapture.core.internal.module.source;

import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.core.source.TorchState;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeCameraDelegateSettings {
    final boolean colorCorrection;
    final boolean disablePostProcessing;
    final NativeEdgeEnhancement edgeEnhancementMode;
    final boolean enableSensorPixelModeMaximumResolution;
    final long exposureDuration;
    final float exposureTargetBias;
    final long frameDuration;
    final Size2 frameResolution;
    final NativeMacroAfMode macroAutofocusMode;
    final float maxFrameRate;
    final float minFrameRate;
    final int minPreviewShortSide;
    final NativeNoiseReduction noiseReductionMode;
    final NativePreferredFrameRateRange preferredFrameRateRange;
    final NativeJsonValue properties;
    final boolean sceneChangeDetection;
    final int sensorSensitivity;
    final int sharpnessStrength;
    final float stageOneStandbyDuration;
    final NativeTonemapCurve toneMappingCurve;
    final TorchState torchState;
    final boolean zoomAffectsMeteringArea;
    final float zoomFactor;

    public NativeCameraDelegateSettings(Size2 size2, float f2, float f3, float f4, float f5, NativeEdgeEnhancement nativeEdgeEnhancement, boolean z2, TorchState torchState, NativeTonemapCurve nativeTonemapCurve, NativeNoiseReduction nativeNoiseReduction, boolean z3, NativeMacroAfMode nativeMacroAfMode, boolean z4, long j2, long j3, boolean z5, int i2, int i3, float f6, int i4, boolean z6, NativeJsonValue nativeJsonValue, NativePreferredFrameRateRange nativePreferredFrameRateRange) {
        this.frameResolution = size2;
        this.minFrameRate = f2;
        this.maxFrameRate = f3;
        this.zoomFactor = f4;
        this.exposureTargetBias = f5;
        this.edgeEnhancementMode = nativeEdgeEnhancement;
        this.colorCorrection = z2;
        this.torchState = torchState;
        this.toneMappingCurve = nativeTonemapCurve;
        this.noiseReductionMode = nativeNoiseReduction;
        this.zoomAffectsMeteringArea = z3;
        this.macroAutofocusMode = nativeMacroAfMode;
        this.sceneChangeDetection = z4;
        this.exposureDuration = j2;
        this.frameDuration = j3;
        this.disablePostProcessing = z5;
        this.sharpnessStrength = i2;
        this.sensorSensitivity = i3;
        this.stageOneStandbyDuration = f6;
        this.minPreviewShortSide = i4;
        this.enableSensorPixelModeMaximumResolution = z6;
        this.properties = nativeJsonValue;
        this.preferredFrameRateRange = nativePreferredFrameRateRange;
    }

    public boolean getColorCorrection() {
        return this.colorCorrection;
    }

    public boolean getDisablePostProcessing() {
        return this.disablePostProcessing;
    }

    public NativeEdgeEnhancement getEdgeEnhancementMode() {
        return this.edgeEnhancementMode;
    }

    public boolean getEnableSensorPixelModeMaximumResolution() {
        return this.enableSensorPixelModeMaximumResolution;
    }

    public long getExposureDuration() {
        return this.exposureDuration;
    }

    public float getExposureTargetBias() {
        return this.exposureTargetBias;
    }

    public long getFrameDuration() {
        return this.frameDuration;
    }

    public Size2 getFrameResolution() {
        return this.frameResolution;
    }

    public NativeMacroAfMode getMacroAutofocusMode() {
        return this.macroAutofocusMode;
    }

    public float getMaxFrameRate() {
        return this.maxFrameRate;
    }

    public float getMinFrameRate() {
        return this.minFrameRate;
    }

    public int getMinPreviewShortSide() {
        return this.minPreviewShortSide;
    }

    public NativeNoiseReduction getNoiseReductionMode() {
        return this.noiseReductionMode;
    }

    public NativePreferredFrameRateRange getPreferredFrameRateRange() {
        return this.preferredFrameRateRange;
    }

    public NativeJsonValue getProperties() {
        return this.properties;
    }

    public boolean getSceneChangeDetection() {
        return this.sceneChangeDetection;
    }

    public int getSensorSensitivity() {
        return this.sensorSensitivity;
    }

    public int getSharpnessStrength() {
        return this.sharpnessStrength;
    }

    public float getStageOneStandbyDuration() {
        return this.stageOneStandbyDuration;
    }

    public NativeTonemapCurve getToneMappingCurve() {
        return this.toneMappingCurve;
    }

    public TorchState getTorchState() {
        return this.torchState;
    }

    public boolean getZoomAffectsMeteringArea() {
        return this.zoomAffectsMeteringArea;
    }

    public float getZoomFactor() {
        return this.zoomFactor;
    }

    public String toString() {
        return "NativeCameraDelegateSettings{frameResolution=" + this.frameResolution + ",minFrameRate=" + this.minFrameRate + ",maxFrameRate=" + this.maxFrameRate + ",zoomFactor=" + this.zoomFactor + ",exposureTargetBias=" + this.exposureTargetBias + ",edgeEnhancementMode=" + this.edgeEnhancementMode + ",colorCorrection=" + this.colorCorrection + ",torchState=" + this.torchState + ",toneMappingCurve=" + this.toneMappingCurve + ",noiseReductionMode=" + this.noiseReductionMode + ",zoomAffectsMeteringArea=" + this.zoomAffectsMeteringArea + ",macroAutofocusMode=" + this.macroAutofocusMode + ",sceneChangeDetection=" + this.sceneChangeDetection + ",exposureDuration=" + this.exposureDuration + ",frameDuration=" + this.frameDuration + ",disablePostProcessing=" + this.disablePostProcessing + ",sharpnessStrength=" + this.sharpnessStrength + ",sensorSensitivity=" + this.sensorSensitivity + ",stageOneStandbyDuration=" + this.stageOneStandbyDuration + ",minPreviewShortSide=" + this.minPreviewShortSide + ",enableSensorPixelModeMaximumResolution=" + this.enableSensorPixelModeMaximumResolution + ",properties=" + this.properties + ",preferredFrameRateRange=" + this.preferredFrameRateRange + VectorFormat.DEFAULT_SUFFIX;
    }
}
