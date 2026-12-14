package com.amazon.rabbit.android.inappreporting.api;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppReportingLauncher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/WorkflowResult;", "", "status", "", "reportId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getReportId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkflowResult {
    public static final String STATUS_CART_NOT_FOUND = "CART_NOT_FOUND";
    public static final String STATUS_FOUND = "FOUND";
    public static final String STATUS_RESCAN_REQUESTED = "RESCAN_REQUESTED";
    public static final String STATUS_RESOLVED_ON_RESCAN = "RESOLVED_ON_RESCAN";
    public static final String STATUS_UNFINISHED = "UNFINISHED";
    private final String reportId;
    private final String status;

    public WorkflowResult(String status, String reportId) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(reportId, "reportId");
        this.status = status;
        this.reportId = reportId;
    }

    public static /* synthetic */ WorkflowResult copy$default(WorkflowResult workflowResult, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = workflowResult.status;
        }
        if ((i2 & 2) != 0) {
            str2 = workflowResult.reportId;
        }
        return workflowResult.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReportId() {
        return this.reportId;
    }

    public final WorkflowResult copy(String status, String reportId) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(reportId, "reportId");
        return new WorkflowResult(status, reportId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkflowResult)) {
            return false;
        }
        WorkflowResult workflowResult = (WorkflowResult) other;
        return Intrinsics.areEqual(this.status, workflowResult.status) && Intrinsics.areEqual(this.reportId, workflowResult.reportId);
    }

    public final String getReportId() {
        return this.reportId;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.reportId.hashCode() + (this.status.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("WorkflowResult(status=", this.status, ", reportId=", this.reportId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
