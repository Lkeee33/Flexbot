package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.policy;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface DeliveryPolicy {
    void handleDeliveryAttempt(boolean z2);

    boolean isAllowed();
}
