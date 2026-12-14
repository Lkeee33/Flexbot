package com.amazon.rabbit.breaks.data.itinerary;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BreakStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/BreakStatus;", "", "breakId", "", "breakStartTime", "", "breakState", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;I)V", "getBreakId", "()Ljava/lang/String;", "getBreakStartTime", "()Ljava/lang/Long;", "setBreakStartTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getBreakState", "()I", "setBreakState", "(I)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;I)Lcom/amazon/rabbit/breaks/data/itinerary/BreakStatus;", "equals", "", "other", "hashCode", "toString", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BreakStatus {
    private final String breakId;
    private Long breakStartTime;
    private int breakState;

    public BreakStatus(String breakId, Long l2, int i2) {
        Intrinsics.checkNotNullParameter(breakId, "breakId");
        this.breakId = breakId;
        this.breakStartTime = l2;
        this.breakState = i2;
    }

    public static /* synthetic */ BreakStatus copy$default(BreakStatus breakStatus, String str, Long l2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = breakStatus.breakId;
        }
        if ((i3 & 2) != 0) {
            l2 = breakStatus.breakStartTime;
        }
        if ((i3 & 4) != 0) {
            i2 = breakStatus.breakState;
        }
        return breakStatus.copy(str, l2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBreakId() {
        return this.breakId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getBreakStartTime() {
        return this.breakStartTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBreakState() {
        return this.breakState;
    }

    public final BreakStatus copy(String breakId, Long breakStartTime, int breakState) {
        Intrinsics.checkNotNullParameter(breakId, "breakId");
        return new BreakStatus(breakId, breakStartTime, breakState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakStatus)) {
            return false;
        }
        BreakStatus breakStatus = (BreakStatus) other;
        return Intrinsics.areEqual(this.breakId, breakStatus.breakId) && Intrinsics.areEqual(this.breakStartTime, breakStatus.breakStartTime) && this.breakState == breakStatus.breakState;
    }

    public final String getBreakId() {
        return this.breakId;
    }

    public final Long getBreakStartTime() {
        return this.breakStartTime;
    }

    public final int getBreakState() {
        return this.breakState;
    }

    public int hashCode() {
        int iHashCode = this.breakId.hashCode() * 31;
        Long l2 = this.breakStartTime;
        return Integer.hashCode(this.breakState) + ((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31);
    }

    public final void setBreakStartTime(Long l2) {
        this.breakStartTime = l2;
    }

    public final void setBreakState(int i2) {
        this.breakState = i2;
    }

    public String toString() {
        String str = this.breakId;
        Long l2 = this.breakStartTime;
        int i2 = this.breakState;
        StringBuilder sb = new StringBuilder("BreakStatus(breakId=");
        sb.append(str);
        sb.append(", breakStartTime=");
        sb.append(l2);
        sb.append(", breakState=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sb);
    }
}
