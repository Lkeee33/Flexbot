package com.amazon.lastmile.mobile.network.ble;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BluetoothCentral.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "", "identifier", "", "getIdentifier", "()Ljava/lang/String;", "mtu", "Lkotlinx/coroutines/flow/StateFlow;", "", "getMtu", "()Lkotlinx/coroutines/flow/StateFlow;", "notify", "", "characteristic", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "value", "", "(Lcom/amazon/lastmile/mobile/network/ble/Characteristic;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothCentral {
    String getIdentifier();

    StateFlow<Integer> getMtu();

    Object notify(Characteristic characteristic, byte[] bArr, Continuation<? super Unit> continuation);
}
