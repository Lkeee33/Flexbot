package com.amazon.flex.rabbit.sentinel.statemachine.common;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.UiElementValues;
import com.amazon.flex.rabbit.sentinel.sentinelBuilder.SentinelCache;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SentinelEventConstants.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/common/SentinelEventConstants;", "", "<init>", "()V", "Companion", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelEventConstants {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String takeSelfieTakePhotoButton = "take_selfie_take_photo_button";
    private static final String takeSelfieUsePhotoButton = "take_selfie_use_photo_button";
    private static final String takeSelfieRetakePhotoButton = "take_selfie_retake_photo_button";
    private static final String takeSelfieCallSupportButton = "take_selfie_call_support_button";
    private static final String selfieWithoutFaceDetector = UiElementValues.SELFIE_WITHOUT_FACE_DETECTOR;
    private static final String metricUiElementStationOverrideRefresh = "sentinel_blocking_rejected_refresh_session_override";
    private static final String takeSelfieConfirmationPage = "take_selfie_confirmation_page";
    private static final String takeSelfieFailurePage = "take_selfie_failure_page";
    private static final String takeSelfiePendingPage = "take_selfie_pending_page";
    private static final String selfieSuccessPage = "selfie_success_page";
    private static final String takeSelfiePage = "take_selfie_page";
    private static final String instructionLoadingState = "instruction_loading_state";
    private static final String demoFlowDPWorkflowName = "demo_flow_DP";
    private static final String demoFlowDAWorkflowName = "demo_flow_DA";
    private static final String instantOffersWorkflowName = "instant_offers";
    private static final String waypointCheckInWorkflowName = "waypoint";
    private static final String stationCheckInWorkflowName = "station";
    private static final String pickupWorkflowName = "before_pickup";
    private static final String onDutyDAWorkflowName = SentinelCache.SOURCE_DA_ON_DUTY;
    private static final String postSessionName = SentinelCache.SOURCE_POST_SESSION;
    private static final String operationTypeName = "takeSelfie";
    private static final String sentinelWorkflow = "sentinel";
    private static final String autoSelfieFallbackEvent = "auto_selfie_fallback";
    private static final String autoSelfieFallbackReasonRetry = SentinelCache.FALL_BACK_RETRY;
    private static final String autoSelfieFallbackReasonTimeout = "timeout";
    private static final String blockingWorkflowType = "sentinel_blocking";
    private static final String rejectionPageName = "sentinel_blocking_rejected";
    private static final String stationOverrideUIElement = "sentinel_blocking_rejected_refresh_session_override";
    private static final String rejectionCallSupportUIElement = "sentinel_blocking_rejected_call_support";
    private static final String sessionOverrideRefreshWorkflow = "sentinel_rejected_session_override_request";
    private static final String failureReasonTimeout = "timeout";
    private static final String failureReasonDetached = "router_detached_before_completion";
    private static final String failureReasonUnsafeUploadUrl = "unsafe_upload_url";
    private static final String errorTypeCaptureSessionInterrupted = "errorType_Capture_Session_Interrupted";
    private static final String errorTypeCaptureSessionFailedToStart = "errorType_Capture_Session_Failed_To_Start";
    private static final String errorTypeCaptureSessionOther = "errorType_Capture_Session_Other";
    private static final String errorTypeCaptureFailed = "errorType_Capture_Failed";

    /* JADX INFO: compiled from: SentinelEventConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bK\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0014\u0010\"\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0014\u0010$\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0014\u0010&\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0014\u0010(\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0014\u0010*\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0014\u0010,\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0014\u0010.\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0014\u00100\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0014\u00102\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0014\u00104\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0014\u00106\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0014\u00108\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0014\u0010:\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0014\u0010<\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0014\u0010>\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0014\u0010@\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0014\u0010B\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0014\u0010D\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0014\u0010F\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0014\u0010H\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007R\u0014\u0010J\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0014\u0010L\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0007R\u0014\u0010N\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007¨\u0006P"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/common/SentinelEventConstants$Companion;", "", "<init>", "()V", "takeSelfieTakePhotoButton", "", "getTakeSelfieTakePhotoButton", "()Ljava/lang/String;", "takeSelfieUsePhotoButton", "getTakeSelfieUsePhotoButton", "takeSelfieRetakePhotoButton", "getTakeSelfieRetakePhotoButton", "takeSelfieCallSupportButton", "getTakeSelfieCallSupportButton", "selfieWithoutFaceDetector", "getSelfieWithoutFaceDetector", "metricUiElementStationOverrideRefresh", "getMetricUiElementStationOverrideRefresh", "takeSelfieConfirmationPage", "getTakeSelfieConfirmationPage", "takeSelfieFailurePage", "getTakeSelfieFailurePage", "takeSelfiePendingPage", "getTakeSelfiePendingPage", "selfieSuccessPage", "getSelfieSuccessPage", "takeSelfiePage", "getTakeSelfiePage", "instructionLoadingState", "getInstructionLoadingState", "demoFlowDPWorkflowName", "getDemoFlowDPWorkflowName", "demoFlowDAWorkflowName", "getDemoFlowDAWorkflowName", "instantOffersWorkflowName", "getInstantOffersWorkflowName", "waypointCheckInWorkflowName", "getWaypointCheckInWorkflowName", "stationCheckInWorkflowName", "getStationCheckInWorkflowName", "pickupWorkflowName", "getPickupWorkflowName", "onDutyDAWorkflowName", "getOnDutyDAWorkflowName", "postSessionName", "getPostSessionName", "operationTypeName", "getOperationTypeName", "sentinelWorkflow", "getSentinelWorkflow", "autoSelfieFallbackEvent", "getAutoSelfieFallbackEvent", "autoSelfieFallbackReasonRetry", "getAutoSelfieFallbackReasonRetry", "autoSelfieFallbackReasonTimeout", "getAutoSelfieFallbackReasonTimeout", "blockingWorkflowType", "getBlockingWorkflowType", "rejectionPageName", "getRejectionPageName", "stationOverrideUIElement", "getStationOverrideUIElement", "rejectionCallSupportUIElement", "getRejectionCallSupportUIElement", "sessionOverrideRefreshWorkflow", "getSessionOverrideRefreshWorkflow", "failureReasonTimeout", "getFailureReasonTimeout", "failureReasonDetached", "getFailureReasonDetached", "failureReasonUnsafeUploadUrl", "getFailureReasonUnsafeUploadUrl", "errorTypeCaptureSessionInterrupted", "getErrorTypeCaptureSessionInterrupted", "errorTypeCaptureSessionFailedToStart", "getErrorTypeCaptureSessionFailedToStart", "errorTypeCaptureSessionOther", "getErrorTypeCaptureSessionOther", "errorTypeCaptureFailed", "getErrorTypeCaptureFailed", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getAutoSelfieFallbackEvent() {
            return SentinelEventConstants.autoSelfieFallbackEvent;
        }

        public final String getAutoSelfieFallbackReasonRetry() {
            return SentinelEventConstants.autoSelfieFallbackReasonRetry;
        }

        public final String getAutoSelfieFallbackReasonTimeout() {
            return SentinelEventConstants.autoSelfieFallbackReasonTimeout;
        }

        public final String getBlockingWorkflowType() {
            return SentinelEventConstants.blockingWorkflowType;
        }

        public final String getDemoFlowDAWorkflowName() {
            return SentinelEventConstants.demoFlowDAWorkflowName;
        }

        public final String getDemoFlowDPWorkflowName() {
            return SentinelEventConstants.demoFlowDPWorkflowName;
        }

        public final String getErrorTypeCaptureFailed() {
            return SentinelEventConstants.errorTypeCaptureFailed;
        }

        public final String getErrorTypeCaptureSessionFailedToStart() {
            return SentinelEventConstants.errorTypeCaptureSessionFailedToStart;
        }

        public final String getErrorTypeCaptureSessionInterrupted() {
            return SentinelEventConstants.errorTypeCaptureSessionInterrupted;
        }

        public final String getErrorTypeCaptureSessionOther() {
            return SentinelEventConstants.errorTypeCaptureSessionOther;
        }

        public final String getFailureReasonDetached() {
            return SentinelEventConstants.failureReasonDetached;
        }

        public final String getFailureReasonTimeout() {
            return SentinelEventConstants.failureReasonTimeout;
        }

        public final String getFailureReasonUnsafeUploadUrl() {
            return SentinelEventConstants.failureReasonUnsafeUploadUrl;
        }

        public final String getInstantOffersWorkflowName() {
            return SentinelEventConstants.instantOffersWorkflowName;
        }

        public final String getInstructionLoadingState() {
            return SentinelEventConstants.instructionLoadingState;
        }

        public final String getMetricUiElementStationOverrideRefresh() {
            return SentinelEventConstants.metricUiElementStationOverrideRefresh;
        }

        public final String getOnDutyDAWorkflowName() {
            return SentinelEventConstants.onDutyDAWorkflowName;
        }

        public final String getOperationTypeName() {
            return SentinelEventConstants.operationTypeName;
        }

        public final String getPickupWorkflowName() {
            return SentinelEventConstants.pickupWorkflowName;
        }

        public final String getPostSessionName() {
            return SentinelEventConstants.postSessionName;
        }

        public final String getRejectionCallSupportUIElement() {
            return SentinelEventConstants.rejectionCallSupportUIElement;
        }

        public final String getRejectionPageName() {
            return SentinelEventConstants.rejectionPageName;
        }

        public final String getSelfieSuccessPage() {
            return SentinelEventConstants.selfieSuccessPage;
        }

        public final String getSelfieWithoutFaceDetector() {
            return SentinelEventConstants.selfieWithoutFaceDetector;
        }

        public final String getSentinelWorkflow() {
            return SentinelEventConstants.sentinelWorkflow;
        }

        public final String getSessionOverrideRefreshWorkflow() {
            return SentinelEventConstants.sessionOverrideRefreshWorkflow;
        }

        public final String getStationCheckInWorkflowName() {
            return SentinelEventConstants.stationCheckInWorkflowName;
        }

        public final String getStationOverrideUIElement() {
            return SentinelEventConstants.stationOverrideUIElement;
        }

        public final String getTakeSelfieCallSupportButton() {
            return SentinelEventConstants.takeSelfieCallSupportButton;
        }

        public final String getTakeSelfieConfirmationPage() {
            return SentinelEventConstants.takeSelfieConfirmationPage;
        }

        public final String getTakeSelfieFailurePage() {
            return SentinelEventConstants.takeSelfieFailurePage;
        }

        public final String getTakeSelfiePage() {
            return SentinelEventConstants.takeSelfiePage;
        }

        public final String getTakeSelfiePendingPage() {
            return SentinelEventConstants.takeSelfiePendingPage;
        }

        public final String getTakeSelfieRetakePhotoButton() {
            return SentinelEventConstants.takeSelfieRetakePhotoButton;
        }

        public final String getTakeSelfieTakePhotoButton() {
            return SentinelEventConstants.takeSelfieTakePhotoButton;
        }

        public final String getTakeSelfieUsePhotoButton() {
            return SentinelEventConstants.takeSelfieUsePhotoButton;
        }

        public final String getWaypointCheckInWorkflowName() {
            return SentinelEventConstants.waypointCheckInWorkflowName;
        }
    }
}
