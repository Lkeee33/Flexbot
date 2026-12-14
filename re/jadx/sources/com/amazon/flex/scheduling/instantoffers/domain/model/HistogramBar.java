package com.amazon.flex.scheduling.instantoffers.domain.model;

import a.F$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: HistogramBar.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/domain/model/HistogramBar;", "", Extras.INSTANT_OFFER_START_TIME, "", "endTime", "value", "", "<init>", "(JJD)V", "getStartTime", "()J", "getEndTime", "getValue", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HistogramBar {
    public static final int $stable = 0;
    private final long endTime;
    private final long startTime;
    private final double value;

    public HistogramBar(long j2, long j3, double d2) {
        this.startTime = j2;
        this.endTime = j3;
        this.value = d2;
    }

    public static /* synthetic */ HistogramBar copy$default(HistogramBar histogramBar, long j2, long j3, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = histogramBar.startTime;
        }
        long j4 = j2;
        if ((i2 & 2) != 0) {
            j3 = histogramBar.endTime;
        }
        long j5 = j3;
        if ((i2 & 4) != 0) {
            d2 = histogramBar.value;
        }
        return histogramBar.copy(j4, j5, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    public final HistogramBar copy(long startTime, long endTime, double value) {
        return new HistogramBar(startTime, endTime, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistogramBar)) {
            return false;
        }
        HistogramBar histogramBar = (HistogramBar) other;
        return this.startTime == histogramBar.startTime && this.endTime == histogramBar.endTime && Double.compare(this.value, histogramBar.value) == 0;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        return Double.hashCode(this.value) + F$$ExternalSyntheticOutline1.m(Long.hashCode(this.startTime) * 31, 31, this.endTime);
    }

    public String toString() {
        long j2 = this.startTime;
        long j3 = this.endTime;
        double d2 = this.value;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "HistogramBar(startTime=", ", endTime=");
        sbM.append(j3);
        return Geocode$$ExternalSyntheticOutline0.m(d2, ", value=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
