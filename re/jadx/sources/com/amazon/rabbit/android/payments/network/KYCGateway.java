package com.amazon.rabbit.android.payments.network;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.payments.model.SendKeyDetailsRequest;

/* JADX INFO: loaded from: classes9.dex */
public interface KYCGateway {
    KYCServiceStatusCode sendKeyDetails(SendKeyDetailsRequest sendKeyDetailsRequest) throws NetworkFailureException, GatewayException;
}
