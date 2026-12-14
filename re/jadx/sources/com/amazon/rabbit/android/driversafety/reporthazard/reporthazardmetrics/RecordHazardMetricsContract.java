package com.amazon.rabbit.android.driversafety.reporthazard.reporthazardmetrics;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordHazardMetricsContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/reporthazard/reporthazardmetrics/RecordHazardMetricsContract;", "", "isLegacyFlow", "", "reasonCodeSelected", "", "stopId", "workflowStatus", "Lcom/amazon/rabbit/android/driversafety/reporthazard/reporthazardmetrics/WorkflowStatus;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/driversafety/reporthazard/reporthazardmetrics/WorkflowStatus;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReasonCodeSelected", "()Ljava/lang/String;", "getStopId", "getWorkflowStatus", "()Lcom/amazon/rabbit/android/driversafety/reporthazard/reporthazardmetrics/WorkflowStatus;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/driversafety/reporthazard/reporthazardmetrics/WorkflowStatus;)Lcom/amazon/rabbit/android/driversafety/reporthazard/reporthazardmetrics/RecordHazardMetricsContract;", "equals", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordHazardMetricsContract {
    private final Boolean isLegacyFlow;
    private final String reasonCodeSelected;
    private final String stopId;
    private final WorkflowStatus workflowStatus;

    public RecordHazardMetricsContract(Boolean bool, String reasonCodeSelected, String stopId, WorkflowStatus workflowStatus) {
        Intrinsics.checkNotNullParameter(reasonCodeSelected, "reasonCodeSelected");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(workflowStatus, "workflowStatus");
        this.isLegacyFlow = bool;
        this.reasonCodeSelected = reasonCodeSelected;
        this.stopId = stopId;
        this.workflowStatus = workflowStatus;
    }

    public static /* synthetic */ RecordHazardMetricsContract copy$default(RecordHazardMetricsContract recordHazardMetricsContract, Boolean bool, String str, String str2, WorkflowStatus workflowStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = recordHazardMetricsContract.isLegacyFlow;
        }
        if ((i2 & 2) != 0) {
            str = recordHazardMetricsContract.reasonCodeSelected;
        }
        if ((i2 & 4) != 0) {
            str2 = recordHazardMetricsContract.stopId;
        }
        if ((i2 & 8) != 0) {
            workflowStatus = recordHazardMetricsContract.workflowStatus;
        }
        return recordHazardMetricsContract.copy(bool, str, str2, workflowStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsLegacyFlow() {
        return this.isLegacyFlow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReasonCodeSelected() {
        return this.reasonCodeSelected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WorkflowStatus getWorkflowStatus() {
        return this.workflowStatus;
    }

    public final RecordHazardMetricsContract copy(Boolean isLegacyFlow, String reasonCodeSelected, String stopId, WorkflowStatus workflowStatus) {
        Intrinsics.checkNotNullParameter(reasonCodeSelected, "reasonCodeSelected");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(workflowStatus, "workflowStatus");
        return new RecordHazardMetricsContract(isLegacyFlow, reasonCodeSelected, stopId, workflowStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordHazardMetricsContract)) {
            return false;
        }
        RecordHazardMetricsContract recordHazardMetricsContract = (RecordHazardMetricsContract) other;
        return Intrinsics.areEqual(this.isLegacyFlow, recordHazardMetricsContract.isLegacyFlow) && Intrinsics.areEqual(this.reasonCodeSelected, recordHazardMetricsContract.reasonCodeSelected) && Intrinsics.areEqual(this.stopId, recordHazardMetricsContract.stopId) && this.workflowStatus == recordHazardMetricsContract.workflowStatus;
    }

    public final String getReasonCodeSelected() {
        return this.reasonCodeSelected;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final WorkflowStatus getWorkflowStatus() {
        return this.workflowStatus;
    }

    public int hashCode() {
        Boolean bool = this.isLegacyFlow;
        return this.workflowStatus.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((bool == null ? 0 : bool.hashCode()) * 31, 31, this.reasonCodeSelected), 31, this.stopId);
    }

    public final Boolean isLegacyFlow() {
        return this.isLegacyFlow;
    }

    public String toString() {
        return "RecordHazardMetricsContract(isLegacyFlow=" + this.isLegacyFlow + ", reasonCodeSelected=" + this.reasonCodeSelected + ", stopId=" + this.stopId + ", workflowStatus=" + this.workflowStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
