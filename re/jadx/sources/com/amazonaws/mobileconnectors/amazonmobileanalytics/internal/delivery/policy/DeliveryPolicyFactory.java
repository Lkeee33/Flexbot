package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.policy;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface DeliveryPolicyFactory {
    DeliveryPolicy newBackgroundSubmissionTimePolicy();

    DeliveryPolicy newConnectivityPolicy();

    DeliveryPolicy newForceSubmissionTimePolicy();
}
