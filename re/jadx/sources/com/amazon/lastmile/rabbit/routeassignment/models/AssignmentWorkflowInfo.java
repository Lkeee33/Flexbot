package com.amazon.lastmile.rabbit.routeassignment.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssignmentWorkflow.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/AssignmentWorkflowInfo;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "workflowType", "Lcom/amazon/lastmile/rabbit/routeassignment/models/AssignmentWorkflowType;", "reservationId", "", "<init>", "(Lcom/amazon/lastmile/rabbit/routeassignment/models/AssignmentWorkflowType;Ljava/lang/String;)V", "getWorkflowType", "()Lcom/amazon/lastmile/rabbit/routeassignment/models/AssignmentWorkflowType;", "getReservationId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AssignmentWorkflowInfo implements BaseProviderModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String reservationId;
    private final AssignmentWorkflowType workflowType;

    /* JADX INFO: compiled from: AssignmentWorkflow.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/AssignmentWorkflowInfo$Companion;", "", "<init>", "()V", "unknown", "Lcom/amazon/lastmile/rabbit/routeassignment/models/AssignmentWorkflowInfo;", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AssignmentWorkflowInfo unknown() {
            return new AssignmentWorkflowInfo(AssignmentWorkflowType.Unknown, "");
        }
    }

    public AssignmentWorkflowInfo(AssignmentWorkflowType workflowType, String reservationId) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        this.workflowType = workflowType;
        this.reservationId = reservationId;
    }

    public static /* synthetic */ AssignmentWorkflowInfo copy$default(AssignmentWorkflowInfo assignmentWorkflowInfo, AssignmentWorkflowType assignmentWorkflowType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            assignmentWorkflowType = assignmentWorkflowInfo.workflowType;
        }
        if ((i2 & 2) != 0) {
            str = assignmentWorkflowInfo.reservationId;
        }
        return assignmentWorkflowInfo.copy(assignmentWorkflowType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssignmentWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReservationId() {
        return this.reservationId;
    }

    public final AssignmentWorkflowInfo copy(AssignmentWorkflowType workflowType, String reservationId) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        return new AssignmentWorkflowInfo(workflowType, reservationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssignmentWorkflowInfo)) {
            return false;
        }
        AssignmentWorkflowInfo assignmentWorkflowInfo = (AssignmentWorkflowInfo) other;
        return this.workflowType == assignmentWorkflowInfo.workflowType && Intrinsics.areEqual(this.reservationId, assignmentWorkflowInfo.reservationId);
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public final AssignmentWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.reservationId.hashCode() + (this.workflowType.hashCode() * 31);
    }

    public String toString() {
        return "AssignmentWorkflowInfo(workflowType=" + this.workflowType + ", reservationId=" + this.reservationId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
