package com.amazon.rabbit.vision.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordingRequest.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/vision/model/RecordingTask;", "", "taskId", "", "workflowType", "Lcom/amazon/rabbit/vision/model/WorkflowType;", "targetFilter", "Lcom/amazon/rabbit/vision/model/TargetFilter;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/vision/model/WorkflowType;Lcom/amazon/rabbit/vision/model/TargetFilter;)V", "getTaskId", "()Ljava/lang/String;", "getWorkflowType", "()Lcom/amazon/rabbit/vision/model/WorkflowType;", "getTargetFilter", "()Lcom/amazon/rabbit/vision/model/TargetFilter;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordingTask {
    private final TargetFilter targetFilter;
    private final String taskId;
    private final WorkflowType workflowType;

    public RecordingTask(String taskId, WorkflowType workflowType, TargetFilter targetFilter) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(targetFilter, "targetFilter");
        this.taskId = taskId;
        this.workflowType = workflowType;
        this.targetFilter = targetFilter;
    }

    public static /* synthetic */ RecordingTask copy$default(RecordingTask recordingTask, String str, WorkflowType workflowType, TargetFilter targetFilter, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recordingTask.taskId;
        }
        if ((i2 & 2) != 0) {
            workflowType = recordingTask.workflowType;
        }
        if ((i2 & 4) != 0) {
            targetFilter = recordingTask.targetFilter;
        }
        return recordingTask.copy(str, workflowType, targetFilter);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkflowType getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TargetFilter getTargetFilter() {
        return this.targetFilter;
    }

    public final RecordingTask copy(String taskId, WorkflowType workflowType, TargetFilter targetFilter) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(targetFilter, "targetFilter");
        return new RecordingTask(taskId, workflowType, targetFilter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingTask)) {
            return false;
        }
        RecordingTask recordingTask = (RecordingTask) other;
        return Intrinsics.areEqual(this.taskId, recordingTask.taskId) && this.workflowType == recordingTask.workflowType && Intrinsics.areEqual(this.targetFilter, recordingTask.targetFilter);
    }

    public final TargetFilter getTargetFilter() {
        return this.targetFilter;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final WorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.targetFilter.hashCode() + ((this.workflowType.hashCode() + (this.taskId.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "RecordingTask(taskId=" + this.taskId + ", workflowType=" + this.workflowType + ", targetFilter=" + this.targetFilter + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
