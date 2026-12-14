package com.amazon.lastmile.mobile.network.ble;

import a.Q$$ExternalSyntheticOutline0;
import android.bluetooth.BluetoothAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidBluetoothAdapter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"checkState", "", "Landroid/bluetooth/BluetoothAdapter;", "expected", "", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AndroidBluetoothAdapterKt {
    public static final void checkState(BluetoothAdapter bluetoothAdapter, int i2) {
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "<this>");
        if (i2 != bluetoothAdapter.getState()) {
            throw new IllegalStateException(Q$$ExternalSyntheticOutline0.m("Bluetooth adapter state is ", checkState$nameFor(bluetoothAdapter.getState()), ", but ", checkState$nameFor(i2), " was required.").toString());
        }
    }

    private static final String checkState$nameFor(int i2) {
        if (i2 == 0) {
            return "Disconnected";
        }
        if (i2 == 1) {
            return "Connecting";
        }
        if (i2 == 2) {
            return "Connected";
        }
        if (i2 == 3) {
            return "Disconnecting";
        }
        switch (i2) {
            case 10:
                return "Off";
            case 11:
                return "TurningOn";
            case 12:
                return "On";
            case 13:
                return "TurningOff";
            default:
                return "Unknown";
        }
    }
}
