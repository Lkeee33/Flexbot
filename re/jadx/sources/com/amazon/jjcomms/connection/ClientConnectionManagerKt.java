package com.amazon.jjcomms.connection;

import com.amazon.jjcomms.datamodels.ConnectionState;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: ClientConnectionManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"skipAutoReconnect", "", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "getSkipAutoReconnect", "(Lcom/amazon/jjcomms/datamodels/ConnectionState;)Z", "jj-comms_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ClientConnectionManagerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSkipAutoReconnect(ConnectionState connectionState) {
        return SetsKt__SetsKt.setOf((Object[]) new ConnectionState[]{ConnectionState.NoPairedDevice.INSTANCE, ConnectionState.DisconnectedManually.INSTANCE}).contains(connectionState) || (connectionState instanceof ConnectionState.Connected);
    }
}
