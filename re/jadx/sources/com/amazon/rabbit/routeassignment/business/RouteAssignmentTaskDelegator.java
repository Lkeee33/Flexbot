package com.amazon.rabbit.routeassignment.business;

import android.app.Activity;
import android.content.Context;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.Collection;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: RouteAssignmentTaskDelegator.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J&\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0018\u001a\u00020\u0007H&J\b\u0010\u0019\u001a\u00020\u0007H&J\b\u0010\u001a\u001a\u00020\u0007H&J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH&¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentTaskDelegator;", "", "startOrContinueRouteAssignmentTask", "Lkotlinx/coroutines/Job;", "context", "Landroid/content/Context;", "readyForPickup", "", "goToOverview", "", "routeData", "Lcom/amazon/rabbit/routeassignment/business/RouteData;", "onRouteAccepted", "activity", "Landroid/app/Activity;", "routeId", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "launchPickupOverview", "overviewSource", "Lcom/amazon/rabbit/routeassignment/business/RouteOverviewSource;", "startNoRoutesAvailableActivity", "startRouteUnassignedActivity", "clearRouteMetadataForRouteAssignmentTask", "unassignRoute", "routeAssignmentExists", "executeRouteAssignmentCompletionTasks", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentRequirement$AssignmentCompletionCallback;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteAssignmentTaskDelegator {

    /* JADX INFO: compiled from: RouteAssignmentTaskDelegator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Job startOrContinueRouteAssignmentTask$default(RouteAssignmentTaskDelegator routeAssignmentTaskDelegator, Context context, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startOrContinueRouteAssignmentTask");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        return routeAssignmentTaskDelegator.startOrContinueRouteAssignmentTask(context, z2);
    }

    boolean clearRouteMetadataForRouteAssignmentTask();

    void executeRouteAssignmentCompletionTasks(RouteAssignmentRequirement.AssignmentCompletionCallback callback);

    void goToOverview(Context context, RouteData routeData);

    Job launchPickupOverview(Context context);

    Job launchPickupOverview(Context context, RouteOverviewSource overviewSource);

    void onRouteAccepted(Activity activity, String routeId, Collection<String> trIds);

    boolean routeAssignmentExists();

    void startNoRoutesAvailableActivity(Context context);

    Job startOrContinueRouteAssignmentTask(Context context, boolean readyForPickup);

    void startRouteUnassignedActivity(Context context);

    boolean unassignRoute();
}
