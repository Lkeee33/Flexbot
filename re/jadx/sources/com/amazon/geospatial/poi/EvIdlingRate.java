package com.amazon.geospatial.poi;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvStationPointOfInterestInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/amazon/geospatial/poi/EvIdlingRate;", "", "minDuration", "", "maxDuration", "rate", "", "stepSize", "<init>", "(ILjava/lang/Integer;DI)V", "getMinDuration", "()I", "getMaxDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRate", "()D", "getStepSize", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Integer;DI)Lcom/amazon/geospatial/poi/EvIdlingRate;", "equals", "", "other", "hashCode", "toString", "", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvIdlingRate {
    private final Integer maxDuration;
    private final int minDuration;
    private final double rate;
    private final int stepSize;

    public EvIdlingRate(int i2, Integer num, double d2, int i3) {
        this.minDuration = i2;
        this.maxDuration = num;
        this.rate = d2;
        this.stepSize = i3;
    }

    public /* synthetic */ EvIdlingRate(int i2, Integer num, double d2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i4 & 2) != 0 ? null : num, d2, i3);
    }

    public static /* synthetic */ EvIdlingRate copy$default(EvIdlingRate evIdlingRate, int i2, Integer num, double d2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = evIdlingRate.minDuration;
        }
        if ((i4 & 2) != 0) {
            num = evIdlingRate.maxDuration;
        }
        if ((i4 & 4) != 0) {
            d2 = evIdlingRate.rate;
        }
        if ((i4 & 8) != 0) {
            i3 = evIdlingRate.stepSize;
        }
        int i5 = i3;
        return evIdlingRate.copy(i2, num, d2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinDuration() {
        return this.minDuration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxDuration() {
        return this.maxDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getRate() {
        return this.rate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStepSize() {
        return this.stepSize;
    }

    public final EvIdlingRate copy(int minDuration, Integer maxDuration, double rate, int stepSize) {
        return new EvIdlingRate(minDuration, maxDuration, rate, stepSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvIdlingRate)) {
            return false;
        }
        EvIdlingRate evIdlingRate = (EvIdlingRate) other;
        return this.minDuration == evIdlingRate.minDuration && Intrinsics.areEqual(this.maxDuration, evIdlingRate.maxDuration) && Double.compare(this.rate, evIdlingRate.rate) == 0 && this.stepSize == evIdlingRate.stepSize;
    }

    public final Integer getMaxDuration() {
        return this.maxDuration;
    }

    public final int getMinDuration() {
        return this.minDuration;
    }

    public final double getRate() {
        return this.rate;
    }

    public final int getStepSize() {
        return this.stepSize;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.minDuration) * 31;
        Integer num = this.maxDuration;
        return Integer.hashCode(this.stepSize) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.rate, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public String toString() {
        return "EvIdlingRate(minDuration=" + this.minDuration + ", maxDuration=" + this.maxDuration + ", rate=" + this.rate + ", stepSize=" + this.stepSize + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
