package com.amplifyframework.predictions.aws.models;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.predictions.models.FaceLivenessSessionChallenge;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceTargetChallenge.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J@\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÀ\u0001¢\u0006\u0002\b\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/amplifyframework/predictions/aws/models/FaceTargetChallenge;", "Lcom/amplifyframework/predictions/models/FaceLivenessSessionChallenge;", "targetWidth", "", "targetHeight", "targetCenterX", "targetCenterY", "faceTargetMatching", "Lcom/amplifyframework/predictions/aws/models/FaceTargetMatchingParameters;", "<init>", "(FFFFLcom/amplifyframework/predictions/aws/models/FaceTargetMatchingParameters;)V", "getTargetWidth", "()F", "getTargetHeight", "getTargetCenterX", "getTargetCenterY", "getFaceTargetMatching", "()Lcom/amplifyframework/predictions/aws/models/FaceTargetMatchingParameters;", "component1", "component2", "component3", "component4", "component5", "copy", "copy$aws_predictions_release", "equals", "", "other", "", "hashCode", "", "toString", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class FaceTargetChallenge implements FaceLivenessSessionChallenge {
    private final FaceTargetMatchingParameters faceTargetMatching;
    private final float targetCenterX;
    private final float targetCenterY;
    private final float targetHeight;
    private final float targetWidth;

    public FaceTargetChallenge(float f2, float f3, float f4, float f5, FaceTargetMatchingParameters faceTargetMatching) {
        Intrinsics.checkNotNullParameter(faceTargetMatching, "faceTargetMatching");
        this.targetWidth = f2;
        this.targetHeight = f3;
        this.targetCenterX = f4;
        this.targetCenterY = f5;
        this.faceTargetMatching = faceTargetMatching;
    }

    public static /* synthetic */ FaceTargetChallenge copy$aws_predictions_release$default(FaceTargetChallenge faceTargetChallenge, float f2, float f3, float f4, float f5, FaceTargetMatchingParameters faceTargetMatchingParameters, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = faceTargetChallenge.targetWidth;
        }
        if ((i2 & 2) != 0) {
            f3 = faceTargetChallenge.targetHeight;
        }
        if ((i2 & 4) != 0) {
            f4 = faceTargetChallenge.targetCenterX;
        }
        if ((i2 & 8) != 0) {
            f5 = faceTargetChallenge.targetCenterY;
        }
        if ((i2 & 16) != 0) {
            faceTargetMatchingParameters = faceTargetChallenge.faceTargetMatching;
        }
        FaceTargetMatchingParameters faceTargetMatchingParameters2 = faceTargetMatchingParameters;
        float f6 = f4;
        return faceTargetChallenge.copy$aws_predictions_release(f2, f3, f6, f5, faceTargetMatchingParameters2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTargetWidth() {
        return this.targetWidth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTargetHeight() {
        return this.targetHeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTargetCenterX() {
        return this.targetCenterX;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTargetCenterY() {
        return this.targetCenterY;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FaceTargetMatchingParameters getFaceTargetMatching() {
        return this.faceTargetMatching;
    }

    public final FaceTargetChallenge copy$aws_predictions_release(float targetWidth, float targetHeight, float targetCenterX, float targetCenterY, FaceTargetMatchingParameters faceTargetMatching) {
        Intrinsics.checkNotNullParameter(faceTargetMatching, "faceTargetMatching");
        return new FaceTargetChallenge(targetWidth, targetHeight, targetCenterX, targetCenterY, faceTargetMatching);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaceTargetChallenge)) {
            return false;
        }
        FaceTargetChallenge faceTargetChallenge = (FaceTargetChallenge) other;
        return Float.compare(this.targetWidth, faceTargetChallenge.targetWidth) == 0 && Float.compare(this.targetHeight, faceTargetChallenge.targetHeight) == 0 && Float.compare(this.targetCenterX, faceTargetChallenge.targetCenterX) == 0 && Float.compare(this.targetCenterY, faceTargetChallenge.targetCenterY) == 0 && Intrinsics.areEqual(this.faceTargetMatching, faceTargetChallenge.faceTargetMatching);
    }

    public final FaceTargetMatchingParameters getFaceTargetMatching() {
        return this.faceTargetMatching;
    }

    public final float getTargetCenterX() {
        return this.targetCenterX;
    }

    public final float getTargetCenterY() {
        return this.targetCenterY;
    }

    public final float getTargetHeight() {
        return this.targetHeight;
    }

    public final float getTargetWidth() {
        return this.targetWidth;
    }

    public int hashCode() {
        return this.faceTargetMatching.hashCode() + MetricSchema$$ExternalSyntheticOutline1.m(this.targetCenterY, MetricSchema$$ExternalSyntheticOutline1.m(this.targetCenterX, MetricSchema$$ExternalSyntheticOutline1.m(this.targetHeight, Float.hashCode(this.targetWidth) * 31, 31), 31), 31);
    }

    public String toString() {
        float f2 = this.targetWidth;
        float f3 = this.targetHeight;
        float f4 = this.targetCenterX;
        float f5 = this.targetCenterY;
        FaceTargetMatchingParameters faceTargetMatchingParameters = this.faceTargetMatching;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("FaceTargetChallenge(targetWidth=", f2, ", targetHeight=", f3, ", targetCenterX=");
        GraphLocation$$ExternalSyntheticOutline0.m(sbM, f4, ", targetCenterY=", f5, ", faceTargetMatching=");
        sbM.append(faceTargetMatchingParameters);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
