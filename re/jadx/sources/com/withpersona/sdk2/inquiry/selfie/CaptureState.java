package com.withpersona.sdk2.inquiry.selfie;

/* JADX INFO: compiled from: SelfieState.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface CaptureState extends CameraState {
    default boolean getManualCaptureEnabled() {
        PoseConfig currentPoseConfig = getCurrentPoseConfig();
        if (!getAutoCaptureSupported() || currentPoseConfig.manualCaptureEnabled) {
            return (getAutoCaptureSupported() && currentPoseConfig.autoCaptureEnabled && System.currentTimeMillis() - getStartCaptureTimestamp() <= currentPoseConfig.manualCaptureDelayMs) ? false : true;
        }
        return false;
    }

    long getStartCaptureTimestamp();
}
