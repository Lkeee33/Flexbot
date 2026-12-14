package com.amazon.bivis.middleware.ble.peripheral;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.bivis.middleware.ble.central.SuspendClosable;
import com.amazon.bivis.middleware.utils.SubjectFlow;
import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: KPeripheralGatt.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H¦@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH&J \u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u001bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGatt;", "Lcom/amazon/bivis/middleware/ble/central/SuspendClosable;", DeviceLocationProviderAdapter.PROVIDER_NAME, "Landroid/bluetooth/BluetoothDevice;", "getDevice", "()Landroid/bluetooth/BluetoothDevice;", "connectionStateChannel", "Lcom/amazon/bivis/middleware/utils/SubjectFlow;", "", "getConnectionStateChannel", "()Lcom/amazon/bivis/middleware/utils/SubjectFlow;", "eventsChannel", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent;", "getEventsChannel", "()Lkotlinx/coroutines/flow/SharedFlow;", "getService", "Landroid/bluetooth/BluetoothGattService;", "uuid", "Ljava/util/UUID;", "notifyCharacteristicChanged", "", "char", "Landroid/bluetooth/BluetoothGattCharacteristic;", "(Landroid/bluetooth/BluetoothGattCharacteristic;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onNotificationSent", "status", "", "onCharacteristicWritten", "characteristic", TypedValues.CycleType.S_WAVE_OFFSET, "value", "", "onMtuChanged", "mtu", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KPeripheralGatt extends SuspendClosable {
    SubjectFlow<Boolean> getConnectionStateChannel();

    BluetoothDevice getDevice();

    SharedFlow<KPeripheralGattEvent> getEventsChannel();

    BluetoothGattService getService(UUID uuid);

    Object notifyCharacteristicChanged(BluetoothGattCharacteristic bluetoothGattCharacteristic, Continuation<? super Unit> continuation);

    void onCharacteristicWritten(BluetoothGattCharacteristic characteristic, int offset, byte[] value);

    void onMtuChanged(int mtu);

    void onNotificationSent(int status);
}
