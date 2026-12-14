package com.amazon.rabbit.android.eis;

import android.net.TrafficStats;
import android.os.Process;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkMetricsProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/eis/NetworkMetricsProvider;", "", "<init>", "()V", "currentReading", "Lcom/amazon/rabbit/android/eis/NetworkMetric;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkMetricsProvider {
    public static final int $stable = 0;

    public final NetworkMetric currentReading() {
        int iMyUid = Process.myUid();
        long uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
        long uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        if (uidRxBytes < 0 || uidTxBytes < 0) {
            return null;
        }
        return new NetworkMetric(uidRxBytes, uidTxBytes);
    }
}
