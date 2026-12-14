package com.amazon.rabbit.android.eis;

import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkMetric.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0080\u0002¨\u0006\u0003"}, d2 = {"minus", "Lcom/amazon/rabbit/android/eis/NetworkMetric;", "other", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NetworkMetricKt {
    public static final NetworkMetric minus(NetworkMetric networkMetric, NetworkMetric networkMetric2) {
        if (networkMetric == null) {
            return null;
        }
        return new NetworkMetric(networkMetric.getRxBytes() - (networkMetric2 != null ? networkMetric2.getRxBytes() : 0L), networkMetric.getTxBytes() - (networkMetric2 != null ? networkMetric2.getTxBytes() : 0L));
    }
}
