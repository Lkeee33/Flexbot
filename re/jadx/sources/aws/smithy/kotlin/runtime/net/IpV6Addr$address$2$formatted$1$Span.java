package aws.smithy.kotlin.runtime.net;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: IpV6Addr.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class IpV6Addr$address$2$formatted$1$Span {
    public int len;
    public int start;

    public IpV6Addr$address$2$formatted$1$Span(int i2, int i3) {
        this.start = i2;
        this.len = i3;
    }

    public static IpV6Addr$address$2$formatted$1$Span copy$default(IpV6Addr$address$2$formatted$1$Span ipV6Addr$address$2$formatted$1$Span, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = ipV6Addr$address$2$formatted$1$Span.start;
        }
        if ((i4 & 2) != 0) {
            i3 = ipV6Addr$address$2$formatted$1$Span.len;
        }
        ipV6Addr$address$2$formatted$1$Span.getClass();
        return new IpV6Addr$address$2$formatted$1$Span(i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpV6Addr$address$2$formatted$1$Span)) {
            return false;
        }
        IpV6Addr$address$2$formatted$1$Span ipV6Addr$address$2$formatted$1$Span = (IpV6Addr$address$2$formatted$1$Span) obj;
        return this.start == ipV6Addr$address$2$formatted$1$Span.start && this.len == ipV6Addr$address$2$formatted$1$Span.len;
    }

    public final int hashCode() {
        return Integer.hashCode(this.len) + (Integer.hashCode(this.start) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Span(start=");
        sb.append(this.start);
        sb.append(", len=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.len, ')');
    }
}
