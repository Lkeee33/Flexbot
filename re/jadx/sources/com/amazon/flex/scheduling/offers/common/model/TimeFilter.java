package com.amazon.flex.scheduling.offers.common.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.commonModels.TimeOfDay;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferFilterModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/TimeFilter;", "Lcom/amazon/flex/scheduling/offers/common/model/OfferFilter;", Extras.INSTANT_OFFER_START_TIME, "Lcom/amazon/rabbit/android/data/commonModels/TimeOfDay;", "endTime", "<init>", "(Lcom/amazon/rabbit/android/data/commonModels/TimeOfDay;Lcom/amazon/rabbit/android/data/commonModels/TimeOfDay;)V", "getStartTime", "()Lcom/amazon/rabbit/android/data/commonModels/TimeOfDay;", "getEndTime", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TimeFilter extends OfferFilter {
    public static final int $stable = 8;
    private final TimeOfDay endTime;
    private final TimeOfDay startTime;

    /* JADX WARN: Multi-variable type inference failed */
    public TimeFilter() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeFilter(TimeOfDay startTime, TimeOfDay endTime) {
        super(null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.startTime = startTime;
        this.endTime = endTime;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TimeFilter(TimeOfDay MIDNIGHT, TimeOfDay MIDNIGHT2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            MIDNIGHT = TimeOfDay.MIDNIGHT;
            Intrinsics.checkNotNullExpressionValue(MIDNIGHT, "MIDNIGHT");
        }
        if ((i2 & 2) != 0) {
            MIDNIGHT2 = TimeOfDay.MIDNIGHT;
            Intrinsics.checkNotNullExpressionValue(MIDNIGHT2, "MIDNIGHT");
        }
        this(MIDNIGHT, MIDNIGHT2);
    }

    public static /* synthetic */ TimeFilter copy$default(TimeFilter timeFilter, TimeOfDay timeOfDay, TimeOfDay timeOfDay2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            timeOfDay = timeFilter.startTime;
        }
        if ((i2 & 2) != 0) {
            timeOfDay2 = timeFilter.endTime;
        }
        return timeFilter.copy(timeOfDay, timeOfDay2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TimeOfDay getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TimeOfDay getEndTime() {
        return this.endTime;
    }

    public final TimeFilter copy(TimeOfDay startTime, TimeOfDay endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new TimeFilter(startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeFilter)) {
            return false;
        }
        TimeFilter timeFilter = (TimeFilter) other;
        return Intrinsics.areEqual(this.startTime, timeFilter.startTime) && Intrinsics.areEqual(this.endTime, timeFilter.endTime);
    }

    public final TimeOfDay getEndTime() {
        return this.endTime;
    }

    public final TimeOfDay getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return this.endTime.hashCode() + (this.startTime.hashCode() * 31);
    }

    public String toString() {
        return "TimeFilter(startTime=" + this.startTime + ", endTime=" + this.endTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
