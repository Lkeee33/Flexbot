package com.amazon.bivis.middleware.ble;

import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BondMonitor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BondMonitor;", "", "bondedDevices", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/amazon/bivis/middleware/ble/BondMonitor$BondedDevice;", "getBondedDevices", "()Lkotlinx/coroutines/flow/StateFlow;", "start", "", "stop", "BondedDevice", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BondMonitor {

    /* JADX INFO: compiled from: BondMonitor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BondMonitor$BondedDevice;", "", "name", "", "getName", "()Ljava/lang/String;", "removeBond", "", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface BondedDevice {
        String getName();

        void removeBond();
    }

    StateFlow<List<BondedDevice>> getBondedDevices();

    void start();

    void stop();
}
