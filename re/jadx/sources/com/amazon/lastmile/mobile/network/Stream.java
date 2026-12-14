package com.amazon.lastmile.mobile.network;

import com.amazon.lastmile.mobile.network.io.Sink;
import com.amazon.lastmile.mobile.network.io.Source;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: Stream.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\b\u0010\u0014\u001a\u00020\u0015H&R\u0016\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Stream;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "remoteIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "getRemoteIdentifier", "()Ljava/util/UUID;", "protocol", "Lcom/amazon/lastmile/mobile/network/Protocol;", "getProtocol", "()Lcom/amazon/lastmile/mobile/network/Protocol;", "incoming", "Lcom/amazon/lastmile/mobile/network/io/Source;", "getIncoming", "()Lcom/amazon/lastmile/mobile/network/io/Source;", "outgoing", "Lcom/amazon/lastmile/mobile/network/io/Sink;", "getOutgoing", "()Lcom/amazon/lastmile/mobile/network/io/Sink;", "close", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Stream extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    Source getIncoming();

    Sink getOutgoing();

    Protocol getProtocol();

    UUID getRemoteIdentifier();
}
