package com.amazon.rabbit.android.business.tasks.getRelatedTrs;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import kotlin.Metadata;

/* JADX INFO: compiled from: TrAndItemsProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/tasks/getRelatedTrs/TrAndItemsProvider;", "", "getRelatedTRandItems", "Lcom/amazon/rabbit/android/business/tasks/getRelatedTrs/RelatedTrAndItems;", "scannableId", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TrAndItemsProvider {
    RelatedTrAndItems getRelatedTRandItems(String scannableId) throws GatewayException, NetworkFailureException;
}
