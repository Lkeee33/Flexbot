package com.amazon.rabbit.unifiedautoassign.assignworkflowconfig;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAWFConfigForReservationTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/assignworkflowconfig/FetchAWFConfigForReservationTaskHandlerOutput;", "", "status", "Lcom/amazon/rabbit/unifiedautoassign/assignworkflowconfig/FetchAWFConfigForReservationTaskHandlerOutputState;", "configItem", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;", "<init>", "(Lcom/amazon/rabbit/unifiedautoassign/assignworkflowconfig/FetchAWFConfigForReservationTaskHandlerOutputState;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;)V", "getStatus", "()Lcom/amazon/rabbit/unifiedautoassign/assignworkflowconfig/FetchAWFConfigForReservationTaskHandlerOutputState;", "getConfigItem", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchAWFConfigForReservationTaskHandlerOutput {
    public static final int $stable = 0;
    private final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem configItem;
    private final FetchAWFConfigForReservationTaskHandlerOutputState status;

    public FetchAWFConfigForReservationTaskHandlerOutput(FetchAWFConfigForReservationTaskHandlerOutputState status, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem configItem) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(configItem, "configItem");
        this.status = status;
        this.configItem = configItem;
    }

    public static /* synthetic */ FetchAWFConfigForReservationTaskHandlerOutput copy$default(FetchAWFConfigForReservationTaskHandlerOutput fetchAWFConfigForReservationTaskHandlerOutput, FetchAWFConfigForReservationTaskHandlerOutputState fetchAWFConfigForReservationTaskHandlerOutputState, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem assignWorkflowServiceConfigItem, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fetchAWFConfigForReservationTaskHandlerOutputState = fetchAWFConfigForReservationTaskHandlerOutput.status;
        }
        if ((i2 & 2) != 0) {
            assignWorkflowServiceConfigItem = fetchAWFConfigForReservationTaskHandlerOutput.configItem;
        }
        return fetchAWFConfigForReservationTaskHandlerOutput.copy(fetchAWFConfigForReservationTaskHandlerOutputState, assignWorkflowServiceConfigItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FetchAWFConfigForReservationTaskHandlerOutputState getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem getConfigItem() {
        return this.configItem;
    }

    public final FetchAWFConfigForReservationTaskHandlerOutput copy(FetchAWFConfigForReservationTaskHandlerOutputState status, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem configItem) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(configItem, "configItem");
        return new FetchAWFConfigForReservationTaskHandlerOutput(status, configItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchAWFConfigForReservationTaskHandlerOutput)) {
            return false;
        }
        FetchAWFConfigForReservationTaskHandlerOutput fetchAWFConfigForReservationTaskHandlerOutput = (FetchAWFConfigForReservationTaskHandlerOutput) other;
        return this.status == fetchAWFConfigForReservationTaskHandlerOutput.status && Intrinsics.areEqual(this.configItem, fetchAWFConfigForReservationTaskHandlerOutput.configItem);
    }

    public final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem getConfigItem() {
        return this.configItem;
    }

    public final FetchAWFConfigForReservationTaskHandlerOutputState getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.configItem.hashCode() + (this.status.hashCode() * 31);
    }

    public String toString() {
        return "FetchAWFConfigForReservationTaskHandlerOutput(status=" + this.status + ", configItem=" + this.configItem + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
