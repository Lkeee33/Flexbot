package io.ktor.network.sockets;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SocketAddressJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class InetSocketAddress extends SocketAddress {
    public final java.net.InetSocketAddress address;

    public InetSocketAddress(String hostname, int i2) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        java.net.InetSocketAddress address = new java.net.InetSocketAddress(hostname, i2);
        Intrinsics.checkNotNullParameter(address, "address");
        super(0);
        this.address = address;
    }

    public static InetSocketAddress copy$default(InetSocketAddress inetSocketAddress, String hostname, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            hostname = inetSocketAddress.address.getHostName();
            Intrinsics.checkNotNullExpressionValue(hostname, "address.hostName");
        }
        if ((i3 & 2) != 0) {
            i2 = inetSocketAddress.address.getPort();
        }
        inetSocketAddress.getClass();
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return new InetSocketAddress(hostname, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(InetSocketAddress.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.network.sockets.InetSocketAddress");
        return Intrinsics.areEqual(this.address, ((InetSocketAddress) obj).address);
    }

    public final int hashCode() {
        return this.address.hashCode();
    }

    public final String toString() {
        String string = this.address.toString();
        Intrinsics.checkNotNullExpressionValue(string, "address.toString()");
        return string;
    }
}
