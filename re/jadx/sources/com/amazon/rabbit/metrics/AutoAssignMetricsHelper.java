package com.amazon.rabbit.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignMetricsHelper.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u0000 *2\u00020\u0001:\u0004*+,-J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u001c\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003H&J-\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0007H&J\b\u0010\u0017\u001a\u00020\u0007H&J\b\u0010\u0018\u001a\u00020\u0007H&J\b\u0010\u0019\u001a\u00020\u0007H&J\b\u0010\u001a\u001a\u00020\u0007H&J\u0012\u0010\u001b\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u001eH&J\u0018\u0010\u001f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0003H&J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0003H&J$\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0003H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/metrics/AutoAssignMetricsHelper;", "Lcom/amazon/rabbit/metrics/RouteAssignmentMetricsRecorder;", "currentWorkScheduleId", "", "getCurrentWorkScheduleId", "()Ljava/lang/String;", "recordUserStartedWorkflowMetric", "", "pickupType", "recordCompletionMetric", "success", "", "error", "recordMessageBusFailure", "recordWorkflowUpdatedMetric", "methodType", "location", "duration", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getWaitingDuration", "()Ljava/lang/Long;", "recordAutoAssignDeterminedMetric", "recordWaitingForInitialAssignmentMetric", "recordMatchingYouWithARouteMetric", "recordNewRouteUnassignedMetric", "recordNewStartWaitingMetric", "recordRouteReadyMetric", "subType", "getNoWorkAvailableMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "recordRouteConfirmationAttempt", "packageBarcode", "recordTappedUIEvent", "uiName", "recordPageStartedEvent", "pageName", "recordPageFinishedEvent", "recordAppWorkEligiblityUpdateNetworkCall", "operationType", "actionSource", "errorType", "Companion", "SUBTYPE", "UIELEMENT", "PAGE", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AutoAssignMetricsHelper extends RouteAssignmentMetricsRecorder {
    public static final String ASSIGNING_YOUR_ROUTE_METHOD_TYPE = "ASSIGNING_YOUR_ROUTE";
    public static final String AUTO_ASSIGN_PICKUP_TYPE = "AUTOMATIC_ASSIGNMENT";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String MESSAGE_BUS_FETCH = "MESSAGE_BUS_FETCH";
    public static final String ROUTE_DELAYED_METHOD_TYPE = "ROUTE_DELAYED";
    public static final String ROUTE_READY_METHOD_TYPE = "ROUTE_READY";
    public static final String ROUTE_UNASSIGNED_METHOD_TYPE = "ROUTE_UNASSIGNED";
    public static final String ROUTE_WAITING_METHOD_TYPE = "WAIT_FOR_ASSIGNMENT";
    public static final String SCAN_TYPE_CONFIRM = "AUTOMATIC_ASSIGNMENT_CONFIRMATION";

    /* JADX INFO: compiled from: AutoAssignMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/metrics/AutoAssignMetricsHelper$Companion;", "", "<init>", "()V", "ROUTE_READY_METHOD_TYPE", "", "ROUTE_DELAYED_METHOD_TYPE", "ROUTE_UNASSIGNED_METHOD_TYPE", "ROUTE_WAITING_METHOD_TYPE", "ASSIGNING_YOUR_ROUTE_METHOD_TYPE", "AUTO_ASSIGN_PICKUP_TYPE", "MESSAGE_BUS_FETCH", "SCAN_TYPE_CONFIRM", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ASSIGNING_YOUR_ROUTE_METHOD_TYPE = "ASSIGNING_YOUR_ROUTE";
        public static final String AUTO_ASSIGN_PICKUP_TYPE = "AUTOMATIC_ASSIGNMENT";
        public static final String MESSAGE_BUS_FETCH = "MESSAGE_BUS_FETCH";
        public static final String ROUTE_DELAYED_METHOD_TYPE = "ROUTE_DELAYED";
        public static final String ROUTE_READY_METHOD_TYPE = "ROUTE_READY";
        public static final String ROUTE_UNASSIGNED_METHOD_TYPE = "ROUTE_UNASSIGNED";
        public static final String ROUTE_WAITING_METHOD_TYPE = "WAIT_FOR_ASSIGNMENT";
        public static final String SCAN_TYPE_CONFIRM = "AUTOMATIC_ASSIGNMENT_CONFIRMATION";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AutoAssignMetricsHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void recordWorkOfferOrWorkOfferExpiredNotificationReceived(AutoAssignMetricsHelper autoAssignMetricsHelper, String notificationType, String str, String str2, String str3, String offerExpiryTimestamp) {
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            Intrinsics.checkNotNullParameter(offerExpiryTimestamp, "offerExpiryTimestamp");
            AutoAssignMetricsHelper.super.recordWorkOfferOrWorkOfferExpiredNotificationReceived(notificationType, str, str2, str3, offerExpiryTimestamp);
        }
    }

    /* JADX INFO: compiled from: AutoAssignMetricsHelper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/metrics/AutoAssignMetricsHelper$PAGE;", "", "<init>", "()V", "PICKUP_OVERVIEW", "", "PACKAGE_LIST_OVERVIEW", "GROCERY_SCAN", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PAGE {
        public static final int $stable = 0;
        public static final String GROCERY_SCAN = "GroceryScanView";
        public static final PAGE INSTANCE = new PAGE();
        public static final String PACKAGE_LIST_OVERVIEW = "PackageListOverview";
        public static final String PICKUP_OVERVIEW = "PickupOverview";

        private PAGE() {
        }
    }

    /* JADX INFO: compiled from: AutoAssignMetricsHelper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/metrics/AutoAssignMetricsHelper$SUBTYPE;", "", "<init>", "()V", "COMMINGLED", "", "SSD", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SUBTYPE {
        public static final int $stable = 0;
        public static final String COMMINGLED = "COMMINGLED";
        public static final SUBTYPE INSTANCE = new SUBTYPE();
        public static final String SSD = "SSD";

        private SUBTYPE() {
        }
    }

    /* JADX INFO: compiled from: AutoAssignMetricsHelper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/metrics/AutoAssignMetricsHelper$UIELEMENT;", "", "<init>", "()V", "CONTINUE", "", UIELEMENT.PACKAGE_LIST_OVERVIEW_CONTINUE, UIELEMENT.ROUTE_OVERVIEW_VIEW_PICKUP, "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UIELEMENT {
        public static final int $stable = 0;
        public static final String CONTINUE = "CONTINUE";
        public static final UIELEMENT INSTANCE = new UIELEMENT();
        public static final String PACKAGE_LIST_OVERVIEW_CONTINUE = "PACKAGE_LIST_OVERVIEW_CONTINUE";
        public static final String ROUTE_OVERVIEW_VIEW_PICKUP = "ROUTE_OVERVIEW_VIEW_PICKUP";

        private UIELEMENT() {
        }
    }

    static /* synthetic */ void recordCompletionMetric$default(AutoAssignMetricsHelper autoAssignMetricsHelper, boolean z2, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordCompletionMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        autoAssignMetricsHelper.recordCompletionMetric(z2, str);
    }

    static /* synthetic */ void recordMessageBusFailure$default(AutoAssignMetricsHelper autoAssignMetricsHelper, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordMessageBusFailure");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        autoAssignMetricsHelper.recordMessageBusFailure(str);
    }

    static /* synthetic */ void recordWorkflowUpdatedMetric$default(AutoAssignMetricsHelper autoAssignMetricsHelper, String str, String str2, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordWorkflowUpdatedMetric");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        autoAssignMetricsHelper.recordWorkflowUpdatedMetric(str, str2, l2);
    }

    String getCurrentWorkScheduleId();

    RabbitMetric getNoWorkAvailableMetric();

    Long getWaitingDuration();

    void recordAppWorkEligiblityUpdateNetworkCall(String operationType, String actionSource, String errorType);

    void recordAutoAssignDeterminedMetric();

    void recordCompletionMetric(boolean success, String error);

    void recordMatchingYouWithARouteMetric();

    void recordMessageBusFailure(String error);

    void recordNewRouteUnassignedMetric();

    void recordNewStartWaitingMetric();

    void recordPageFinishedEvent(String pageName);

    void recordPageStartedEvent(String pageName);

    void recordRouteConfirmationAttempt(boolean success, String packageBarcode);

    void recordRouteReadyMetric(String location);

    void recordRouteReadyMetric(String location, String subType);

    void recordTappedUIEvent(String uiName);

    void recordUserStartedWorkflowMetric(String pickupType);

    void recordWaitingForInitialAssignmentMetric();

    void recordWorkflowUpdatedMetric(String methodType, String location, Long duration);
}
