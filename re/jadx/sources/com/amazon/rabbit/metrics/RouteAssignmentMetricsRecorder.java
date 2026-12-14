package com.amazon.rabbit.metrics;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations;
import com.amazon.rabbit.unifiedautoassign.displayuserprogress.ProgressType;
import com.amazon.rabbit.unifiedautoassign.presentoffer.OfferDetailsResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentMetricsRecorder.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J5\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\fJ(\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J(\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J0\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J*\u0010 \u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J*\u0010!\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J,\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&JQ\u0010&\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010*J0\u0010+\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0005H&J.\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.2\b\u0010(\u001a\u0004\u0018\u00010\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\b\u0010(\u001a\u0004\u0018\u00010\u0005H&J\"\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u0002042\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u00105\u001a\u00020\u000bH&J$\u00106\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J\u001c\u00107\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J$\u00108\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J\u0010\u00109\u001a\u00020:2\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010;\u001a\u00020\u00032\b\u0010<\u001a\u0004\u0018\u00010\u0005H&J$\u0010=\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J6\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010@\u001a\u00020\u0005H\u0016JE\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010@\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0002\u0010AJ6\u0010B\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010@\u001a\u00020\u0005H&J\u001c\u0010C\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010D\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&J$\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0005H&J\b\u0010H\u001a\u00020\u0003H&J\b\u0010I\u001a\u00020\u0003H&J\u0010\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0014H&J\b\u0010L\u001a\u00020\u0003H&J\u0018\u0010M\u001a\u00020\u00032\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0014H&J\u0018\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010R\u001a\u00020SH&¨\u0006TÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/metrics/RouteAssignmentMetricsRecorder;", "", "recordUserStartedWorkflowMetric", "", "pickupType", "", "subType", "recordWorkflowUpdatedMetric", "methodType", "location", "duration", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "recordTappedUIEvent", "uiName", "recordPageEvent", "pageName", MetricsConstants.DESCRIPTION, "recordRouteConfirmationAttempt", "success", "", "packageBarcode", "unparsedBarcode", "recordCompletionMetric", "error", "routeId", "recordAWFMessageCallerStarted", "topicName", "sessionId", "scheduleId", "recordAWFCachedResponseExists", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "recordAWFRespondsWithPickupTypeForCurrentSchedule", "recordAWFFailsToRespondWithConfigForCurrentSchedule", "recordDisplayProgressScreenTypeStartOrFinish", "progressType", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/ProgressType;", "isStart", "recordNewWorkOfferMessageReceipt", "stopTime", Extras.INSTANT_OFFER_ID, "errorType", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "recordWorkOfferPushNotificationSent", "recordWorkOfferPresentationResult", "workflowType", "Lcom/amazon/rabbit/unifiedautoassign/presentoffer/OfferDetailsResult;", "recordWorkOfferLaunchDecision", "decision", "Lcom/amazon/rabbit/metrics/WorkOfferLaunchDecision;", "recordWorkOfferArrivedExpired", "channel", "Lcom/amazon/rabbit/metrics/WorkOfferArrivalChannel;", "expiredByMillis", "recordRouteReadyScreenStartOrFinish", "recordStartPickupButtonPressed", "recordWorkEligibilityBlockedScreenStartOrFinish", "getNoWorkAvailableMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "recordSessionDischargeNotification", "paymentType", "recordSessionDischargeModalShown", "recordWorkOfferOrWorkOfferExpiredNotificationReceived", "notificationType", "offerExpiryTimestamp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "recordWorkOfferOrWorkOfferExpiredNotificationPublished", "recordSessionWorkEligibilityUpdateNotificationReceived", "recordSessionBlockedNotificationPublished", "recordSessionWorkEligbilityUpdateNetworkCallMade", "operationType", "actionSource", "recordOrchestratorStartedWithNullOnDutySessionScope", "recordOrchestratorFoundNullSessionRedirectedToHomePage", "recordUnifiedPickupMode", "isHybrid", "recordUnifiedPickupRootFragmentLoaded", "recordPickupStateMachineLaunched", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "isBric", "recordFirstDeliveryAddressAvailability", "addressFound", "stopCount", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteAssignmentMetricsRecorder {

    /* JADX INFO: compiled from: RouteAssignmentMetricsRecorder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void recordWorkOfferOrWorkOfferExpiredNotificationReceived(RouteAssignmentMetricsRecorder routeAssignmentMetricsRecorder, String notificationType, String str, String str2, String str3, String offerExpiryTimestamp) {
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            Intrinsics.checkNotNullParameter(offerExpiryTimestamp, "offerExpiryTimestamp");
            RouteAssignmentMetricsRecorder.super.recordWorkOfferOrWorkOfferExpiredNotificationReceived(notificationType, str, str2, str3, offerExpiryTimestamp);
        }
    }

    static /* synthetic */ void recordAWFCachedResponseExists$default(RouteAssignmentMetricsRecorder routeAssignmentMetricsRecorder, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAWFCachedResponseExists");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        routeAssignmentMetricsRecorder.recordAWFCachedResponseExists(assignWorkflowServiceWorkflowType, str, str2);
    }

    static /* synthetic */ void recordAWFMessageCallerStarted$default(RouteAssignmentMetricsRecorder routeAssignmentMetricsRecorder, String str, String str2, String str3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAWFMessageCallerStarted");
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        routeAssignmentMetricsRecorder.recordAWFMessageCallerStarted(str, str2, str3);
    }

    static /* synthetic */ void recordCompletionMetric$default(RouteAssignmentMetricsRecorder routeAssignmentMetricsRecorder, boolean z2, String str, String str2, String str3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordCompletionMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        routeAssignmentMetricsRecorder.recordCompletionMetric(z2, str, str2, str3);
    }

    static /* synthetic */ void recordNewWorkOfferMessageReceipt$default(RouteAssignmentMetricsRecorder routeAssignmentMetricsRecorder, String str, Long l2, String str2, boolean z2, String str3, String str4, String str5, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordNewWorkOfferMessageReceipt");
        }
        routeAssignmentMetricsRecorder.recordNewWorkOfferMessageReceipt(str, l2, str2, z2, str3, str4, (i2 & 64) != 0 ? null : str5);
    }

    static /* synthetic */ void recordWorkOfferPushNotificationSent$default(RouteAssignmentMetricsRecorder routeAssignmentMetricsRecorder, String str, String str2, String str3, String str4, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordWorkOfferPushNotificationSent");
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        routeAssignmentMetricsRecorder.recordWorkOfferPushNotificationSent(str, str2, str3, str4);
    }

    static /* synthetic */ void recordWorkflowUpdatedMetric$default(RouteAssignmentMetricsRecorder routeAssignmentMetricsRecorder, String str, String str2, String str3, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordWorkflowUpdatedMetric");
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            l2 = null;
        }
        routeAssignmentMetricsRecorder.recordWorkflowUpdatedMetric(str, str2, str3, l2);
    }

    RabbitMetric getNoWorkAvailableMetric(String subType);

    void recordAWFCachedResponseExists(AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType pickupType, String sessionId, String scheduleId);

    void recordAWFFailsToRespondWithConfigForCurrentSchedule(String topicName, String error, String sessionId, String scheduleId);

    void recordAWFMessageCallerStarted(String topicName, String sessionId, String scheduleId);

    void recordAWFRespondsWithPickupTypeForCurrentSchedule(String topicName, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType pickupType, String sessionId, String scheduleId);

    void recordCompletionMetric(boolean success, String error, String subType, String routeId);

    void recordDisplayProgressScreenTypeStartOrFinish(ProgressType progressType, boolean isStart, String sessionId, String scheduleId);

    void recordFirstDeliveryAddressAvailability(boolean addressFound, int stopCount);

    void recordNewWorkOfferMessageReceipt(String topicName, Long stopTime, String offerId, boolean success, String sessionId, String scheduleId, String errorType);

    void recordOrchestratorFoundNullSessionRedirectedToHomePage();

    void recordOrchestratorStartedWithNullOnDutySessionScope();

    void recordPageEvent(String pageName, String description, String subType);

    void recordPickupStateMachineLaunched(String stateMachineName, boolean isBric);

    void recordRouteConfirmationAttempt(boolean success, String packageBarcode, String subType);

    void recordRouteConfirmationAttempt(boolean success, String packageBarcode, String unparsedBarcode, String subType);

    void recordRouteReadyScreenStartOrFinish(boolean isStart, String sessionId, String scheduleId);

    void recordSessionBlockedNotificationPublished(String sessionId, String scheduleId);

    void recordSessionDischargeModalShown(String description, String sessionId, String scheduleId);

    void recordSessionDischargeNotification(String paymentType);

    void recordSessionWorkEligbilityUpdateNetworkCallMade(String operationType, String actionSource, String errorType);

    void recordSessionWorkEligibilityUpdateNotificationReceived(String sessionId, String scheduleId);

    void recordStartPickupButtonPressed(String sessionId, String scheduleId);

    void recordTappedUIEvent(String uiName, String subType);

    void recordTappedUIEvent(String uiName, String methodType, String subType);

    void recordTappedUIEvent(String pickupType, String uiName, String methodType, String subType);

    void recordUnifiedPickupMode(boolean isHybrid);

    void recordUnifiedPickupRootFragmentLoaded();

    void recordUserStartedWorkflowMetric(String pickupType, String subType);

    void recordWorkEligibilityBlockedScreenStartOrFinish(boolean isStart, String sessionId, String scheduleId);

    void recordWorkOfferArrivedExpired(WorkOfferArrivalChannel channel, String offerId, long expiredByMillis);

    void recordWorkOfferLaunchDecision(WorkOfferLaunchDecision decision, String offerId);

    void recordWorkOfferOrWorkOfferExpiredNotificationPublished(String notificationType, String sessionId, String scheduleId, String offerId, String offerExpiryTimestamp);

    default void recordWorkOfferOrWorkOfferExpiredNotificationReceived(String notificationType, String sessionId, String scheduleId, String offerId, String offerExpiryTimestamp) {
        Intrinsics.checkNotNullParameter(notificationType, "notificationType");
        Intrinsics.checkNotNullParameter(offerExpiryTimestamp, "offerExpiryTimestamp");
        recordWorkOfferOrWorkOfferExpiredNotificationReceived(notificationType, sessionId, scheduleId, offerId, offerExpiryTimestamp, null);
    }

    void recordWorkOfferOrWorkOfferExpiredNotificationReceived(String notificationType, String sessionId, String scheduleId, String offerId, String offerExpiryTimestamp, Boolean success);

    void recordWorkOfferPresentationResult(OfferDetailsResult workflowType, String offerId, String sessionId, String scheduleId);

    void recordWorkOfferPushNotificationSent(String topicName, String sessionId, String scheduleId, String offerId);

    void recordWorkflowUpdatedMetric(String methodType, String subType, String location, Long duration);
}
