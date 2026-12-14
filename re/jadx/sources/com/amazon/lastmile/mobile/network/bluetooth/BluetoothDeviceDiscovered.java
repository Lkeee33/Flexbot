package com.amazon.lastmile.mobile.network.bluetooth;

import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothAdapter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothDeviceDiscovered;", "", DeviceLocationProviderAdapter.PROVIDER_NAME, "Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothDevice;", "name", "", "rssi", "", "<init>", "(Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothDevice;Ljava/lang/String;I)V", "getDevice", "()Lcom/amazon/lastmile/mobile/network/bluetooth/BluetoothDevice;", "getName", "()Ljava/lang/String;", "getRssi", "()I", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothDeviceDiscovered {
    private final BluetoothDevice device;
    private final String name;
    private final int rssi;

    public BluetoothDeviceDiscovered(BluetoothDevice device, String str, int i2) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.device = device;
        this.name = str;
        this.rssi = i2;
    }

    public final BluetoothDevice getDevice() {
        return this.device;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRssi() {
        return this.rssi;
    }
}
