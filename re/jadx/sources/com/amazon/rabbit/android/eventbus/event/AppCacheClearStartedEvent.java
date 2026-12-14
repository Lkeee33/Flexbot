package com.amazon.rabbit.android.eventbus.event;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AppCacheClearStartedEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/event/AppCacheClearStartedEvent;", "", "cacheSizeBytes", "", "<init>", "(J)V", "getCacheSizeBytes", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppCacheClearStartedEvent {
    public static final int $stable = 0;
    private final long cacheSizeBytes;

    public AppCacheClearStartedEvent() {
        this(0L, 1, null);
    }

    public AppCacheClearStartedEvent(long j2) {
        this.cacheSizeBytes = j2;
    }

    public /* synthetic */ AppCacheClearStartedEvent(long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2);
    }

    public static /* synthetic */ AppCacheClearStartedEvent copy$default(AppCacheClearStartedEvent appCacheClearStartedEvent, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = appCacheClearStartedEvent.cacheSizeBytes;
        }
        return appCacheClearStartedEvent.copy(j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCacheSizeBytes() {
        return this.cacheSizeBytes;
    }

    public final AppCacheClearStartedEvent copy(long cacheSizeBytes) {
        return new AppCacheClearStartedEvent(cacheSizeBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AppCacheClearStartedEvent) && this.cacheSizeBytes == ((AppCacheClearStartedEvent) other).cacheSizeBytes;
    }

    public final long getCacheSizeBytes() {
        return this.cacheSizeBytes;
    }

    public int hashCode() {
        return Long.hashCode(this.cacheSizeBytes);
    }

    public String toString() {
        return MuxerUtil$$ExternalSyntheticOutline0.m(this.cacheSizeBytes, "AppCacheClearStartedEvent(cacheSizeBytes=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
