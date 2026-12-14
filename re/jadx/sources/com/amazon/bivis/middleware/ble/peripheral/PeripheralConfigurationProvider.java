package com.amazon.bivis.middleware.ble.peripheral;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PeripheralConfigurationProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u000b\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\fR\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/PeripheralConfigurationProvider;", "", "vin", "Lkotlinx/coroutines/flow/StateFlow;", "", "getVin", "()Lkotlinx/coroutines/flow/StateFlow;", "measuredRSSI", "", "getMeasuredRSSI", "()B", "vehicleId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PeripheralConfigurationProvider {
    byte getMeasuredRSSI();

    StateFlow<String> getVin();

    @Deprecated
    Object vehicleId(Continuation<? super String> continuation);
}
