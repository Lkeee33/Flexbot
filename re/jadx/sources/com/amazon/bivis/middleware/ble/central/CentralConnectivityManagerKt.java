package com.amazon.bivis.middleware.ble.central;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.amazon.bivis.middleware.ble.ConnectedVehicleProfile;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CentralConnectivityManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\n\u0010\b\"\u0015\u0010\u000b\u001a\u00020\u0006*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\f\u0010\b\"\u0015\u0010\r\u001a\u00020\u0006*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"connectedVehicleService", "Landroid/bluetooth/BluetoothGattService;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGatt;", "getConnectedVehicleService", "(Lcom/amazon/bivis/middleware/ble/central/KCentralGatt;)Landroid/bluetooth/BluetoothGattService;", "receiveChar", "Landroid/bluetooth/BluetoothGattCharacteristic;", "getReceiveChar", "(Landroid/bluetooth/BluetoothGattService;)Landroid/bluetooth/BluetoothGattCharacteristic;", "ackReceiveChar", "getAckReceiveChar", "sendChar", "getSendChar", "ackSendChar", "getAckSendChar", "BivisAndroidMiddleware_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CentralConnectivityManagerKt {
    public static final BluetoothGattCharacteristic getAckReceiveChar(BluetoothGattService bluetoothGattService) {
        Intrinsics.checkNotNullParameter(bluetoothGattService, "<this>");
        List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
        Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
        for (Object obj : characteristics) {
            BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) obj;
            if (Intrinsics.areEqual(bluetoothGattCharacteristic.getUuid(), ConnectedVehicleProfile.INSTANCE.getACK_RECEIVE())) {
                Intrinsics.checkNotNullExpressionValue(obj, "first(...)");
                return bluetoothGattCharacteristic;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final BluetoothGattCharacteristic getAckSendChar(BluetoothGattService bluetoothGattService) {
        Intrinsics.checkNotNullParameter(bluetoothGattService, "<this>");
        List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
        Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
        for (Object obj : characteristics) {
            BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) obj;
            if (Intrinsics.areEqual(bluetoothGattCharacteristic.getUuid(), ConnectedVehicleProfile.INSTANCE.getACK_SEND())) {
                Intrinsics.checkNotNullExpressionValue(obj, "first(...)");
                return bluetoothGattCharacteristic;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final BluetoothGattService getConnectedVehicleService(KCentralGatt kCentralGatt) {
        Intrinsics.checkNotNullParameter(kCentralGatt, "<this>");
        for (BluetoothGattService bluetoothGattService : kCentralGatt.getServices()) {
            if (Intrinsics.areEqual(bluetoothGattService.getUuid(), kCentralGatt.getServiceUuid())) {
                return bluetoothGattService;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final BluetoothGattCharacteristic getReceiveChar(BluetoothGattService bluetoothGattService) {
        Intrinsics.checkNotNullParameter(bluetoothGattService, "<this>");
        List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
        Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
        for (Object obj : characteristics) {
            BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) obj;
            if (Intrinsics.areEqual(bluetoothGattCharacteristic.getUuid(), ConnectedVehicleProfile.INSTANCE.getRECEIVE())) {
                Intrinsics.checkNotNullExpressionValue(obj, "first(...)");
                return bluetoothGattCharacteristic;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final BluetoothGattCharacteristic getSendChar(BluetoothGattService bluetoothGattService) {
        Intrinsics.checkNotNullParameter(bluetoothGattService, "<this>");
        List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
        Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
        for (Object obj : characteristics) {
            BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) obj;
            if (Intrinsics.areEqual(bluetoothGattCharacteristic.getUuid(), ConnectedVehicleProfile.INSTANCE.getSEND())) {
                Intrinsics.checkNotNullExpressionValue(obj, "first(...)");
                return bluetoothGattCharacteristic;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
