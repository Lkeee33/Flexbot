package com.amazon.rabbit.routeassignment.business;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteAssignmentRequirement.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u001a\u001bJ\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u001a\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\nH&J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0013\u001a\u00020\u0014H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement;", "", "getExecutionState", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState;", "getRouteData", "Lcom/amazon/rabbit/routeassignment/business/RouteData;", "getEntryActivity", "Ljava/lang/Class;", "Landroid/app/Activity;", "mustClearAssignment", "", "clearRoute", "launchEntryActivity", "", "context", "Landroid/content/Context;", "launchRequirementFetchActivity", "readyForPickup", "launchRouteUnassignedActivity", "getNoAvailableRouteLayoutResource", "", "getNoWorkAvailableMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "executeRouteAssignmentCompletionTasks", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$AssignmentCompletionCallback;", "AssignmentCompletionCallback", "RouteCompletionError", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteAssignmentRequirement {

    /* JADX INFO: compiled from: RouteAssignmentRequirement.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$AssignmentCompletionCallback;", "", "onAssignmentCompleted", "", "completionError", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface AssignmentCompletionCallback {
        void onAssignmentCompleted(RouteCompletionError completionError);
    }

    /* JADX INFO: compiled from: RouteAssignmentRequirement.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: RouteAssignmentRequirement.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError;", "", "<init>", "()V", "NONE", "SessionUpdateError", "ItineraryError", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError$ItineraryError;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError$NONE;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError$SessionUpdateError;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class RouteCompletionError {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: RouteAssignmentRequirement.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError$ItineraryError;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ItineraryError extends RouteCompletionError {
            public static final int $stable = 0;
            public static final ItineraryError INSTANCE = new ItineraryError();

            private ItineraryError() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ItineraryError);
            }

            public int hashCode() {
                return 463165094;
            }

            public String toString() {
                return "ItineraryError";
            }
        }

        /* JADX INFO: compiled from: RouteAssignmentRequirement.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError$NONE;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NONE extends RouteCompletionError {
            public static final int $stable = 0;
            public static final NONE INSTANCE = new NONE();

            private NONE() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: RouteAssignmentRequirement.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError$SessionUpdateError;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$RouteCompletionError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SessionUpdateError extends RouteCompletionError {
            public static final int $stable = 0;
            public static final SessionUpdateError INSTANCE = new SessionUpdateError();

            private SessionUpdateError() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SessionUpdateError);
            }

            public int hashCode() {
                return 807486642;
            }

            public String toString() {
                return "SessionUpdateError";
            }
        }

        private RouteCompletionError() {
        }

        public /* synthetic */ RouteCompletionError(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static /* synthetic */ void launchRequirementFetchActivity$default(RouteAssignmentRequirement routeAssignmentRequirement, Context context, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchRequirementFetchActivity");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        routeAssignmentRequirement.launchRequirementFetchActivity(context, z2);
    }

    boolean clearRoute();

    void executeRouteAssignmentCompletionTasks(AssignmentCompletionCallback callback);

    Class<? extends Activity> getEntryActivity();

    RouteAssignmentExecutionState getExecutionState();

    int getNoAvailableRouteLayoutResource();

    RabbitMetric getNoWorkAvailableMetric();

    RouteData getRouteData();

    void launchEntryActivity(Context context);

    void launchRequirementFetchActivity(Context context, boolean readyForPickup);

    void launchRouteUnassignedActivity(Context context);

    boolean mustClearAssignment();
}
