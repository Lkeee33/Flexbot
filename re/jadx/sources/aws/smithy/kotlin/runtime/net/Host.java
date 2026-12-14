package aws.smithy.kotlin.runtime.net;

import com.amazon.weblab.metrics.MetricConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Host.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Laws/smithy/kotlin/runtime/net/Host;", "", "<init>", "()V", "Companion", "IpAddress", MetricConstants.MetricKey.DOMAIN, "Laws/smithy/kotlin/runtime/net/Host$Domain;", "Laws/smithy/kotlin/runtime/net/Host$IpAddress;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Host {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: Host.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/net/Host$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    public static final class Domain extends Host {
        public final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Domain(String name) {
            super(0);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public static Domain copy$default(Domain domain, String name, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                name = domain.name;
            }
            domain.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            return new Domain(name);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Domain) && Intrinsics.areEqual(this.name, ((Domain) obj).name);
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final String toString() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: Host.kt */
    public static final class IpAddress extends Host {
        public final IpAddr address;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IpAddress(IpAddr address) {
            super(0);
            Intrinsics.checkNotNullParameter(address, "address");
            this.address = address;
        }

        public static IpAddress copy$default(IpAddress ipAddress, IpAddr address, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                address = ipAddress.address;
            }
            ipAddress.getClass();
            Intrinsics.checkNotNullParameter(address, "address");
            return new IpAddress(address);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IpAddress) && Intrinsics.areEqual(this.address, ((IpAddress) obj).address);
        }

        public final int hashCode() {
            return this.address.hashCode();
        }

        public final String toString() {
            return this.address.toString();
        }
    }

    private Host() {
    }

    public /* synthetic */ Host(int i2) {
        this();
    }
}
