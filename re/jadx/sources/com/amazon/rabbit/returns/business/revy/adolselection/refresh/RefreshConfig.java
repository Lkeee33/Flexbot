package com.amazon.rabbit.returns.business.revy.adolselection.refresh;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: RefreshConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/RefreshConfig;", "", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "resolveIntervalMillis", "", "isAutoRefreshEnabled", "", "resolveCacheTtlMillis", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RefreshConfig {
    public static final double DEFAULT_CACHE_TTL_SECONDS = 30.0d;
    public static final double DEFAULT_REFRESH_INTERVAL_MINUTES = 15.0d;
    public static final double MILLIS_PER_MINUTE = 60000.0d;
    public static final double MILLIS_PER_SECOND = 1000.0d;
    public static final double MIN_REFRESH_INTERVAL_MINUTES = 1.0d;
    private final RemoteConfigFacade remoteConfigFacade;

    public RefreshConfig(RemoteConfigFacade remoteConfigFacade) {
        this.remoteConfigFacade = remoteConfigFacade;
    }

    public final boolean isAutoRefreshEnabled() {
        RemoteConfigFacade remoteConfigFacade = this.remoteConfigFacade;
        boolean z2 = false;
        if (remoteConfigFacade != null && remoteConfigFacade.isFeatureEnabled(RemoteFeature.ADOL_LOCATIONS_AUTO_REFRESH_DISABLED)) {
            z2 = true;
        }
        return !z2;
    }

    public final long resolveCacheTtlMillis() {
        return MathKt__MathJVMKt.roundToLong(30000.0d);
    }

    public final long resolveIntervalMillis() {
        double dDoubleValue;
        RemoteConfigFacade remoteConfigFacade = this.remoteConfigFacade;
        Double doubleValue = remoteConfigFacade != null ? remoteConfigFacade.getDoubleValue(RemoteFeature.ADOL_LOCATIONS_REFRESH_INTERVAL_MINUTES) : null;
        if (doubleValue == null || doubleValue.doubleValue() <= 0.0d) {
            dDoubleValue = 15.0d;
        } else {
            dDoubleValue = 1.0d;
            if (doubleValue.doubleValue() >= 1.0d) {
                dDoubleValue = doubleValue.doubleValue();
            }
        }
        return MathKt__MathJVMKt.roundToLong(dDoubleValue * 60000.0d);
    }
}
