package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionReport;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTaskStatus;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTemplate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewSummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/InspectionNewSummaryPassBackResult;", "", "inspectionTaskStatus", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTaskStatus;", "inspectionReport", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionReport;", "requestInspectionTemplate", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTaskStatus;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionReport;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;)V", "getInspectionTaskStatus", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTaskStatus;", "getInspectionReport", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionReport;", "getRequestInspectionTemplate", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InspectionNewSummaryPassBackResult {
    public static final int $stable = 8;
    private final InspectionReport inspectionReport;
    private final InspectionTaskStatus inspectionTaskStatus;
    private final InspectionTemplate requestInspectionTemplate;

    public InspectionNewSummaryPassBackResult(InspectionTaskStatus inspectionTaskStatus, InspectionReport inspectionReport, InspectionTemplate requestInspectionTemplate) {
        Intrinsics.checkNotNullParameter(inspectionTaskStatus, "inspectionTaskStatus");
        Intrinsics.checkNotNullParameter(inspectionReport, "inspectionReport");
        Intrinsics.checkNotNullParameter(requestInspectionTemplate, "requestInspectionTemplate");
        this.inspectionTaskStatus = inspectionTaskStatus;
        this.inspectionReport = inspectionReport;
        this.requestInspectionTemplate = requestInspectionTemplate;
    }

    public static /* synthetic */ InspectionNewSummaryPassBackResult copy$default(InspectionNewSummaryPassBackResult inspectionNewSummaryPassBackResult, InspectionTaskStatus inspectionTaskStatus, InspectionReport inspectionReport, InspectionTemplate inspectionTemplate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inspectionTaskStatus = inspectionNewSummaryPassBackResult.inspectionTaskStatus;
        }
        if ((i2 & 2) != 0) {
            inspectionReport = inspectionNewSummaryPassBackResult.inspectionReport;
        }
        if ((i2 & 4) != 0) {
            inspectionTemplate = inspectionNewSummaryPassBackResult.requestInspectionTemplate;
        }
        return inspectionNewSummaryPassBackResult.copy(inspectionTaskStatus, inspectionReport, inspectionTemplate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InspectionTaskStatus getInspectionTaskStatus() {
        return this.inspectionTaskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InspectionReport getInspectionReport() {
        return this.inspectionReport;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InspectionTemplate getRequestInspectionTemplate() {
        return this.requestInspectionTemplate;
    }

    public final InspectionNewSummaryPassBackResult copy(InspectionTaskStatus inspectionTaskStatus, InspectionReport inspectionReport, InspectionTemplate requestInspectionTemplate) {
        Intrinsics.checkNotNullParameter(inspectionTaskStatus, "inspectionTaskStatus");
        Intrinsics.checkNotNullParameter(inspectionReport, "inspectionReport");
        Intrinsics.checkNotNullParameter(requestInspectionTemplate, "requestInspectionTemplate");
        return new InspectionNewSummaryPassBackResult(inspectionTaskStatus, inspectionReport, requestInspectionTemplate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InspectionNewSummaryPassBackResult)) {
            return false;
        }
        InspectionNewSummaryPassBackResult inspectionNewSummaryPassBackResult = (InspectionNewSummaryPassBackResult) other;
        return this.inspectionTaskStatus == inspectionNewSummaryPassBackResult.inspectionTaskStatus && Intrinsics.areEqual(this.inspectionReport, inspectionNewSummaryPassBackResult.inspectionReport) && Intrinsics.areEqual(this.requestInspectionTemplate, inspectionNewSummaryPassBackResult.requestInspectionTemplate);
    }

    public final InspectionReport getInspectionReport() {
        return this.inspectionReport;
    }

    public final InspectionTaskStatus getInspectionTaskStatus() {
        return this.inspectionTaskStatus;
    }

    public final InspectionTemplate getRequestInspectionTemplate() {
        return this.requestInspectionTemplate;
    }

    public int hashCode() {
        return this.requestInspectionTemplate.hashCode() + ((this.inspectionReport.hashCode() + (this.inspectionTaskStatus.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "InspectionNewSummaryPassBackResult(inspectionTaskStatus=" + this.inspectionTaskStatus + ", inspectionReport=" + this.inspectionReport + ", requestInspectionTemplate=" + this.requestInspectionTemplate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
