package com.amazon.bivis.middleware.ble.central;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import androidx.core.app.NotificationCompat;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: KCentralGatt.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H¦@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H¦@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H¦@¢\u0006\u0002\u0010'J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H¦@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020*2\u0006\u0010+\u001a\u00020*H¦@¢\u0006\u0002\u0010,J\u000e\u0010.\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\"J\u0016\u0010/\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H¦@¢\u0006\u0002\u0010'J\u0016\u00100\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H¦@¢\u0006\u0002\u0010'R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u00061À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGatt;", "Lcom/amazon/bivis/middleware/ble/central/SuspendClosable;", "serviceUuid", "Ljava/util/UUID;", "getServiceUuid", "()Ljava/util/UUID;", "connectionState", "Lkotlinx/coroutines/flow/Flow;", "", "getConnectionState", "()Lkotlinx/coroutines/flow/Flow;", "characteristicChanges", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicChanged;", "getCharacteristicChanges", "()Lkotlinx/coroutines/flow/SharedFlow;", "connectionUpdates", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnConnectionUpdated;", "getConnectionUpdates", "services", "", "Landroid/bluetooth/BluetoothGattService;", "getServices", "()Ljava/util/List;", "connect", "", "autoConnect", NotificationCompat.CATEGORY_TRANSPORT, "", "(ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestMtu", "mtu", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "discoverServices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCharacteristic", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicRead;", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "(Landroid/bluetooth/BluetoothGattCharacteristic;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeCharacteristic", "readDescriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "(Landroid/bluetooth/BluetoothGattDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeDescriptor", "close", "enableCharacteristicNotification", "isCharacteristicNotificationEnabled", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KCentralGatt extends SuspendClosable {
    @Override // com.amazon.bivis.middleware.ble.central.SuspendClosable
    Object close(Continuation<? super Unit> continuation);

    Object connect(boolean z2, int i2, Continuation<? super Unit> continuation);

    Object discoverServices(Continuation<? super List<? extends BluetoothGattService>> continuation);

    Object enableCharacteristicNotification(BluetoothGattCharacteristic bluetoothGattCharacteristic, Continuation<? super Unit> continuation);

    SharedFlow<KCentralGattEvent.OnCharacteristicChanged> getCharacteristicChanges();

    Flow<Boolean> getConnectionState();

    SharedFlow<KCentralGattEvent.OnConnectionUpdated> getConnectionUpdates();

    UUID getServiceUuid();

    List<BluetoothGattService> getServices();

    Object isCharacteristicNotificationEnabled(BluetoothGattCharacteristic bluetoothGattCharacteristic, Continuation<? super Boolean> continuation);

    Object readCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, Continuation<? super KCentralGattEvent.OnCharacteristicRead> continuation);

    Object readDescriptor(BluetoothGattDescriptor bluetoothGattDescriptor, Continuation<? super BluetoothGattDescriptor> continuation);

    Object requestMtu(int i2, Continuation<? super Integer> continuation);

    Object writeCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, Continuation<? super Unit> continuation);

    Object writeDescriptor(BluetoothGattDescriptor bluetoothGattDescriptor, Continuation<? super BluetoothGattDescriptor> continuation);
}
