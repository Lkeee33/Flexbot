package com.amazon.rabbit.android.inappreporting.data;

import com.amazon.rabbit.android.inappreporting.api.reporting.SubmitFailureReason;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReportingMetrics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/data/ReportingMetrics;", "", "recordSubmit", "", "success", "", "durationMillis", "", "attempts", "", "failureReason", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitFailureReason;", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReportingMetrics {
    void recordSubmit(boolean success, long durationMillis, int attempts, SubmitFailureReason failureReason);
}
