package com.amazon.safeguard.manager.api;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FakeAnalyticsReporter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J$\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0016R\"\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR6\u0010\u000e\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/amazon/safeguard/manager/api/FakeAnalyticsReporter;", "Lcom/amazon/safeguard/manager/api/AnalyticsReporter;", "<init>", "()V", "reportKMPSECSConfigRequestedFailureReasons", "", "", "getReportKMPSECSConfigRequestedFailureReasons", "()Ljava/util/List;", "setReportKMPSECSConfigRequestedFailureReasons", "(Ljava/util/List;)V", "reportKMPSECSConfigRequested", "", "failureReason", "reportKMPSECSConfigReceivedValues", "Lkotlin/Triple;", "", "getReportKMPSECSConfigReceivedValues", "setReportKMPSECSConfigReceivedValues", "reportKMPSECSConfigReceived", "success", "reason", "serviceAreaID", "safeguard-manager-testing.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FakeAnalyticsReporter implements AnalyticsReporter {
    private List<String> reportKMPSECSConfigRequestedFailureReasons = new ArrayList();
    private List<Triple<Boolean, String, String>> reportKMPSECSConfigReceivedValues = new ArrayList();

    public final List<Triple<Boolean, String, String>> getReportKMPSECSConfigReceivedValues() {
        return this.reportKMPSECSConfigReceivedValues;
    }

    public final List<String> getReportKMPSECSConfigRequestedFailureReasons() {
        return this.reportKMPSECSConfigRequestedFailureReasons;
    }

    @Override // com.amazon.safeguard.manager.api.AnalyticsReporter
    public void reportKMPSECSConfigReceived(boolean success, String reason, String serviceAreaID) {
        this.reportKMPSECSConfigReceivedValues.add(new Triple<>(Boolean.valueOf(success), reason, serviceAreaID));
    }

    @Override // com.amazon.safeguard.manager.api.AnalyticsReporter
    public void reportKMPSECSConfigRequested(String failureReason) {
        this.reportKMPSECSConfigRequestedFailureReasons.add(failureReason);
    }

    public final void setReportKMPSECSConfigReceivedValues(List<Triple<Boolean, String, String>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.reportKMPSECSConfigReceivedValues = list;
    }

    public final void setReportKMPSECSConfigRequestedFailureReasons(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.reportKMPSECSConfigRequestedFailureReasons = list;
    }
}
