package com.amazon.rabbit.android.onroad.startsearchingforbeacons;

import com.amazon.rabbit.android.iot.beacon.BluetoothBeaconManager;
import com.amazon.rabbit.brics.Interactor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartSearchingForBeaconsInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/startsearchingforbeacons/StartSearchingForBeaconsInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "bluetoothBeaconManager", "Lcom/amazon/rabbit/android/iot/beacon/BluetoothBeaconManager;", "<init>", "(Lcom/amazon/rabbit/android/iot/beacon/BluetoothBeaconManager;)V", "initializeAndStartBeaconDetection", "", "beaconConfig", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StartSearchingForBeaconsInteractor extends Interactor {
    private final BluetoothBeaconManager bluetoothBeaconManager;

    public StartSearchingForBeaconsInteractor(BluetoothBeaconManager bluetoothBeaconManager) {
        Intrinsics.checkNotNullParameter(bluetoothBeaconManager, "bluetoothBeaconManager");
        this.bluetoothBeaconManager = bluetoothBeaconManager;
    }

    public final void initializeAndStartBeaconDetection(String beaconConfig) {
        Intrinsics.checkNotNullParameter(beaconConfig, "beaconConfig");
        this.bluetoothBeaconManager.initializeBeacons(beaconConfig);
        this.bluetoothBeaconManager.startDetection();
    }
}
