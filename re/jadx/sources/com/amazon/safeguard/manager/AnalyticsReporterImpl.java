package com.amazon.safeguard.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.safeguard.manager.api.AnalyticsReporter;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnalyticsReporterImpl.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/safeguard/manager/AnalyticsReporterImpl;", "Lcom/amazon/safeguard/manager/api/AnalyticsReporter;", "<init>", "()V", "reportKMPSECSConfigRequested", "", "failureReason", "", "reportKMPSECSConfigReceived", "success", "", "reason", "serviceAreaID", "safeguard-manager-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnalyticsReporterImpl implements AnalyticsReporter {
    public static final int $stable = 0;

    @Override // com.amazon.safeguard.manager.api.AnalyticsReporter
    public void reportKMPSECSConfigReceived(boolean success, String reason, String serviceAreaID) {
    }

    @Override // com.amazon.safeguard.manager.api.AnalyticsReporter
    public void reportKMPSECSConfigRequested(String failureReason) {
    }
}
