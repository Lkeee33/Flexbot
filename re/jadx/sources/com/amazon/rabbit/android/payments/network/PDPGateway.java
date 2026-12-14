package com.amazon.rabbit.android.payments.network;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.payments.model.EntityPaymentStatus;
import com.amazon.rabbit.android.payments.model.EntityPaymentStatusRequest;

/* JADX INFO: loaded from: classes9.dex */
public interface PDPGateway {
    EntityPaymentStatus getPaymentStatus(EntityPaymentStatusRequest entityPaymentStatusRequest) throws NetworkFailureException, GatewayException;
}
