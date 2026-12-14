package com.amazon.rabbit.android.business.bottledeposit;

import com.amazon.deposits.model.DepositRefundOrder;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import kotlin.Metadata;

/* JADX INFO: compiled from: DepositRefundOrderServiceGateway.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/bottledeposit/DepositRefundOrderServiceGateway;", "", "createOrderTransaction", "", "depositRefundOrder", "Lcom/amazon/deposits/model/DepositRefundOrder;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DepositRefundOrderServiceGateway {
    void createOrderTransaction(DepositRefundOrder depositRefundOrder) throws NetworkFailureException, GatewayException;
}
