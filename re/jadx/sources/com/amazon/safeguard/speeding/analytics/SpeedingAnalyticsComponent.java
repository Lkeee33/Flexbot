package com.amazon.safeguard.speeding.analytics;

import kotlin.Metadata;

/* JADX INFO: compiled from: SpeedingAnalyticsComponent.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/speeding/analytics/SpeedingAnalyticsComponent;", "", "backguardAnalytics", "Lcom/amazon/safeguard/speeding/analytics/SpeedingAnalytics;", "getBackguardAnalytics", "()Lcom/amazon/safeguard/speeding/analytics/SpeedingAnalytics;", "ossAnalytics", "getOssAnalytics", "safeguardAnalytics", "getSafeguardAnalytics", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SpeedingAnalyticsComponent {
    SpeedingAnalytics getBackguardAnalytics();

    SpeedingAnalytics getOssAnalytics();

    SpeedingAnalytics getSafeguardAnalytics();
}
