package com.amazon.rabbit.pickup.routescaninstructions.contractprovider;

import com.amazon.rabbit.pickup.routescaninstructions.RouteScanInstructionsContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: RouteScanInstructionsContractProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/contractprovider/RouteScanInstructionsContractProvider;", "", "getInputContract", "Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsContract;", "routeInterval", "", "sessionId", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteScanInstructionsContractProvider {
    RouteScanInstructionsContract getInputContract(long routeInterval, String sessionId);
}
