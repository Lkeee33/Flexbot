package com.amazon.lastmile.mobile.network.rfcomm.transport;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: RfcommSocketOptions.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/network/rfcomm/transport/RfcommSocketOptions;", "", "socketTimeoutMs", "", "<init>", "(J)V", "getSocketTimeoutMs", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RfcommSocketOptions {
    private final long socketTimeoutMs;

    public RfcommSocketOptions(long j2) {
        this.socketTimeoutMs = j2;
    }

    public static /* synthetic */ RfcommSocketOptions copy$default(RfcommSocketOptions rfcommSocketOptions, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = rfcommSocketOptions.socketTimeoutMs;
        }
        return rfcommSocketOptions.copy(j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSocketTimeoutMs() {
        return this.socketTimeoutMs;
    }

    public final RfcommSocketOptions copy(long socketTimeoutMs) {
        return new RfcommSocketOptions(socketTimeoutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RfcommSocketOptions) && this.socketTimeoutMs == ((RfcommSocketOptions) other).socketTimeoutMs;
    }

    public final long getSocketTimeoutMs() {
        return this.socketTimeoutMs;
    }

    public int hashCode() {
        return Long.hashCode(this.socketTimeoutMs);
    }

    public String toString() {
        return MuxerUtil$$ExternalSyntheticOutline0.m(this.socketTimeoutMs, "RfcommSocketOptions(socketTimeoutMs=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
