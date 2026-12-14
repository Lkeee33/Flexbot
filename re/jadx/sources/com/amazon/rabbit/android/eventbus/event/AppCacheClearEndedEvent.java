package com.amazon.rabbit.android.eventbus.event;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AppCacheClearEndedEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/event/AppCacheClearEndedEvent;", "", "success", "", "totalClearedBytes", "", "<init>", "(ZJ)V", "getSuccess", "()Z", "getTotalClearedBytes", "()J", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppCacheClearEndedEvent {
    public static final int $stable = 0;
    private final boolean success;
    private final long totalClearedBytes;

    public AppCacheClearEndedEvent() {
        this(false, 0L, 3, null);
    }

    public AppCacheClearEndedEvent(boolean z2, long j2) {
        this.success = z2;
        this.totalClearedBytes = j2;
    }

    public /* synthetic */ AppCacheClearEndedEvent(boolean z2, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? 0L : j2);
    }

    public static /* synthetic */ AppCacheClearEndedEvent copy$default(AppCacheClearEndedEvent appCacheClearEndedEvent, boolean z2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = appCacheClearEndedEvent.success;
        }
        if ((i2 & 2) != 0) {
            j2 = appCacheClearEndedEvent.totalClearedBytes;
        }
        return appCacheClearEndedEvent.copy(z2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTotalClearedBytes() {
        return this.totalClearedBytes;
    }

    public final AppCacheClearEndedEvent copy(boolean success, long totalClearedBytes) {
        return new AppCacheClearEndedEvent(success, totalClearedBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppCacheClearEndedEvent)) {
            return false;
        }
        AppCacheClearEndedEvent appCacheClearEndedEvent = (AppCacheClearEndedEvent) other;
        return this.success == appCacheClearEndedEvent.success && this.totalClearedBytes == appCacheClearEndedEvent.totalClearedBytes;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final long getTotalClearedBytes() {
        return this.totalClearedBytes;
    }

    public int hashCode() {
        return Long.hashCode(this.totalClearedBytes) + (Boolean.hashCode(this.success) * 31);
    }

    public String toString() {
        return "AppCacheClearEndedEvent(success=" + this.success + ", totalClearedBytes=" + this.totalClearedBytes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
