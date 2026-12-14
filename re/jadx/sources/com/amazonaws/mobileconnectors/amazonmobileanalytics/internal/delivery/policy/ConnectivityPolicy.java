package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.policy;

import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.AnalyticsContext;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Connectivity;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class ConnectivityPolicy implements DeliveryPolicy {
    private static final boolean ALLOW_WAN_DEFAULT = true;
    private static final String ALLOW_WAN_KEY = "allowWANEventDelivery";
    private final Connectivity connectivity;
    private final AnalyticsContext context;
    private final boolean isWanAllowed;

    public ConnectivityPolicy(AnalyticsContext analyticsContext, boolean z2) {
        this.context = analyticsContext;
        this.connectivity = analyticsContext.getSystem().getConnectivity();
        this.isWanAllowed = z2;
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.policy.DeliveryPolicy
    public void handleDeliveryAttempt(boolean z2) {
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.policy.DeliveryPolicy
    public boolean isAllowed() {
        boolean z2 = this.context.getConfiguration().optBoolean(ALLOW_WAN_KEY, Boolean.TRUE).booleanValue() && this.isWanAllowed;
        if (this.connectivity.isConnected()) {
            return this.connectivity.hasWifi() || this.connectivity.hasWired() || (this.connectivity.hasWAN() && z2);
        }
        return false;
    }
}
