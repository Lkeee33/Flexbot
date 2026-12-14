package com.amplifyframework.predictions.aws.models;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: FaceTargetMatchingParameters.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BY\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003Jr\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÀ\u0001¢\u0006\u0002\b'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\rHÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lcom/amplifyframework/predictions/aws/models/FaceTargetMatchingParameters;", "", "targetIouThreshold", "", "targetIouWidthThreshold", "targetIouHeightThreshold", "targetHeightWidthRatio", "faceDetectionThreshold", "faceIouWidthThreshold", "faceIouHeightThreshold", "faceDistanceThreshold", "faceDistanceThresholdMin", "ovalFitTimeout", "", "<init>", "(FFFFFFFFFI)V", "getTargetIouThreshold", "()F", "getTargetIouWidthThreshold", "getTargetIouHeightThreshold", "getTargetHeightWidthRatio", "getFaceDetectionThreshold", "getFaceIouWidthThreshold", "getFaceIouHeightThreshold", "getFaceDistanceThreshold", "getFaceDistanceThresholdMin", "getOvalFitTimeout", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "copy$aws_predictions_release", "equals", "", "other", "hashCode", "toString", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class FaceTargetMatchingParameters {
    private final float faceDetectionThreshold;
    private final float faceDistanceThreshold;
    private final float faceDistanceThresholdMin;
    private final float faceIouHeightThreshold;
    private final float faceIouWidthThreshold;
    private final int ovalFitTimeout;
    private final float targetHeightWidthRatio;
    private final float targetIouHeightThreshold;
    private final float targetIouThreshold;
    private final float targetIouWidthThreshold;

    public FaceTargetMatchingParameters(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, int i2) {
        this.targetIouThreshold = f2;
        this.targetIouWidthThreshold = f3;
        this.targetIouHeightThreshold = f4;
        this.targetHeightWidthRatio = f5;
        this.faceDetectionThreshold = f6;
        this.faceIouWidthThreshold = f7;
        this.faceIouHeightThreshold = f8;
        this.faceDistanceThreshold = f9;
        this.faceDistanceThresholdMin = f10;
        this.ovalFitTimeout = i2;
    }

    public static /* synthetic */ FaceTargetMatchingParameters copy$aws_predictions_release$default(FaceTargetMatchingParameters faceTargetMatchingParameters, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f2 = faceTargetMatchingParameters.targetIouThreshold;
        }
        if ((i3 & 2) != 0) {
            f3 = faceTargetMatchingParameters.targetIouWidthThreshold;
        }
        if ((i3 & 4) != 0) {
            f4 = faceTargetMatchingParameters.targetIouHeightThreshold;
        }
        if ((i3 & 8) != 0) {
            f5 = faceTargetMatchingParameters.targetHeightWidthRatio;
        }
        if ((i3 & 16) != 0) {
            f6 = faceTargetMatchingParameters.faceDetectionThreshold;
        }
        if ((i3 & 32) != 0) {
            f7 = faceTargetMatchingParameters.faceIouWidthThreshold;
        }
        if ((i3 & 64) != 0) {
            f8 = faceTargetMatchingParameters.faceIouHeightThreshold;
        }
        if ((i3 & 128) != 0) {
            f9 = faceTargetMatchingParameters.faceDistanceThreshold;
        }
        if ((i3 & 256) != 0) {
            f10 = faceTargetMatchingParameters.faceDistanceThresholdMin;
        }
        if ((i3 & 512) != 0) {
            i2 = faceTargetMatchingParameters.ovalFitTimeout;
        }
        float f11 = f10;
        int i4 = i2;
        float f12 = f8;
        float f13 = f9;
        float f14 = f6;
        float f15 = f7;
        return faceTargetMatchingParameters.copy$aws_predictions_release(f2, f3, f4, f5, f14, f15, f12, f13, f11, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTargetIouThreshold() {
        return this.targetIouThreshold;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getOvalFitTimeout() {
        return this.ovalFitTimeout;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTargetIouWidthThreshold() {
        return this.targetIouWidthThreshold;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTargetIouHeightThreshold() {
        return this.targetIouHeightThreshold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTargetHeightWidthRatio() {
        return this.targetHeightWidthRatio;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getFaceDetectionThreshold() {
        return this.faceDetectionThreshold;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getFaceIouWidthThreshold() {
        return this.faceIouWidthThreshold;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getFaceIouHeightThreshold() {
        return this.faceIouHeightThreshold;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getFaceDistanceThreshold() {
        return this.faceDistanceThreshold;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getFaceDistanceThresholdMin() {
        return this.faceDistanceThresholdMin;
    }

    public final FaceTargetMatchingParameters copy$aws_predictions_release(float targetIouThreshold, float targetIouWidthThreshold, float targetIouHeightThreshold, float targetHeightWidthRatio, float faceDetectionThreshold, float faceIouWidthThreshold, float faceIouHeightThreshold, float faceDistanceThreshold, float faceDistanceThresholdMin, int ovalFitTimeout) {
        return new FaceTargetMatchingParameters(targetIouThreshold, targetIouWidthThreshold, targetIouHeightThreshold, targetHeightWidthRatio, faceDetectionThreshold, faceIouWidthThreshold, faceIouHeightThreshold, faceDistanceThreshold, faceDistanceThresholdMin, ovalFitTimeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaceTargetMatchingParameters)) {
            return false;
        }
        FaceTargetMatchingParameters faceTargetMatchingParameters = (FaceTargetMatchingParameters) other;
        return Float.compare(this.targetIouThreshold, faceTargetMatchingParameters.targetIouThreshold) == 0 && Float.compare(this.targetIouWidthThreshold, faceTargetMatchingParameters.targetIouWidthThreshold) == 0 && Float.compare(this.targetIouHeightThreshold, faceTargetMatchingParameters.targetIouHeightThreshold) == 0 && Float.compare(this.targetHeightWidthRatio, faceTargetMatchingParameters.targetHeightWidthRatio) == 0 && Float.compare(this.faceDetectionThreshold, faceTargetMatchingParameters.faceDetectionThreshold) == 0 && Float.compare(this.faceIouWidthThreshold, faceTargetMatchingParameters.faceIouWidthThreshold) == 0 && Float.compare(this.faceIouHeightThreshold, faceTargetMatchingParameters.faceIouHeightThreshold) == 0 && Float.compare(this.faceDistanceThreshold, faceTargetMatchingParameters.faceDistanceThreshold) == 0 && Float.compare(this.faceDistanceThresholdMin, faceTargetMatchingParameters.faceDistanceThresholdMin) == 0 && this.ovalFitTimeout == faceTargetMatchingParameters.ovalFitTimeout;
    }

    public final float getFaceDetectionThreshold() {
        return this.faceDetectionThreshold;
    }

    public final float getFaceDistanceThreshold() {
        return this.faceDistanceThreshold;
    }

    public final float getFaceDistanceThresholdMin() {
        return this.faceDistanceThresholdMin;
    }

    public final float getFaceIouHeightThreshold() {
        return this.faceIouHeightThreshold;
    }

    public final float getFaceIouWidthThreshold() {
        return this.faceIouWidthThreshold;
    }

    public final int getOvalFitTimeout() {
        return this.ovalFitTimeout;
    }

    public final float getTargetHeightWidthRatio() {
        return this.targetHeightWidthRatio;
    }

    public final float getTargetIouHeightThreshold() {
        return this.targetIouHeightThreshold;
    }

    public final float getTargetIouThreshold() {
        return this.targetIouThreshold;
    }

    public final float getTargetIouWidthThreshold() {
        return this.targetIouWidthThreshold;
    }

    public int hashCode() {
        return Integer.hashCode(this.ovalFitTimeout) + MetricSchema$$ExternalSyntheticOutline1.m(this.faceDistanceThresholdMin, MetricSchema$$ExternalSyntheticOutline1.m(this.faceDistanceThreshold, MetricSchema$$ExternalSyntheticOutline1.m(this.faceIouHeightThreshold, MetricSchema$$ExternalSyntheticOutline1.m(this.faceIouWidthThreshold, MetricSchema$$ExternalSyntheticOutline1.m(this.faceDetectionThreshold, MetricSchema$$ExternalSyntheticOutline1.m(this.targetHeightWidthRatio, MetricSchema$$ExternalSyntheticOutline1.m(this.targetIouHeightThreshold, MetricSchema$$ExternalSyntheticOutline1.m(this.targetIouWidthThreshold, Float.hashCode(this.targetIouThreshold) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        float f2 = this.targetIouThreshold;
        float f3 = this.targetIouWidthThreshold;
        float f4 = this.targetIouHeightThreshold;
        float f5 = this.targetHeightWidthRatio;
        float f6 = this.faceDetectionThreshold;
        float f7 = this.faceIouWidthThreshold;
        float f8 = this.faceIouHeightThreshold;
        float f9 = this.faceDistanceThreshold;
        float f10 = this.faceDistanceThresholdMin;
        int i2 = this.ovalFitTimeout;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("FaceTargetMatchingParameters(targetIouThreshold=", f2, ", targetIouWidthThreshold=", f3, ", targetIouHeightThreshold=");
        GraphLocation$$ExternalSyntheticOutline0.m(sbM, f4, ", targetHeightWidthRatio=", f5, ", faceDetectionThreshold=");
        GraphLocation$$ExternalSyntheticOutline0.m(sbM, f6, ", faceIouWidthThreshold=", f7, ", faceIouHeightThreshold=");
        GraphLocation$$ExternalSyntheticOutline0.m(sbM, f8, ", faceDistanceThreshold=", f9, ", faceDistanceThresholdMin=");
        sbM.append(f10);
        sbM.append(", ovalFitTimeout=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
