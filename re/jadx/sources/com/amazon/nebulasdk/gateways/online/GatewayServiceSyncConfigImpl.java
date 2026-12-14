package com.amazon.nebulasdk.gateways.online;

import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: GatewayServiceSyncConfigImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncConfigImpl;", "Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncConfig;", "<init>", "()V", "getMaxTotalPollingTimeInMillis", "", "getMaxIntensivePollingTimeInMillis", "getIntensivePollingIntervalInMillis", "getRelaxedPollingIntervalInMillis", "getMaxAPIRetryTimes", "", "getMaxImageSizeInBytes", "getMaxNumberOfAgsTrs", "getMaxNumberOfKgsTrs", "Companion", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GatewayServiceSyncConfigImpl implements GatewayServiceSyncConfig {
    private static final int API_RETRY_TIMES = 3;
    private static final long INTENSIVE_POLLING_INTERVAL = 1000;
    private static final int MAX_IMG_SIZE = 204800;
    private static final long MAX_INTENSIVE_POLLING_TIME = 14000;
    private static final int MAX_NUMBER_OF_AGS_TRS = 50;
    private static final int MAX_NUMBER_OF_KGS_TRS = 500;
    private static final long MAX_TOTAL_POLLING_TIME = 90000;
    private static final long RELAXED_POLLING_INTERVAL = 4000;

    @Inject
    public GatewayServiceSyncConfigImpl() {
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public long getIntensivePollingIntervalInMillis() {
        return 1000L;
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public int getMaxAPIRetryTimes() {
        return 3;
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public int getMaxImageSizeInBytes() {
        return MAX_IMG_SIZE;
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public long getMaxIntensivePollingTimeInMillis() {
        return MAX_INTENSIVE_POLLING_TIME;
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public int getMaxNumberOfAgsTrs() {
        return 50;
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public int getMaxNumberOfKgsTrs() {
        return 500;
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public long getMaxTotalPollingTimeInMillis() {
        return MAX_TOTAL_POLLING_TIME;
    }

    @Override // com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfig
    public long getRelaxedPollingIntervalInMillis() {
        return 4000L;
    }
}
