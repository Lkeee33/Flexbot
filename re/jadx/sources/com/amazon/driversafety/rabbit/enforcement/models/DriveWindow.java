package com.amazon.driversafety.rabbit.enforcement.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriveWindow.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/models/DriveWindow;", "", "start", "", "end", "<init>", "(JLjava/lang/Long;)V", "getStart", "()J", "setStart", "(J)V", "getEnd", "()Ljava/lang/Long;", "setEnd", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "copy", "(JLjava/lang/Long;)Lcom/amazon/driversafety/rabbit/enforcement/models/DriveWindow;", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriveWindow {
    private Long end;
    private long start;

    public DriveWindow() {
        this(0L, null, 3, null);
    }

    public DriveWindow(long j2, Long l2) {
        this.start = j2;
        this.end = l2;
    }

    public /* synthetic */ DriveWindow(long j2, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : l2);
    }

    public static /* synthetic */ DriveWindow copy$default(DriveWindow driveWindow, long j2, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = driveWindow.start;
        }
        if ((i2 & 2) != 0) {
            l2 = driveWindow.end;
        }
        return driveWindow.copy(j2, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEnd() {
        return this.end;
    }

    public final DriveWindow copy(long start, Long end) {
        return new DriveWindow(start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriveWindow)) {
            return false;
        }
        DriveWindow driveWindow = (DriveWindow) other;
        return this.start == driveWindow.start && Intrinsics.areEqual(this.end, driveWindow.end);
    }

    public final Long getEnd() {
        return this.end;
    }

    public final long getStart() {
        return this.start;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.start) * 31;
        Long l2 = this.end;
        return iHashCode + (l2 == null ? 0 : l2.hashCode());
    }

    public final void setEnd(Long l2) {
        this.end = l2;
    }

    public final void setStart(long j2) {
        this.start = j2;
    }

    public String toString() {
        return "DriveWindow(start=" + this.start + ", end=" + this.end + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
