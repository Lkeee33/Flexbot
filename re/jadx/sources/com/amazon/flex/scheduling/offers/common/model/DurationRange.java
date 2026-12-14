package com.amazon.flex.scheduling.offers.common.model;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferFilterModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/DurationRange;", "", "startMinutes", "", "endMinutes", "rangeType", "Lcom/amazon/flex/scheduling/offers/common/model/RangeType;", "<init>", "(IILcom/amazon/flex/scheduling/offers/common/model/RangeType;)V", "getStartMinutes", "()I", "getEndMinutes", "getRangeType", "()Lcom/amazon/flex/scheduling/offers/common/model/RangeType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DurationRange {
    public static final int $stable = 0;
    private final int endMinutes;
    private final RangeType rangeType;
    private final int startMinutes;

    public DurationRange(int i2, int i3, RangeType rangeType) {
        Intrinsics.checkNotNullParameter(rangeType, "rangeType");
        this.startMinutes = i2;
        this.endMinutes = i3;
        this.rangeType = rangeType;
    }

    public static /* synthetic */ DurationRange copy$default(DurationRange durationRange, int i2, int i3, RangeType rangeType, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = durationRange.startMinutes;
        }
        if ((i4 & 2) != 0) {
            i3 = durationRange.endMinutes;
        }
        if ((i4 & 4) != 0) {
            rangeType = durationRange.rangeType;
        }
        return durationRange.copy(i2, i3, rangeType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartMinutes() {
        return this.startMinutes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEndMinutes() {
        return this.endMinutes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RangeType getRangeType() {
        return this.rangeType;
    }

    public final DurationRange copy(int startMinutes, int endMinutes, RangeType rangeType) {
        Intrinsics.checkNotNullParameter(rangeType, "rangeType");
        return new DurationRange(startMinutes, endMinutes, rangeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DurationRange)) {
            return false;
        }
        DurationRange durationRange = (DurationRange) other;
        return this.startMinutes == durationRange.startMinutes && this.endMinutes == durationRange.endMinutes && this.rangeType == durationRange.rangeType;
    }

    public final int getEndMinutes() {
        return this.endMinutes;
    }

    public final RangeType getRangeType() {
        return this.rangeType;
    }

    public final int getStartMinutes() {
        return this.startMinutes;
    }

    public int hashCode() {
        return this.rangeType.hashCode() + F$$ExternalSyntheticOutline0.m(this.endMinutes, Integer.hashCode(this.startMinutes) * 31, 31);
    }

    public String toString() {
        int i2 = this.startMinutes;
        int i3 = this.endMinutes;
        RangeType rangeType = this.rangeType;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("DurationRange(startMinutes=", i2, ", endMinutes=", i3, ", rangeType=");
        sbM.append(rangeType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
