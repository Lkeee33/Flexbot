package com.amazon.jjcomms.connection;

import com.amazon.jjcomms.datamodels.DevicePair;
import com.amazon.jjcomms.datamodels.DeviceType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothConnector.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnectorFactoryImpl;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$Factory;", "clientBluetoothConnector", "Lkotlin/Function1;", "Lcom/amazon/jjcomms/datamodels/DevicePair;", "Lcom/amazon/jjcomms/connection/ClientBluetoothConnector;", "serverBluetoothConnector", "Lcom/amazon/jjcomms/connection/ServerBluetoothConnector;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "create", "Lcom/amazon/jjcomms/connection/BluetoothConnector;", "devicePair", "myRole", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BluetoothConnectorFactoryImpl implements BluetoothConnector.Factory {
    private final Function1<DevicePair, ClientBluetoothConnector> clientBluetoothConnector;
    private final Function1<DevicePair, ServerBluetoothConnector> serverBluetoothConnector;

    /* JADX WARN: Multi-variable type inference failed */
    public BluetoothConnectorFactoryImpl(Function1<? super DevicePair, ClientBluetoothConnector> clientBluetoothConnector, Function1<? super DevicePair, ServerBluetoothConnector> serverBluetoothConnector) {
        Intrinsics.checkNotNullParameter(clientBluetoothConnector, "clientBluetoothConnector");
        Intrinsics.checkNotNullParameter(serverBluetoothConnector, "serverBluetoothConnector");
        this.clientBluetoothConnector = clientBluetoothConnector;
        this.serverBluetoothConnector = serverBluetoothConnector;
    }

    @Override // com.amazon.jjcomms.connection.BluetoothConnector.Factory
    public BluetoothConnector create(DevicePair devicePair, DeviceType myRole) {
        Intrinsics.checkNotNullParameter(devicePair, "devicePair");
        Intrinsics.checkNotNullParameter(myRole, "myRole");
        if (myRole instanceof DeviceType.Client) {
            return this.clientBluetoothConnector.invoke(devicePair);
        }
        if (myRole instanceof DeviceType.Server) {
            return this.serverBluetoothConnector.invoke(devicePair);
        }
        throw new NoWhenBranchMatchedException();
    }
}
