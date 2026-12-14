package com.amazon.lastmile.mobile.network.ble;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidBluetoothService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\u00060\u0007j\u0002`\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/AndroidBluetoothService;", "Lcom/amazon/lastmile/mobile/network/ble/Service;", "service", "Landroid/bluetooth/BluetoothGattService;", "<init>", "(Landroid/bluetooth/BluetoothGattService;)V", "uuid", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "getUuid", "()Ljava/util/UUID;", "characteristics", "", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "getCharacteristics", "()Ljava/util/List;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidBluetoothService implements Service {
    private final List<Characteristic> characteristics;
    private final BluetoothGattService service;

    public AndroidBluetoothService(BluetoothGattService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        List<BluetoothGattCharacteristic> characteristics = service.getCharacteristics();
        Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
        List<BluetoothGattCharacteristic> list = characteristics;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : list) {
            Intrinsics.checkNotNull(bluetoothGattCharacteristic);
            arrayList.add(new AndroidBluetoothCharacteristic(bluetoothGattCharacteristic));
        }
        this.characteristics = arrayList;
    }

    @Override // com.amazon.lastmile.mobile.network.ble.Service
    public List<Characteristic> getCharacteristics() {
        return this.characteristics;
    }

    @Override // com.amazon.lastmile.mobile.network.ble.Service
    public UUID getUuid() {
        UUID uuid = this.service.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        return uuid;
    }
}
