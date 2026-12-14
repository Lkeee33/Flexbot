package com.amazon.rabbit.interfaces;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.rabbit.routeassignment.models.WorkflowCanceledReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.pickupconstraints.PickupConstraints;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentCompletionPayload.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/interfaces/RouteAssignmentCompletionPayload;", "", "context", "Landroid/content/Context;", "pickupConstraints", "Lcom/amazon/rabbit/pickupconstraints/PickupConstraints;", "canceledReason", "Lcom/amazon/lastmile/rabbit/routeassignment/models/WorkflowCanceledReason;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/pickupconstraints/PickupConstraints;Lcom/amazon/lastmile/rabbit/routeassignment/models/WorkflowCanceledReason;)V", "getContext", "()Landroid/content/Context;", "getPickupConstraints", "()Lcom/amazon/rabbit/pickupconstraints/PickupConstraints;", "getCanceledReason", "()Lcom/amazon/lastmile/rabbit/routeassignment/models/WorkflowCanceledReason;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteAssignmentCompletionPayload {
    public static final int $stable = 8;
    private final WorkflowCanceledReason canceledReason;
    private final Context context;
    private final PickupConstraints pickupConstraints;

    public RouteAssignmentCompletionPayload(Context context, PickupConstraints pickupConstraints, WorkflowCanceledReason workflowCanceledReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.pickupConstraints = pickupConstraints;
        this.canceledReason = workflowCanceledReason;
    }

    public /* synthetic */ RouteAssignmentCompletionPayload(Context context, PickupConstraints pickupConstraints, WorkflowCanceledReason workflowCanceledReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : pickupConstraints, (i2 & 4) != 0 ? null : workflowCanceledReason);
    }

    public static /* synthetic */ RouteAssignmentCompletionPayload copy$default(RouteAssignmentCompletionPayload routeAssignmentCompletionPayload, Context context, PickupConstraints pickupConstraints, WorkflowCanceledReason workflowCanceledReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = routeAssignmentCompletionPayload.context;
        }
        if ((i2 & 2) != 0) {
            pickupConstraints = routeAssignmentCompletionPayload.pickupConstraints;
        }
        if ((i2 & 4) != 0) {
            workflowCanceledReason = routeAssignmentCompletionPayload.canceledReason;
        }
        return routeAssignmentCompletionPayload.copy(context, pickupConstraints, workflowCanceledReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PickupConstraints getPickupConstraints() {
        return this.pickupConstraints;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WorkflowCanceledReason getCanceledReason() {
        return this.canceledReason;
    }

    public final RouteAssignmentCompletionPayload copy(Context context, PickupConstraints pickupConstraints, WorkflowCanceledReason canceledReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RouteAssignmentCompletionPayload(context, pickupConstraints, canceledReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteAssignmentCompletionPayload)) {
            return false;
        }
        RouteAssignmentCompletionPayload routeAssignmentCompletionPayload = (RouteAssignmentCompletionPayload) other;
        return Intrinsics.areEqual(this.context, routeAssignmentCompletionPayload.context) && Intrinsics.areEqual(this.pickupConstraints, routeAssignmentCompletionPayload.pickupConstraints) && this.canceledReason == routeAssignmentCompletionPayload.canceledReason;
    }

    public final WorkflowCanceledReason getCanceledReason() {
        return this.canceledReason;
    }

    public final Context getContext() {
        return this.context;
    }

    public final PickupConstraints getPickupConstraints() {
        return this.pickupConstraints;
    }

    public int hashCode() {
        int iHashCode = this.context.hashCode() * 31;
        PickupConstraints pickupConstraints = this.pickupConstraints;
        int iHashCode2 = (iHashCode + (pickupConstraints == null ? 0 : pickupConstraints.hashCode())) * 31;
        WorkflowCanceledReason workflowCanceledReason = this.canceledReason;
        return iHashCode2 + (workflowCanceledReason != null ? workflowCanceledReason.hashCode() : 0);
    }

    public String toString() {
        return "RouteAssignmentCompletionPayload(context=" + this.context + ", pickupConstraints=" + this.pickupConstraints + ", canceledReason=" + this.canceledReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
