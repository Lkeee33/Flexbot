package com.amazon.safeguard.manager.api;

import kotlin.Metadata;

/* JADX INFO: compiled from: AnalyticsReporter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/manager/api/AnalyticsReporter;", "", "reportKMPSECSConfigRequested", "", "failureReason", "", "reportKMPSECSConfigReceived", "success", "", "reason", "serviceAreaID", "safeguard-manager-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AnalyticsReporter {

    /* JADX INFO: compiled from: AnalyticsReporter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void reportKMPSECSConfigRequested$default(AnalyticsReporter analyticsReporter, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportKMPSECSConfigRequested");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        analyticsReporter.reportKMPSECSConfigRequested(str);
    }

    void reportKMPSECSConfigReceived(boolean success, String reason, String serviceAreaID);

    void reportKMPSECSConfigRequested(String failureReason);
}
