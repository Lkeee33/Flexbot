package com.citibox.courier.sdk.core.domain.factories;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DomainFactory.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/citibox/courier/sdk/core/domain/factories/BluetoothAdapterFactory;", "Lcom/citibox/courier/sdk/core/domain/factories/DomainFactory;", "Landroid/bluetooth/BluetoothAdapter;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "create", "android-sdk-couriers-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BluetoothAdapterFactory implements DomainFactory<BluetoothAdapter> {
    private final Context context;

    public BluetoothAdapterFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.citibox.courier.sdk.core.domain.factories.DomainFactory
    public BluetoothAdapter create() {
        Object systemService = this.context.getSystemService(DeviceInformationInspector.BLUETOOTH);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        Intrinsics.checkNotNull(adapter);
        return adapter;
    }
}
