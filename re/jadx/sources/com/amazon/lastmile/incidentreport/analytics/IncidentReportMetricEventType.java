package com.amazon.lastmile.incidentreport.analytics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MetricComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/analytics/IncidentReportMetricEventType;", "", "<init>", "(Ljava/lang/String;I)V", "HELPLINE_PRESSED", "REPORT_INITIATED", "REPORT_SUBMITTED", "REPORT_SUBMISSION_FAILURE", "REPORT_LOCATION_SELECTED", "REPORT_EDIT_MADE", "TIME_SPENT", "PHOTO_UPLOAD_COMPLETED", "PHOTO_UPLOAD_URLS_REQUESTED", "PHOTO_UPLOAD_URLS_FAILED", "PHOTO_PUT_FAILED", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum IncidentReportMetricEventType {
    HELPLINE_PRESSED,
    REPORT_INITIATED,
    REPORT_SUBMITTED,
    REPORT_SUBMISSION_FAILURE,
    REPORT_LOCATION_SELECTED,
    REPORT_EDIT_MADE,
    TIME_SPENT,
    PHOTO_UPLOAD_COMPLETED,
    PHOTO_UPLOAD_URLS_REQUESTED,
    PHOTO_UPLOAD_URLS_FAILED,
    PHOTO_PUT_FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<IncidentReportMetricEventType> getEntries() {
        return $ENTRIES;
    }
}
