package aws.smithy.kotlin.runtime.net;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HostResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HostAddress {
    public final IpAddr address;
    public final String hostname;

    public HostAddress(String hostname, IpAddr address) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(address, "address");
        this.hostname = hostname;
        this.address = address;
    }

    public static HostAddress copy$default(HostAddress hostAddress, String hostname, IpAddr address, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            hostname = hostAddress.hostname;
        }
        if ((i2 & 2) != 0) {
            address = hostAddress.address;
        }
        hostAddress.getClass();
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(address, "address");
        return new HostAddress(hostname, address);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HostAddress)) {
            return false;
        }
        HostAddress hostAddress = (HostAddress) obj;
        return Intrinsics.areEqual(this.hostname, hostAddress.hostname) && Intrinsics.areEqual(this.address, hostAddress.address);
    }

    public final int hashCode() {
        return this.address.hashCode() + (this.hostname.hashCode() * 31);
    }

    public final String toString() {
        return "HostAddress(hostname=" + this.hostname + ", address=" + this.address + ')';
    }
}
