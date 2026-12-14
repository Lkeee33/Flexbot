package com.withpersona.sdk2.inquiry.selfie;

import com.withpersona.sdk2.camera.CameraProperties;
import com.withpersona.sdk2.camera.selfie.Pose;
import com.withpersona.sdk2.inquiry.selfie.pose.PoseInfo;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SelfieState.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface CameraState {
    boolean getAutoCaptureSupported();

    CameraProperties getCameraProperties();

    default Pose getCurrentPose() {
        return ((PoseInfo) CollectionsKt___CollectionsKt.first((List) getPosesNeeded())).pose;
    }

    default PoseConfig getCurrentPoseConfig() {
        Pose currentPoseOrNull = getCurrentPoseOrNull();
        if (currentPoseOrNull != null) {
            return getPoseConfigs().getPoseConfig(currentPoseOrNull);
        }
        PoseConfig.INSTANCE.getClass();
        return PoseConfig.Default;
    }

    default PoseInfo getCurrentPoseInfo() {
        return (PoseInfo) CollectionsKt___CollectionsKt.first((List) getPosesNeeded());
    }

    default Pose getCurrentPoseOrNull() {
        PoseInfo poseInfo = (PoseInfo) CollectionsKt___CollectionsKt.firstOrNull((List) getPosesNeeded());
        if (poseInfo != null) {
            return poseInfo.pose;
        }
        return null;
    }

    PoseConfigs getPoseConfigs();

    List<PoseInfo> getPosesNeeded();

    long getStartSelfieTimestamp();

    /* JADX INFO: renamed from: isFlashEnabled */
    boolean getIsFlashEnabled();
}
