package com.amazon.lastmile.mobile.analytics.minerva;

import com.amazon.minerva.client.thirdparty.api.AmazonMinervaV2;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealMinervaMetricEventFactoryDelegate.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/minerva/RealMinervaMetricEventFactoryDelegate;", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaMetricsEventFactoryDelegate;", "client", "Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;", "<init>", "(Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;)V", "createEvent", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaMetricEventDelegate;", "groupId", "", MetricsConfigurationConstants.SCHEMA_ID, "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealMinervaMetricEventFactoryDelegate implements MinervaMetricsEventFactoryDelegate {
    private final AmazonMinervaV2 client;

    public RealMinervaMetricEventFactoryDelegate(AmazonMinervaV2 client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    @Override // com.amazon.lastmile.mobile.analytics.minerva.MinervaMetricsEventFactoryDelegate
    public MinervaMetricEventDelegate createEvent(String groupId, String schemaId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        return new RealMinervaMetricsEventDelegate(groupId, schemaId, this.client);
    }
}
