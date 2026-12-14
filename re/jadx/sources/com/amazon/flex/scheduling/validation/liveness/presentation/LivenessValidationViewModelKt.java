package com.amazon.flex.scheduling.validation.liveness.presentation;

import com.amazon.flex.scheduling.validation.models.LivenessErrorType;
import com.amplifyframework.ui.liveness.model.FaceLivenessDetectionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessValidationViewModel.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toLivenessErrorType", "Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "FlexSchedulingGUI-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LivenessValidationViewModelKt {
    public static final LivenessErrorType toLivenessErrorType(FaceLivenessDetectionException faceLivenessDetectionException) {
        Intrinsics.checkNotNullParameter(faceLivenessDetectionException, "<this>");
        if (faceLivenessDetectionException instanceof FaceLivenessDetectionException.SessionNotFoundException) {
            return LivenessErrorType.SESSION_NOT_FOUND;
        }
        if (faceLivenessDetectionException instanceof FaceLivenessDetectionException.AccessDeniedException) {
            return LivenessErrorType.ACCESS_DENIED;
        }
        if (faceLivenessDetectionException instanceof FaceLivenessDetectionException.UserCancelledException) {
            return LivenessErrorType.USER_CANCELLED;
        }
        if (faceLivenessDetectionException instanceof FaceLivenessDetectionException.SessionTimedOutException) {
            return LivenessErrorType.SESSION_TIMED_OUT;
        }
        if (faceLivenessDetectionException instanceof FaceLivenessDetectionException.CameraPermissionDeniedException) {
            return LivenessErrorType.CAMERA_PERMISSION_DENIED;
        }
        if (faceLivenessDetectionException instanceof FaceLivenessDetectionException.UnsupportedChallengeTypeException) {
            return LivenessErrorType.UNSUPPORTED_CHALLENGE;
        }
        if (faceLivenessDetectionException instanceof FaceLivenessDetectionException.VideoEncodingException) {
            return LivenessErrorType.VIDEO_ENCODING;
        }
        return faceLivenessDetectionException instanceof FaceLivenessDetectionException.VideoMuxingException ? LivenessErrorType.VIDEO_MUXING : LivenessErrorType.UNKNOWN;
    }
}
