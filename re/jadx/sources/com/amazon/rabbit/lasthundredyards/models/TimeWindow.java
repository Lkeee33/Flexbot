package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeWindow.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/TimeWindow;", "", Extras.INSTANT_OFFER_START_TIME, "Ljava/util/Date;", "endTime", "<init>", "(Ljava/util/Date;Ljava/util/Date;)V", "getStartTime", "()Ljava/util/Date;", "getEndTime", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TimeWindow {
    private final Date endTime;
    private final Date startTime;

    public TimeWindow(Date date, Date endTime) {
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.startTime = date;
        this.endTime = endTime;
    }

    public static /* synthetic */ TimeWindow copy$default(TimeWindow timeWindow, Date date, Date date2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = timeWindow.startTime;
        }
        if ((i2 & 2) != 0) {
            date2 = timeWindow.endTime;
        }
        return timeWindow.copy(date, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getEndTime() {
        return this.endTime;
    }

    public final TimeWindow copy(Date startTime, Date endTime) {
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new TimeWindow(startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeWindow)) {
            return false;
        }
        TimeWindow timeWindow = (TimeWindow) other;
        return Intrinsics.areEqual(this.startTime, timeWindow.startTime) && Intrinsics.areEqual(this.endTime, timeWindow.endTime);
    }

    public final Date getEndTime() {
        return this.endTime;
    }

    public final Date getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        Date date = this.startTime;
        return this.endTime.hashCode() + ((date == null ? 0 : date.hashCode()) * 31);
    }

    public String toString() {
        return "TimeWindow(startTime=" + this.startTime + ", endTime=" + this.endTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
