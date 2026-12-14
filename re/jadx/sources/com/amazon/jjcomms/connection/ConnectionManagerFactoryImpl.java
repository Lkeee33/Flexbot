package com.amazon.jjcomms.connection;

import com.amazon.jjcomms.datamodels.DeviceType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/jjcomms/connection/ConnectionManagerFactoryImpl;", "Lcom/amazon/jjcomms/connection/ConnectionManager$Factory;", "clientConnectionManager", "Lkotlin/Function1;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "Lcom/amazon/jjcomms/connection/ClientConnectionManager;", "serverConnectionManager", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "Lcom/amazon/jjcomms/connection/ServerConnectionManager;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "create", "Lcom/amazon/jjcomms/connection/ConnectionManager;", "type", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectionManagerFactoryImpl implements ConnectionManager.Factory {
    private final Function1<DeviceType.Client, ClientConnectionManager> clientConnectionManager;
    private final Function1<DeviceType.Server, ServerConnectionManager> serverConnectionManager;

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionManagerFactoryImpl(Function1<? super DeviceType.Client, ClientConnectionManager> clientConnectionManager, Function1<? super DeviceType.Server, ServerConnectionManager> serverConnectionManager) {
        Intrinsics.checkNotNullParameter(clientConnectionManager, "clientConnectionManager");
        Intrinsics.checkNotNullParameter(serverConnectionManager, "serverConnectionManager");
        this.clientConnectionManager = clientConnectionManager;
        this.serverConnectionManager = serverConnectionManager;
    }

    @Override // com.amazon.jjcomms.connection.ConnectionManager.Factory
    public ConnectionManager create(DeviceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof DeviceType.Client) {
            return this.clientConnectionManager.invoke(type);
        }
        if (type instanceof DeviceType.Server) {
            return this.serverConnectionManager.invoke(type);
        }
        throw new NoWhenBranchMatchedException();
    }
}
