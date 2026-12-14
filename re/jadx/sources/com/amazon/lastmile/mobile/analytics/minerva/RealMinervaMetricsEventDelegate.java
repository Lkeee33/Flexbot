package com.amazon.lastmile.mobile.analytics.minerva;

import com.amazon.minerva.client.thirdparty.api.AmazonMinervaV2;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import com.amazon.minerva.client.thirdparty.api.Predefined;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealMinervaMetricsEventDelegate.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/minerva/RealMinervaMetricsEventDelegate;", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaMetricEventDelegate;", "groupId", "", MetricsConfigurationConstants.SCHEMA_ID, "client", "Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;)V", "metricEvent", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "addBoolean", "", "name", "value", "", "addDouble", "", "addLong", "", "addString", "record", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealMinervaMetricsEventDelegate implements MinervaMetricEventDelegate {
    private final AmazonMinervaV2 client;
    private final MetricEvent metricEvent;

    public RealMinervaMetricsEventDelegate(String groupId, String schemaId, AmazonMinervaV2 client) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
        MetricEvent metricEvent = new MetricEvent(groupId, schemaId);
        metricEvent.addPredefined(Predefined.BUILD_TYPE);
        metricEvent.addPredefined(Predefined.COUNTRY_OF_RESIDENCE);
        metricEvent.addPredefined(Predefined.CUSTOMER_ID);
        metricEvent.addPredefined(Predefined.DEVICE_LANGUAGE);
        metricEvent.addPredefined(Predefined.DEVICE_ID);
        metricEvent.addPredefined(Predefined.DEVICE_TYPE);
        metricEvent.addPredefined(Predefined.HARDWARE);
        metricEvent.addPredefined(Predefined.MARKETPLACE_ID);
        metricEvent.addPredefined(Predefined.MODEL);
        metricEvent.addPredefined(Predefined.OS_FILE_TAG);
        metricEvent.addPredefined(Predefined.PLATFORM);
        metricEvent.addPredefined(Predefined.SOFTWARE_VERSION);
        metricEvent.addPredefined(Predefined.TIME_ZONE);
        this.metricEvent = metricEvent;
    }

    @Override // com.amazon.lastmile.mobile.analytics.minerva.MinervaMetricEventDelegate
    public void addBoolean(String name, boolean value) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.metricEvent.addBoolean(name, value);
    }

    @Override // com.amazon.lastmile.mobile.analytics.minerva.MinervaMetricEventDelegate
    public void addDouble(String name, double value) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.metricEvent.addDouble(name, value);
    }

    @Override // com.amazon.lastmile.mobile.analytics.minerva.MinervaMetricEventDelegate
    public void addLong(String name, long value) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.metricEvent.addLong(name, value);
    }

    @Override // com.amazon.lastmile.mobile.analytics.minerva.MinervaMetricEventDelegate
    public void addString(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.metricEvent.addString(name, value);
    }

    @Override // com.amazon.lastmile.mobile.analytics.minerva.MinervaMetricEventDelegate
    public void record() {
        this.client.record(this.metricEvent);
    }
}
