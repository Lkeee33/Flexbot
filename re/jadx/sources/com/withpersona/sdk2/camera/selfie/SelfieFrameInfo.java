package com.withpersona.sdk2.camera.selfie;

import com.withpersona.sdk2.camera.ImageLightCondition;
import com.withpersona.sdk2.camera.SelfiePhoto$Pose;

/* JADX INFO: compiled from: SelfieFrameInfo.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SelfieFrameInfo {
    public final SelfieBrightnessInfo brightnessInfo;
    public final Pose detectedPose;
    public final SelfieError error;
    public final float faceAngleX;
    public final float faceAngleY;
    public final float faceAngleZ;
    public final int facesInFrame;
    public final boolean isFaceCentered;
    public final boolean isFaceTooClose;
    public final boolean isFaceTooFar;
    public final ImageLightCondition lightCondition;
    public final SelfiePhoto$Pose selfiePhoto;

    public SelfieFrameInfo(SelfiePhoto$Pose selfiePhoto$Pose, SelfieError selfieError, int i2, boolean z2, boolean z3, boolean z4, float f2, float f3, float f4, SelfieBrightnessInfo selfieBrightnessInfo, Pose pose, ImageLightCondition imageLightCondition) {
        this.selfiePhoto = selfiePhoto$Pose;
        this.error = selfieError;
        this.facesInFrame = i2;
        this.isFaceTooClose = z2;
        this.isFaceTooFar = z3;
        this.isFaceCentered = z4;
        this.faceAngleY = f2;
        this.faceAngleX = f3;
        this.faceAngleZ = f4;
        this.brightnessInfo = selfieBrightnessInfo;
        this.detectedPose = pose;
        this.lightCondition = imageLightCondition;
    }
}
