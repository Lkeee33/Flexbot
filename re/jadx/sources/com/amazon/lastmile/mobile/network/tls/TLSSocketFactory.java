package com.amazon.lastmile.mobile.network.tls;

import io.ktor.network.sockets.Connection;
import io.ktor.network.sockets.Socket;
import kotlin.Metadata;

/* JADX INFO: compiled from: TLSSocketFactory.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/tls/TLSSocketFactory;", "", "create", "Lio/ktor/network/sockets/Socket;", "connection", "Lio/ktor/network/sockets/Connection;", "isClient", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TLSSocketFactory {
    Socket create(Connection connection, boolean isClient);
}
