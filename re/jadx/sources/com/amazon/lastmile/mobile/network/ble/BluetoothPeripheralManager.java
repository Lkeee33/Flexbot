package com.amazon.lastmile.mobile.network.ble;

import com.amazon.eva.core.internal.config.ConfigurationConstants;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: BluetoothPeripheralManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0082\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\b\u0012\u00060\rj\u0002`\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\b\u0012\u00060\rj\u0002`\u000e\u0018\u00010\u0010H¦@¢\u0006\u0004\b\u0013\u0010\u0014J6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0015\u001a\u00060\rj\u0002`\u000e2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120\u0016H¦@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothPeripheralManager;", "", "", "isConnectable", "isDiscoverable", "", "durationMillis", "Lcom/amazon/lastmile/mobile/network/ble/AdvertisingMode;", ConfigurationConstants.AttrKeys.mode, "", "", "", "manufactureData", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "serviceData", "", "serviceUuids", "", "advertise", "(ZZJLcom/amazon/lastmile/mobile/network/ble/AdvertisingMode;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uuid", "Lkotlin/Function1;", "Lcom/amazon/lastmile/mobile/network/ble/ServiceBuilder;", "configure", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "addService", "(Ljava/util/UUID;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothPeripheralManager {

    /* JADX INFO: compiled from: BluetoothPeripheralManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object advertise$default(BluetoothPeripheralManager bluetoothPeripheralManager, boolean z2, boolean z3, long j2, AdvertisingMode advertisingMode, Map map, Map map2, List list, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: advertise");
        }
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        if ((i2 & 2) != 0) {
            z3 = true;
        }
        if ((i2 & 4) != 0) {
            j2 = 0;
        }
        if ((i2 & 8) != 0) {
            advertisingMode = AdvertisingMode.BALANCED;
        }
        if ((i2 & 16) != 0) {
            map = null;
        }
        if ((i2 & 32) != 0) {
            map2 = null;
        }
        if ((i2 & 64) != 0) {
            list = null;
        }
        return bluetoothPeripheralManager.advertise(z2, z3, j2, advertisingMode, map, map2, list, continuation);
    }

    Object addService(UUID uuid, Function1<? super ServiceBuilder, Unit> function1, Continuation<? super Flow<? extends BluetoothCentralRequest>> continuation);

    Object advertise(boolean z2, boolean z3, long j2, AdvertisingMode advertisingMode, Map<Integer, byte[]> map, Map<UUID, byte[]> map2, List<UUID> list, Continuation<? super Unit> continuation);
}
