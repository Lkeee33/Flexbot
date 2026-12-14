package com.scandit.datacapture.id.internal.module.iso_mdl;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeIsoMdlBleSettings {
    final String clientCentralModeUuid;
    final byte[] identValue;
    final boolean isClientCentralModeSupported;
    final boolean isPeripheralServerModeSupported;
    final String peripheralServerModeUuid;

    public NativeIsoMdlBleSettings(boolean z2, boolean z3, String str, String str2, byte[] bArr) {
        this.isPeripheralServerModeSupported = z2;
        this.isClientCentralModeSupported = z3;
        this.peripheralServerModeUuid = str;
        this.clientCentralModeUuid = str2;
        this.identValue = bArr;
    }

    public String getClientCentralModeUuid() {
        return this.clientCentralModeUuid;
    }

    public byte[] getIdentValue() {
        return this.identValue;
    }

    public boolean getIsClientCentralModeSupported() {
        return this.isClientCentralModeSupported;
    }

    public boolean getIsPeripheralServerModeSupported() {
        return this.isPeripheralServerModeSupported;
    }

    public String getPeripheralServerModeUuid() {
        return this.peripheralServerModeUuid;
    }

    public String toString() {
        return "NativeIsoMdlBleSettings{isPeripheralServerModeSupported=" + this.isPeripheralServerModeSupported + ",isClientCentralModeSupported=" + this.isClientCentralModeSupported + ",peripheralServerModeUuid=" + this.peripheralServerModeUuid + ",clientCentralModeUuid=" + this.clientCentralModeUuid + ",identValue=" + this.identValue + VectorFormat.DEFAULT_SUFFIX;
    }
}
