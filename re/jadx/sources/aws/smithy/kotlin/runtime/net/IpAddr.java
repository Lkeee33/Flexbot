package aws.smithy.kotlin.runtime.net;

import kotlin.Metadata;

/* JADX INFO: compiled from: IpAddr.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Laws/smithy/kotlin/runtime/net/IpAddr;", "", "<init>", "()V", "Companion", "Laws/smithy/kotlin/runtime/net/IpV4Addr;", "Laws/smithy/kotlin/runtime/net/IpV6Addr;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class IpAddr {
    private IpAddr() {
    }

    public /* synthetic */ IpAddr(int i2) {
        this();
    }

    public abstract byte[] getOctets();

    public abstract boolean isLoopBack();
}
