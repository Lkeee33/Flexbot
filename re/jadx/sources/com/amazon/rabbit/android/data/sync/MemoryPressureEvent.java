package com.amazon.rabbit.android.data.sync;

import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryPressureEvent.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/MemoryPressureEvent;", "", "level", "Lcom/amazon/rabbit/android/data/sync/MemoryPressureLevel;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "<init>", "(Lcom/amazon/rabbit/android/data/sync/MemoryPressureLevel;J)V", "getLevel", "()Lcom/amazon/rabbit/android/data/sync/MemoryPressureLevel;", "getTimestamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MemoryPressureEvent {
    public static final int $stable = 0;
    private final MemoryPressureLevel level;
    private final long timestamp;

    public MemoryPressureEvent(MemoryPressureLevel level, long j2) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
        this.timestamp = j2;
    }

    public /* synthetic */ MemoryPressureEvent(MemoryPressureLevel memoryPressureLevel, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(memoryPressureLevel, (i2 & 2) != 0 ? SystemClock.elapsedRealtime() : j2);
    }

    public static /* synthetic */ MemoryPressureEvent copy$default(MemoryPressureEvent memoryPressureEvent, MemoryPressureLevel memoryPressureLevel, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            memoryPressureLevel = memoryPressureEvent.level;
        }
        if ((i2 & 2) != 0) {
            j2 = memoryPressureEvent.timestamp;
        }
        return memoryPressureEvent.copy(memoryPressureLevel, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MemoryPressureLevel getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final MemoryPressureEvent copy(MemoryPressureLevel level, long timestamp) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new MemoryPressureEvent(level, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryPressureEvent)) {
            return false;
        }
        MemoryPressureEvent memoryPressureEvent = (MemoryPressureEvent) other;
        return this.level == memoryPressureEvent.level && this.timestamp == memoryPressureEvent.timestamp;
    }

    public final MemoryPressureLevel getLevel() {
        return this.level;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + (this.level.hashCode() * 31);
    }

    public String toString() {
        return "MemoryPressureEvent(level=" + this.level + ", timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
