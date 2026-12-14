package com.amazon.bivis.middleware.ble.central;

import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import com.amazon.bivis.middleware.ble.ConnectedVehicleProfile;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: CentralConnectivityManagerImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\t8F¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0015\u0010\u0012\u001a\u00020\u0013*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"BLUETOOTH_REENABLE_DELAY_MS", "", "isConnectedVehicle", "", "Landroid/bluetooth/le/ScanResult;", "serviceUuid", "Ljava/util/UUID;", "vehicleId", "", "Landroid/bluetooth/le/ScanRecord;", "getVehicleId$annotations", "(Landroid/bluetooth/le/ScanRecord;)V", "getVehicleId", "(Landroid/bluetooth/le/ScanRecord;)Ljava/lang/String;", "measuredRssi", "", "getMeasuredRssi", "(Landroid/bluetooth/le/ScanRecord;)Ljava/lang/Byte;", "distance", "", "getDistance", "(Landroid/bluetooth/le/ScanResult;)D", "BivisAndroidMiddleware_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CentralConnectivityManagerImplKt {
    public static final long BLUETOOTH_REENABLE_DELAY_MS = 3000;

    public static final double getDistance(ScanResult scanResult) {
        Byte measuredRssi;
        Intrinsics.checkNotNullParameter(scanResult, "<this>");
        ScanRecord scanRecord = scanResult.getScanRecord();
        if (scanRecord == null || (measuredRssi = getMeasuredRssi(scanRecord)) == null) {
            return 0.0d;
        }
        return Math.pow(10.0d, (((double) measuredRssi.byteValue()) - ((double) scanResult.getRssi())) / ((double) 20));
    }

    public static final Byte getMeasuredRssi(ScanRecord scanRecord) {
        Intrinsics.checkNotNullParameter(scanRecord, "<this>");
        byte[] manufacturerSpecificData = scanRecord.getManufacturerSpecificData(ConnectedVehicleProfile.MANUFACTURER_ID);
        if (manufacturerSpecificData != null) {
            return Byte.valueOf(manufacturerSpecificData[0]);
        }
        return null;
    }

    public static final String getVehicleId(ScanRecord scanRecord) {
        Intrinsics.checkNotNullParameter(scanRecord, "<this>");
        byte[] manufacturerSpecificData = scanRecord.getManufacturerSpecificData(ConnectedVehicleProfile.MANUFACTURER_ID);
        if (manufacturerSpecificData != null) {
            return new String(ArraysKt___ArraysJvmKt.copyOfRange(manufacturerSpecificData, 1, manufacturerSpecificData.length), Charsets.UTF_8);
        }
        return null;
    }

    public static /* synthetic */ void getVehicleId$annotations(ScanRecord scanRecord) {
    }

    public static final boolean isConnectedVehicle(ScanResult scanResult, UUID serviceUuid) {
        List<ParcelUuid> serviceUuids;
        Intrinsics.checkNotNullParameter(scanResult, "<this>");
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        ScanRecord scanRecord = scanResult.getScanRecord();
        return (scanRecord == null || (serviceUuids = scanRecord.getServiceUuids()) == null || !serviceUuids.contains(new ParcelUuid(serviceUuid))) ? false : true;
    }
}
