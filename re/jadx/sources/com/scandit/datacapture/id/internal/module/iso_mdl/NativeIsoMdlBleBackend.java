package com.scandit.datacapture.id.internal.module.iso_mdl;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIsoMdlBleBackend {
    public abstract void checkRequirements();

    public abstract void connect(NativeIsoMdlBleSettings nativeIsoMdlBleSettings);

    public abstract void disconnect();

    public abstract boolean isBluetoothSupported();

    public abstract void setListener(NativeIsoMdlBleListener nativeIsoMdlBleListener);

    public abstract void write(byte[] bArr);
}
