package com.amazon.rabbit.android.business.tasks.cats;

import com.amazon.collectandtransferservice.EnableCashloadResponse;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import kotlin.Metadata;

/* JADX INFO: compiled from: CollectAndTransferServiceGateway.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/tasks/cats/CollectAndTransferServiceGateway;", "", "updateKYCStatus", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "marketplaceId", "", "customerId", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CollectAndTransferServiceGateway {
    EnableCashloadResponse updateKYCStatus(String marketplaceId, String customerId) throws GatewayException;
}
