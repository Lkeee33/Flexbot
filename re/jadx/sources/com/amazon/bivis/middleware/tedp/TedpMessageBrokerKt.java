package com.amazon.bivis.middleware.tedp;

import com.amazon.lastmile.mobile.network.Protocol;
import kotlin.Metadata;

/* JADX INFO: compiled from: TedpMessageBroker.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"BIVIS_PROTOCOL", "Lcom/amazon/lastmile/mobile/network/Protocol;", "getBIVIS_PROTOCOL", "()Lcom/amazon/lastmile/mobile/network/Protocol;", "BivisAndroidMiddleware_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TedpMessageBrokerKt {
    private static final Protocol BIVIS_PROTOCOL = new Protocol("Bivis", "1.0");

    public static final Protocol getBIVIS_PROTOCOL() {
        return BIVIS_PROTOCOL;
    }
}
