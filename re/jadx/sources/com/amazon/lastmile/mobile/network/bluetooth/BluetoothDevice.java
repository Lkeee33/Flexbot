package com.amazon.lastmile.mobile.network.bluetooth;

import io.ktor.network.sockets.Socket;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: BluetoothDevice.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothDevice;", "", "getAddress", "", "connectRfcomm", "Lio/ktor/network/sockets/Socket;", "uuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothDevice {
    Object connectRfcomm(String str, Continuation<? super Socket> continuation);

    String getAddress();
}
