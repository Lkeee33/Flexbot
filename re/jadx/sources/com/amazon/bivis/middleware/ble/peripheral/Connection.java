package com.amazon.bivis.middleware.ble.peripheral;

import android.bluetooth.BluetoothDevice;
import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PeripheralConnectivityManagerImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/Connection;", "", DeviceLocationProviderAdapter.PROVIDER_NAME, "Landroid/bluetooth/BluetoothDevice;", "subscription", "", "Ljava/util/UUID;", "<init>", "(Landroid/bluetooth/BluetoothDevice;Ljava/util/List;)V", "getDevice", "()Landroid/bluetooth/BluetoothDevice;", "getSubscription", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Connection {
    private final BluetoothDevice device;
    private final List<UUID> subscription;

    public Connection(BluetoothDevice device, List<UUID> subscription) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        this.device = device;
        this.subscription = subscription;
    }

    public /* synthetic */ Connection(BluetoothDevice bluetoothDevice, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bluetoothDevice, (i2 & 2) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Connection copy$default(Connection connection, BluetoothDevice bluetoothDevice, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bluetoothDevice = connection.device;
        }
        if ((i2 & 2) != 0) {
            list = connection.subscription;
        }
        return connection.copy(bluetoothDevice, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BluetoothDevice getDevice() {
        return this.device;
    }

    public final List<UUID> component2() {
        return this.subscription;
    }

    public final Connection copy(BluetoothDevice device, List<UUID> subscription) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        return new Connection(device, subscription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(Connection.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.bivis.middleware.ble.peripheral.Connection");
        return Intrinsics.areEqual(this.device, ((Connection) other).device);
    }

    public final BluetoothDevice getDevice() {
        return this.device;
    }

    public final List<UUID> getSubscription() {
        return this.subscription;
    }

    public int hashCode() {
        return this.device.hashCode();
    }

    public String toString() {
        return "Connection(device=" + this.device + ", subscription=" + this.subscription + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
