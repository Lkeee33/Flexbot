package com.amazon.lastmile.mobile.network.bluetooth;

import com.amazon.lastmile.mobile.logging.Logger;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import io.ktor.network.sockets.ServerSocket;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: BluetoothAdapter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothAdapter;", "", "logger", "Lcom/amazon/lastmile/mobile/logging/Logger;", "getLogger", "()Lcom/amazon/lastmile/mobile/logging/Logger;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "getAddress", "()Ljava/lang/String;", "getRemoteDevice", "Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothDevice;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bindRfcomm", "Lio/ktor/network/sockets/ServerSocket;", "uuid", "discover", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothDeviceDiscovered;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothAdapter {
    ServerSocket bindRfcomm(String uuid);

    Flow<BluetoothDeviceDiscovered> discover();

    String getAddress();

    Logger getLogger();

    Object getRemoteDevice(String str, Continuation<? super BluetoothDevice> continuation);
}
