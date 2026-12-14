package com.amazon.rabbitjj.bluetooth;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BluetoothPairingMonitor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/bluetooth/BluetoothPairingMonitor;", "", "signal", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbitjj/bluetooth/PairingSignal;", "getSignal", "()Lkotlinx/coroutines/flow/StateFlow;", "start", "", "end", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BluetoothPairingMonitor {
    void end();

    StateFlow<PairingSignal> getSignal();

    void start();
}
