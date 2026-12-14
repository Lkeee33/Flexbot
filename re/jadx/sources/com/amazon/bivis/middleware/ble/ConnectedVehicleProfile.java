package com.amazon.bivis.middleware.ble;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GattProfiles.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/bivis/middleware/ble/ConnectedVehicleProfile;", "", "<init>", "()V", "MANUFACTURER_ID", "", "SERVICE", "Ljava/util/UUID;", "getSERVICE", "()Ljava/util/UUID;", "SERVICE_PROVISIONING", "getSERVICE_PROVISIONING", "RECEIVE", "getRECEIVE", "ACK_RECEIVE", "getACK_RECEIVE", "SEND", "getSEND", "ACK_SEND", "getACK_SEND", "createService", "Landroid/bluetooth/BluetoothGattService;", "serviceUuid", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectedVehicleProfile {
    private static final UUID ACK_RECEIVE;
    private static final UUID ACK_SEND;
    public static final ConnectedVehicleProfile INSTANCE = new ConnectedVehicleProfile();
    public static final int MANUFACTURER_ID = 14192;
    private static final UUID RECEIVE;
    private static final UUID SEND;
    private static final UUID SERVICE;
    private static final UUID SERVICE_PROVISIONING;

    static {
        UUID uuidFromString = UUID.fromString("00003770-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        SERVICE = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("00003771-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        SERVICE_PROVISIONING = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("00003010-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString3, "fromString(...)");
        RECEIVE = uuidFromString3;
        UUID uuidFromString4 = UUID.fromString("00003011-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString4, "fromString(...)");
        ACK_RECEIVE = uuidFromString4;
        UUID uuidFromString5 = UUID.fromString("00003020-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString5, "fromString(...)");
        SEND = uuidFromString5;
        UUID uuidFromString6 = UUID.fromString("00003021-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString6, "fromString(...)");
        ACK_SEND = uuidFromString6;
    }

    private ConnectedVehicleProfile() {
    }

    public final BluetoothGattService createService(UUID serviceUuid) {
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        BluetoothGattService bluetoothGattService = new BluetoothGattService(serviceUuid, 0);
        bluetoothGattService.addCharacteristic(new BluetoothGattCharacteristic(RECEIVE, 8, 16));
        BluetoothGattCharacteristic bluetoothGattCharacteristic = new BluetoothGattCharacteristic(ACK_RECEIVE, 16, 1);
        GattProfile gattProfile = GattProfile.INSTANCE;
        bluetoothGattCharacteristic.addDescriptor(new BluetoothGattDescriptor(gattProfile.getCLIENT_CONFIG(), 17));
        bluetoothGattService.addCharacteristic(bluetoothGattCharacteristic);
        BluetoothGattCharacteristic bluetoothGattCharacteristic2 = new BluetoothGattCharacteristic(SEND, 16, 1);
        bluetoothGattCharacteristic2.addDescriptor(new BluetoothGattDescriptor(gattProfile.getCLIENT_CONFIG(), 17));
        bluetoothGattService.addCharacteristic(bluetoothGattCharacteristic2);
        bluetoothGattService.addCharacteristic(new BluetoothGattCharacteristic(ACK_SEND, 8, 16));
        return bluetoothGattService;
    }

    public final UUID getACK_RECEIVE() {
        return ACK_RECEIVE;
    }

    public final UUID getACK_SEND() {
        return ACK_SEND;
    }

    public final UUID getRECEIVE() {
        return RECEIVE;
    }

    public final UUID getSEND() {
        return SEND;
    }

    public final UUID getSERVICE() {
        return SERVICE;
    }

    public final UUID getSERVICE_PROVISIONING() {
        return SERVICE_PROVISIONING;
    }
}
