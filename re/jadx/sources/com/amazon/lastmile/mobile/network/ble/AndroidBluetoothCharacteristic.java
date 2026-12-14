package com.amazon.lastmile.mobile.network.ble;

import android.bluetooth.BluetoothGattCharacteristic;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidBluetoothCharacteristic.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00060\tj\u0002`\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/AndroidBluetoothCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "<init>", "(Landroid/bluetooth/BluetoothGattCharacteristic;)V", "getCharacteristic$public_release", "()Landroid/bluetooth/BluetoothGattCharacteristic;", "uuid", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "getUuid", "()Ljava/util/UUID;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidBluetoothCharacteristic implements Characteristic {
    private final BluetoothGattCharacteristic characteristic;
    private final UUID uuid;

    public AndroidBluetoothCharacteristic(BluetoothGattCharacteristic characteristic) {
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        this.characteristic = characteristic;
        UUID uuid = characteristic.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        this.uuid = uuid;
    }

    /* JADX INFO: renamed from: getCharacteristic$public_release, reason: from getter */
    public final BluetoothGattCharacteristic getCharacteristic() {
        return this.characteristic;
    }

    @Override // com.amazon.lastmile.mobile.network.ble.Characteristic
    public UUID getUuid() {
        return this.uuid;
    }
}
