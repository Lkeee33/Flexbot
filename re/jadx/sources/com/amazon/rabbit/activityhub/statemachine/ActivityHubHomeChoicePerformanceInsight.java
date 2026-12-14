package com.amazon.rabbit.activityhub.statemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standingsV3.model.PerformanceInsight;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityHubHomeChoice.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubHomeChoicePerformanceInsight;", "", "workflowType", "Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubHomeChoiceWorkflowType;", "performanceInsight", "Lcom/amazon/rabbit/activityhub/standingsV3/model/PerformanceInsight;", "<init>", "(Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubHomeChoiceWorkflowType;Lcom/amazon/rabbit/activityhub/standingsV3/model/PerformanceInsight;)V", "getWorkflowType", "()Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubHomeChoiceWorkflowType;", "getPerformanceInsight", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/PerformanceInsight;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActivityHubHomeChoicePerformanceInsight {
    public static final int $stable = 8;
    private final PerformanceInsight performanceInsight;
    private final ActivityHubHomeChoiceWorkflowType workflowType;

    public ActivityHubHomeChoicePerformanceInsight(ActivityHubHomeChoiceWorkflowType workflowType, PerformanceInsight performanceInsight) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(performanceInsight, "performanceInsight");
        this.workflowType = workflowType;
        this.performanceInsight = performanceInsight;
    }

    public static /* synthetic */ ActivityHubHomeChoicePerformanceInsight copy$default(ActivityHubHomeChoicePerformanceInsight activityHubHomeChoicePerformanceInsight, ActivityHubHomeChoiceWorkflowType activityHubHomeChoiceWorkflowType, PerformanceInsight performanceInsight, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            activityHubHomeChoiceWorkflowType = activityHubHomeChoicePerformanceInsight.workflowType;
        }
        if ((i2 & 2) != 0) {
            performanceInsight = activityHubHomeChoicePerformanceInsight.performanceInsight;
        }
        return activityHubHomeChoicePerformanceInsight.copy(activityHubHomeChoiceWorkflowType, performanceInsight);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActivityHubHomeChoiceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PerformanceInsight getPerformanceInsight() {
        return this.performanceInsight;
    }

    public final ActivityHubHomeChoicePerformanceInsight copy(ActivityHubHomeChoiceWorkflowType workflowType, PerformanceInsight performanceInsight) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(performanceInsight, "performanceInsight");
        return new ActivityHubHomeChoicePerformanceInsight(workflowType, performanceInsight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityHubHomeChoicePerformanceInsight)) {
            return false;
        }
        ActivityHubHomeChoicePerformanceInsight activityHubHomeChoicePerformanceInsight = (ActivityHubHomeChoicePerformanceInsight) other;
        return this.workflowType == activityHubHomeChoicePerformanceInsight.workflowType && Intrinsics.areEqual(this.performanceInsight, activityHubHomeChoicePerformanceInsight.performanceInsight);
    }

    public final PerformanceInsight getPerformanceInsight() {
        return this.performanceInsight;
    }

    public final ActivityHubHomeChoiceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.performanceInsight.hashCode() + (this.workflowType.hashCode() * 31);
    }

    public String toString() {
        return "ActivityHubHomeChoicePerformanceInsight(workflowType=" + this.workflowType + ", performanceInsight=" + this.performanceInsight + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
