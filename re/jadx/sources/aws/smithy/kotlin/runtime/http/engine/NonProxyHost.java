package aws.smithy.kotlin.runtime.http.engine;

import androidx.compose.foundation.MagnifierElement$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvironmentProxySelector.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class NonProxyHost {
    public final String hostMatch;
    public final Integer port;

    public NonProxyHost(String hostMatch, Integer num) {
        Intrinsics.checkNotNullParameter(hostMatch, "hostMatch");
        this.hostMatch = hostMatch;
        this.port = num;
    }

    public static NonProxyHost copy$default(NonProxyHost nonProxyHost, String hostMatch, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            hostMatch = nonProxyHost.hostMatch;
        }
        if ((i2 & 2) != 0) {
            num = nonProxyHost.port;
        }
        nonProxyHost.getClass();
        Intrinsics.checkNotNullParameter(hostMatch, "hostMatch");
        return new NonProxyHost(hostMatch, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NonProxyHost)) {
            return false;
        }
        NonProxyHost nonProxyHost = (NonProxyHost) obj;
        return Intrinsics.areEqual(this.hostMatch, nonProxyHost.hostMatch) && Intrinsics.areEqual(this.port, nonProxyHost.port);
    }

    public final int hashCode() {
        int iHashCode = this.hostMatch.hashCode() * 31;
        Integer num = this.port;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NonProxyHost(hostMatch=");
        sb.append(this.hostMatch);
        sb.append(", port=");
        return MagnifierElement$$ExternalSyntheticOutline1.m(sb, this.port, ')');
    }
}
