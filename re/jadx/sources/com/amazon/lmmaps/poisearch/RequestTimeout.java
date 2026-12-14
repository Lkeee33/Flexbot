package com.amazon.lmmaps.poisearch;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lmmaps/poisearch/RequestTimeout;", "", "requestTimeoutMillis", "", "<init>", "(J)V", "getRequestTimeoutMillis", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RequestTimeout {
    public static final long DEFAULT_REQUEST_TIMEOUT = 2000;
    private final long requestTimeoutMillis;

    public RequestTimeout() {
        this(0L, 1, null);
    }

    public RequestTimeout(long j2) {
        this.requestTimeoutMillis = j2;
    }

    public /* synthetic */ RequestTimeout(long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 2000L : j2);
    }

    public static /* synthetic */ RequestTimeout copy$default(RequestTimeout requestTimeout, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = requestTimeout.requestTimeoutMillis;
        }
        return requestTimeout.copy(j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRequestTimeoutMillis() {
        return this.requestTimeoutMillis;
    }

    public final RequestTimeout copy(long requestTimeoutMillis) {
        return new RequestTimeout(requestTimeoutMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RequestTimeout) && this.requestTimeoutMillis == ((RequestTimeout) other).requestTimeoutMillis;
    }

    public final long getRequestTimeoutMillis() {
        return this.requestTimeoutMillis;
    }

    public int hashCode() {
        return Long.hashCode(this.requestTimeoutMillis);
    }

    public String toString() {
        return MuxerUtil$$ExternalSyntheticOutline0.m(this.requestTimeoutMillis, "RequestTimeout(requestTimeoutMillis=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
