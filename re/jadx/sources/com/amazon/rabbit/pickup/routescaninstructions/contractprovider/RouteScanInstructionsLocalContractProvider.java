package com.amazon.rabbit.pickup.routescaninstructions.contractprovider;

import com.amazon.rabbit.pickup.routescaninstructions.RouteScanInstructionsContract;
import com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteScanInstructionsLocalContractProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/contractprovider/RouteScanInstructionsLocalContractProvider;", "Lcom/amazon/rabbit/pickup/routescaninstructions/contractprovider/RouteScanInstructionsContractProvider;", "metricsHelper", "Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;", "<init>", "(Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;)V", "getInputContract", "Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsContract;", "routeInterval", "", "sessionId", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RouteScanInstructionsLocalContractProvider implements RouteScanInstructionsContractProvider {
    private final PUBRMetricsHelper metricsHelper;

    @Inject
    public RouteScanInstructionsLocalContractProvider(PUBRMetricsHelper metricsHelper) {
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        this.metricsHelper = metricsHelper;
    }

    @Override // com.amazon.rabbit.pickup.routescaninstructions.contractprovider.RouteScanInstructionsContractProvider
    public RouteScanInstructionsContract getInputContract(long routeInterval, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new RouteScanInstructionsContract(routeInterval, sessionId, this.metricsHelper);
    }
}
