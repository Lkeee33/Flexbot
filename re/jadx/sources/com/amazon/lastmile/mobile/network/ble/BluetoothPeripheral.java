package com.amazon.lastmile.mobile.network.ble;

import com.amazon.rabbit.android.messagebroker.GetUserDataMessageEmitterKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BluetoothPeripheral.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u001eJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180 2\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothPeripheral;", "", "identifier", "", "getIdentifier", "()Ljava/lang/String;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/lastmile/mobile/network/ble/State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "mtu", "", "getMtu", "services", "", "Lcom/amazon/lastmile/mobile/network/ble/Service;", "getServices", "()Ljava/util/List;", "connect", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnect", "read", "", "characteristic", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "(Lcom/amazon/lastmile/mobile/network/ble/Characteristic;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "write", "value", "(Lcom/amazon/lastmile/mobile/network/ble/Characteristic;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", GetUserDataMessageEmitterKt.SUBSCRIBE, "Lkotlinx/coroutines/flow/Flow;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothPeripheral {
    Object connect(Continuation<? super Unit> continuation);

    Object disconnect(Continuation<? super Unit> continuation);

    String getIdentifier();

    StateFlow<Integer> getMtu();

    List<Service> getServices();

    StateFlow<State> getState();

    Object read(Characteristic characteristic, Continuation<? super byte[]> continuation);

    Object subscribe(Characteristic characteristic, Continuation<? super Flow<byte[]>> continuation);

    Object write(Characteristic characteristic, byte[] bArr, Continuation<? super Unit> continuation);
}
