package com.amazon.lastmile.mobile.ble.integration;

import com.amazon.lastmile.mobile.network.Transport;
import com.amazon.lastmile.mobile.network.ble.transport.BleTransportKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: BleTransportComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/ble/integration/BleTransportComponent;", "", "providesBluetoothTransport", "Lcom/amazon/lastmile/mobile/network/Transport;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BleTransportComponent {

    /* JADX INFO: compiled from: BleTransportComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Transport providesBluetoothTransport(BleTransportComponent bleTransportComponent) {
            return BleTransportComponent.super.providesBluetoothTransport();
        }
    }

    default Transport providesBluetoothTransport() {
        return BleTransportKt.ble();
    }
}
