package com.amazon.lastmile.mobile.analytics.minerva;

import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: MinervaMetricsEventFactoryDelegate.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaMetricsEventFactoryDelegate;", "", "createEvent", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaMetricEventDelegate;", "groupId", "", MetricsConfigurationConstants.SCHEMA_ID, "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MinervaMetricsEventFactoryDelegate {
    MinervaMetricEventDelegate createEvent(String groupId, String schemaId);
}
