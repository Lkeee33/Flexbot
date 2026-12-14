package com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageFulfillmentDataViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/guidednonamazonlocker/WorkflowNavigationEvent;", "", "targetStep", "Lcom/amazon/rabbit/android/presentation/stops/guidednonamazonlocker/GuidedNonAmazonLockerWorkflowStep;", "data", "<init>", "(Lcom/amazon/rabbit/android/presentation/stops/guidednonamazonlocker/GuidedNonAmazonLockerWorkflowStep;Ljava/lang/Object;)V", "getTargetStep", "()Lcom/amazon/rabbit/android/presentation/stops/guidednonamazonlocker/GuidedNonAmazonLockerWorkflowStep;", "getData", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkflowNavigationEvent {
    public static final int $stable = 8;
    private final Object data;
    private final GuidedNonAmazonLockerWorkflowStep targetStep;

    public WorkflowNavigationEvent(GuidedNonAmazonLockerWorkflowStep targetStep, Object obj) {
        Intrinsics.checkNotNullParameter(targetStep, "targetStep");
        this.targetStep = targetStep;
        this.data = obj;
    }

    public /* synthetic */ WorkflowNavigationEvent(GuidedNonAmazonLockerWorkflowStep guidedNonAmazonLockerWorkflowStep, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(guidedNonAmazonLockerWorkflowStep, (i2 & 2) != 0 ? null : obj);
    }

    public static /* synthetic */ WorkflowNavigationEvent copy$default(WorkflowNavigationEvent workflowNavigationEvent, GuidedNonAmazonLockerWorkflowStep guidedNonAmazonLockerWorkflowStep, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            guidedNonAmazonLockerWorkflowStep = workflowNavigationEvent.targetStep;
        }
        if ((i2 & 2) != 0) {
            obj = workflowNavigationEvent.data;
        }
        return workflowNavigationEvent.copy(guidedNonAmazonLockerWorkflowStep, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GuidedNonAmazonLockerWorkflowStep getTargetStep() {
        return this.targetStep;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    public final WorkflowNavigationEvent copy(GuidedNonAmazonLockerWorkflowStep targetStep, Object data) {
        Intrinsics.checkNotNullParameter(targetStep, "targetStep");
        return new WorkflowNavigationEvent(targetStep, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkflowNavigationEvent)) {
            return false;
        }
        WorkflowNavigationEvent workflowNavigationEvent = (WorkflowNavigationEvent) other;
        return this.targetStep == workflowNavigationEvent.targetStep && Intrinsics.areEqual(this.data, workflowNavigationEvent.data);
    }

    public final Object getData() {
        return this.data;
    }

    public final GuidedNonAmazonLockerWorkflowStep getTargetStep() {
        return this.targetStep;
    }

    public int hashCode() {
        int iHashCode = this.targetStep.hashCode() * 31;
        Object obj = this.data;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "WorkflowNavigationEvent(targetStep=" + this.targetStep + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
