package com.amazon.lastmile.mobile.network.ble;

import java.util.List;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: Advertisement.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00182\n\u0010\u001c\u001a\u00060\u0013j\u0002`\u0014H&J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\fH&J\b\u0010\u001f\u001a\u00020 H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0011\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/Advertisement;", "", "name", "", "getName", "()Ljava/lang/String;", "identifier", "getIdentifier", "isConnectable", "", "()Ljava/lang/Boolean;", "rssi", "", "getRssi", "()Ljava/lang/Integer;", "txPower", "getTxPower", "uuids", "", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "getUuids", "()Ljava/util/List;", "manufacturerData", "", "getManufacturerData", "()[B", "getServiceData", "uuid", "getManufacturerSpecificData", "manufacturerId", "getPeripheral", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothPeripheral;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Advertisement {
    String getIdentifier();

    byte[] getManufacturerData();

    byte[] getManufacturerSpecificData(int manufacturerId);

    String getName();

    BluetoothPeripheral getPeripheral();

    Integer getRssi();

    byte[] getServiceData(UUID uuid);

    Integer getTxPower();

    List<UUID> getUuids();

    Boolean isConnectable();
}
