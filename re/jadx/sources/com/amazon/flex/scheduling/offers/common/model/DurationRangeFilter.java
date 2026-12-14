package com.amazon.flex.scheduling.offers.common.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferFilterModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/DurationRangeFilter;", "Lcom/amazon/flex/scheduling/offers/common/model/OfferFilter;", "durationRanges", "", "Lcom/amazon/flex/scheduling/offers/common/model/DurationRange;", "selectedDurationRange", "", "<init>", "(Ljava/util/List;Ljava/util/Set;)V", "getDurationRanges", "()Ljava/util/List;", "getSelectedDurationRange", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DurationRangeFilter extends OfferFilter {
    public static final int $stable = 8;
    private final List<DurationRange> durationRanges;
    private final Set<DurationRange> selectedDurationRange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DurationRangeFilter(List<DurationRange> durationRanges, Set<DurationRange> set) {
        super(null);
        Intrinsics.checkNotNullParameter(durationRanges, "durationRanges");
        this.durationRanges = durationRanges;
        this.selectedDurationRange = set;
    }

    public /* synthetic */ DurationRangeFilter(List list, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DurationRangeFilter copy$default(DurationRangeFilter durationRangeFilter, List list, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = durationRangeFilter.durationRanges;
        }
        if ((i2 & 2) != 0) {
            set = durationRangeFilter.selectedDurationRange;
        }
        return durationRangeFilter.copy(list, set);
    }

    public final List<DurationRange> component1() {
        return this.durationRanges;
    }

    public final Set<DurationRange> component2() {
        return this.selectedDurationRange;
    }

    public final DurationRangeFilter copy(List<DurationRange> durationRanges, Set<DurationRange> selectedDurationRange) {
        Intrinsics.checkNotNullParameter(durationRanges, "durationRanges");
        return new DurationRangeFilter(durationRanges, selectedDurationRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DurationRangeFilter)) {
            return false;
        }
        DurationRangeFilter durationRangeFilter = (DurationRangeFilter) other;
        return Intrinsics.areEqual(this.durationRanges, durationRangeFilter.durationRanges) && Intrinsics.areEqual(this.selectedDurationRange, durationRangeFilter.selectedDurationRange);
    }

    public final List<DurationRange> getDurationRanges() {
        return this.durationRanges;
    }

    public final Set<DurationRange> getSelectedDurationRange() {
        return this.selectedDurationRange;
    }

    public int hashCode() {
        int iHashCode = this.durationRanges.hashCode() * 31;
        Set<DurationRange> set = this.selectedDurationRange;
        return iHashCode + (set == null ? 0 : set.hashCode());
    }

    public String toString() {
        return "DurationRangeFilter(durationRanges=" + this.durationRanges + ", selectedDurationRange=" + this.selectedDurationRange + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
