package com.squareup.okhttp;

import com.amazon.rabbit.android.error.ErrorCode;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes19.dex */
public final class Route {
    public final Address address;
    public final ConnectionSpec connectionSpec;
    public final InetSocketAddress inetSocketAddress;
    public final Proxy proxy;
    public final boolean shouldSendTlsFallbackIndicator;

    public Route(Address address, Proxy proxy, InetSocketAddress inetSocketAddress, ConnectionSpec connectionSpec, boolean z2) {
        if (address == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        if (connectionSpec == null) {
            throw new NullPointerException("connectionConfiguration == null");
        }
        this.address = address;
        this.proxy = proxy;
        this.inetSocketAddress = inetSocketAddress;
        this.connectionSpec = connectionSpec;
        this.shouldSendTlsFallbackIndicator = z2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Route) {
            Route route = (Route) obj;
            if (this.address.equals(route.address) && this.proxy.equals(route.proxy) && this.inetSocketAddress.equals(route.inetSocketAddress) && this.connectionSpec.equals(route.connectionSpec) && this.shouldSendTlsFallbackIndicator == route.shouldSendTlsFallbackIndicator) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.connectionSpec.hashCode() + ((this.inetSocketAddress.hashCode() + ((this.proxy.hashCode() + ((this.address.hashCode() + ErrorCode.SYNC_EES) * 31)) * 31)) * 31)) * 31) + (this.shouldSendTlsFallbackIndicator ? 1 : 0);
    }
}
