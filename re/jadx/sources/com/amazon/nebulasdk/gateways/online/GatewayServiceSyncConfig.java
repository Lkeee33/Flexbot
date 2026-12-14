package com.amazon.nebulasdk.gateways.online;

import kotlin.Metadata;

/* JADX INFO: compiled from: GatewayServiceSyncConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncConfig;", "", "getMaxTotalPollingTimeInMillis", "", "getMaxIntensivePollingTimeInMillis", "getIntensivePollingIntervalInMillis", "getRelaxedPollingIntervalInMillis", "getMaxAPIRetryTimes", "", "getMaxImageSizeInBytes", "getMaxNumberOfAgsTrs", "getMaxNumberOfKgsTrs", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GatewayServiceSyncConfig {
    long getIntensivePollingIntervalInMillis();

    int getMaxAPIRetryTimes();

    int getMaxImageSizeInBytes();

    long getMaxIntensivePollingTimeInMillis();

    int getMaxNumberOfAgsTrs();

    int getMaxNumberOfKgsTrs();

    long getMaxTotalPollingTimeInMillis();

    long getRelaxedPollingIntervalInMillis();
}
