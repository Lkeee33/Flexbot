package aws.smithy.kotlin.runtime.io;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealSdkByteChannel.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ClosedSentinel {
    public final Throwable cause;

    public ClosedSentinel(Throwable th) {
        this.cause = th;
    }

    public static ClosedSentinel copy$default(ClosedSentinel closedSentinel, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = closedSentinel.cause;
        }
        closedSentinel.getClass();
        return new ClosedSentinel(th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClosedSentinel) && Intrinsics.areEqual(this.cause, ((ClosedSentinel) obj).cause);
    }

    public final int hashCode() {
        Throwable th = this.cause;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public final String toString() {
        return "ClosedSentinel(cause=" + this.cause + ')';
    }
}
