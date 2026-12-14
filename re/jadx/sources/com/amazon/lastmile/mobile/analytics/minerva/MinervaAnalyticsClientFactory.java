package com.amazon.lastmile.mobile.analytics.minerva;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.lastmile.mobile.analytics.AnalyticsClient;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: MinervaAnalyticsClientFactory.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H'J \u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaAnalyticsClientFactory;", "", "createAnalyticsClient", "Lcom/amazon/lastmile/mobile/analytics/AnalyticsClient;", ExifInterface.GPS_DIRECTION_TRUE, "groupId", "", MetricsConfigurationConstants.SCHEMA_ID, "config", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaFactoryConfig;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MinervaAnalyticsClientFactory {
    <T> AnalyticsClient<T> createAnalyticsClient(MinervaFactoryConfig config);

    @Deprecated
    <T> AnalyticsClient<T> createAnalyticsClient(String groupId, String schemaId);
}
