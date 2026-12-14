package com.amazon.camel.droid.blemanager;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import com.amazon.camel.droid.blemanager.exceptions.BLEManagerException;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes23.dex */
public interface BLERemoteGattServer extends CommunicationServer<BluetoothGattCallback> {
    void close() throws BLEManagerException;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.camel.droid.blemanager.CommunicationServer
    void connect(BluetoothGattCallback bluetoothGattCallback);

    @Override // com.amazon.camel.droid.blemanager.CommunicationServer
    void disconnect() throws BLEManagerException;

    void discoverServices() throws BLEManagerException;

    void enableNotifications(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z2) throws BLEManagerException;

    boolean getIsCommandWriteInProgress();

    void notifyCommandCompletion();

    boolean readCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic);

    void readRemoteRssi();

    void setGatt(BluetoothGatt bluetoothGatt);

    void setIsCommandWriteInProgress(boolean z2);

    ListenableFuture<Void> writeCharacteristics(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) throws BLEManagerException;
}
