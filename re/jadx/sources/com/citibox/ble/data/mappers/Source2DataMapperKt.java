package com.citibox.ble.data.mappers;

import android.annotation.SuppressLint;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import com.citibox.ble.models.ScanData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Source2DataMapper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¨\u0006\u0003"}, d2 = {"toData", "Lcom/citibox/ble/models/ScanData;", "Landroid/bluetooth/le/ScanResult;", "android-ble_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class Source2DataMapperKt {
    @SuppressLint({"MissingPermission"})
    public static final ScanData toData(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "<this>");
        int rssi = scanResult.getRssi();
        String address = scanResult.getDevice().getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        String name = scanResult.getDevice().getName();
        if (name == null) {
            ScanRecord scanRecord = scanResult.getScanRecord();
            name = scanRecord != null ? scanRecord.getDeviceName() : null;
        }
        return new ScanData(rssi, address, name);
    }
}
