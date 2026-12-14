package com.amazon.rabbit.android.accesspoints.metrics.startapmetricshelpertimer;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartAPMetricsHelperTimerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/metrics/startapmetricshelpertimer/StartAPMetricsHelperTimerContract;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "workflowType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "getWorkflowType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StartAPMetricsHelperTimerContract {
    private final String eventName;
    private final String workflowType;

    public StartAPMetricsHelperTimerContract(String eventName, String workflowType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.eventName = eventName;
        this.workflowType = workflowType;
    }

    public static /* synthetic */ StartAPMetricsHelperTimerContract copy$default(StartAPMetricsHelperTimerContract startAPMetricsHelperTimerContract, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = startAPMetricsHelperTimerContract.eventName;
        }
        if ((i2 & 2) != 0) {
            str2 = startAPMetricsHelperTimerContract.workflowType;
        }
        return startAPMetricsHelperTimerContract.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    public final StartAPMetricsHelperTimerContract copy(String eventName, String workflowType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new StartAPMetricsHelperTimerContract(eventName, workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartAPMetricsHelperTimerContract)) {
            return false;
        }
        StartAPMetricsHelperTimerContract startAPMetricsHelperTimerContract = (StartAPMetricsHelperTimerContract) other;
        return Intrinsics.areEqual(this.eventName, startAPMetricsHelperTimerContract.eventName) && Intrinsics.areEqual(this.workflowType, startAPMetricsHelperTimerContract.workflowType);
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.workflowType.hashCode() + (this.eventName.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("StartAPMetricsHelperTimerContract(eventName=", this.eventName, ", workflowType=", this.workflowType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
