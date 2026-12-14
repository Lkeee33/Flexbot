package com.amazon.location.model.modeoftransport;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParkingProcessingMetrics.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/amazon/location/model/modeoftransport/ParkingProcessingMetrics;", "", "smoothingAlgorithm", "", "locationsInTrace", "", "locationsInTraceSmoothed", "traceAgeFrom", "Ljava/util/Date;", "traceAgeTo", "calculationDurationMs", "<init>", "(Ljava/lang/String;IILjava/util/Date;Ljava/util/Date;I)V", "getSmoothingAlgorithm", "()Ljava/lang/String;", "getLocationsInTrace", "()I", "getLocationsInTraceSmoothed", "getTraceAgeFrom", "()Ljava/util/Date;", "getTraceAgeTo", "getCalculationDurationMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParkingProcessingMetrics {
    private final int calculationDurationMs;
    private final int locationsInTrace;
    private final int locationsInTraceSmoothed;
    private final String smoothingAlgorithm;
    private final Date traceAgeFrom;
    private final Date traceAgeTo;

    public ParkingProcessingMetrics(String str, int i2, int i3, Date date, Date date2, int i4) {
        this.smoothingAlgorithm = str;
        this.locationsInTrace = i2;
        this.locationsInTraceSmoothed = i3;
        this.traceAgeFrom = date;
        this.traceAgeTo = date2;
        this.calculationDurationMs = i4;
    }

    public static /* synthetic */ ParkingProcessingMetrics copy$default(ParkingProcessingMetrics parkingProcessingMetrics, String str, int i2, int i3, Date date, Date date2, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = parkingProcessingMetrics.smoothingAlgorithm;
        }
        if ((i5 & 2) != 0) {
            i2 = parkingProcessingMetrics.locationsInTrace;
        }
        if ((i5 & 4) != 0) {
            i3 = parkingProcessingMetrics.locationsInTraceSmoothed;
        }
        if ((i5 & 8) != 0) {
            date = parkingProcessingMetrics.traceAgeFrom;
        }
        if ((i5 & 16) != 0) {
            date2 = parkingProcessingMetrics.traceAgeTo;
        }
        if ((i5 & 32) != 0) {
            i4 = parkingProcessingMetrics.calculationDurationMs;
        }
        Date date3 = date2;
        int i6 = i4;
        return parkingProcessingMetrics.copy(str, i2, i3, date, date3, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSmoothingAlgorithm() {
        return this.smoothingAlgorithm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLocationsInTrace() {
        return this.locationsInTrace;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLocationsInTraceSmoothed() {
        return this.locationsInTraceSmoothed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getTraceAgeFrom() {
        return this.traceAgeFrom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getTraceAgeTo() {
        return this.traceAgeTo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCalculationDurationMs() {
        return this.calculationDurationMs;
    }

    public final ParkingProcessingMetrics copy(String smoothingAlgorithm, int locationsInTrace, int locationsInTraceSmoothed, Date traceAgeFrom, Date traceAgeTo, int calculationDurationMs) {
        return new ParkingProcessingMetrics(smoothingAlgorithm, locationsInTrace, locationsInTraceSmoothed, traceAgeFrom, traceAgeTo, calculationDurationMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkingProcessingMetrics)) {
            return false;
        }
        ParkingProcessingMetrics parkingProcessingMetrics = (ParkingProcessingMetrics) other;
        return Intrinsics.areEqual(this.smoothingAlgorithm, parkingProcessingMetrics.smoothingAlgorithm) && this.locationsInTrace == parkingProcessingMetrics.locationsInTrace && this.locationsInTraceSmoothed == parkingProcessingMetrics.locationsInTraceSmoothed && Intrinsics.areEqual(this.traceAgeFrom, parkingProcessingMetrics.traceAgeFrom) && Intrinsics.areEqual(this.traceAgeTo, parkingProcessingMetrics.traceAgeTo) && this.calculationDurationMs == parkingProcessingMetrics.calculationDurationMs;
    }

    public final int getCalculationDurationMs() {
        return this.calculationDurationMs;
    }

    public final int getLocationsInTrace() {
        return this.locationsInTrace;
    }

    public final int getLocationsInTraceSmoothed() {
        return this.locationsInTraceSmoothed;
    }

    public final String getSmoothingAlgorithm() {
        return this.smoothingAlgorithm;
    }

    public final Date getTraceAgeFrom() {
        return this.traceAgeFrom;
    }

    public final Date getTraceAgeTo() {
        return this.traceAgeTo;
    }

    public int hashCode() {
        String str = this.smoothingAlgorithm;
        int iM = F$$ExternalSyntheticOutline0.m(this.locationsInTraceSmoothed, F$$ExternalSyntheticOutline0.m(this.locationsInTrace, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        Date date = this.traceAgeFrom;
        int iHashCode = (iM + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.traceAgeTo;
        return Integer.hashCode(this.calculationDurationMs) + ((iHashCode + (date2 != null ? date2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.smoothingAlgorithm;
        int i2 = this.locationsInTrace;
        int i3 = this.locationsInTraceSmoothed;
        Date date = this.traceAgeFrom;
        Date date2 = this.traceAgeTo;
        int i4 = this.calculationDurationMs;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "ParkingProcessingMetrics(smoothingAlgorithm=", str, ", locationsInTrace=", ", locationsInTraceSmoothed=");
        sbM.append(i3);
        sbM.append(", traceAgeFrom=");
        sbM.append(date);
        sbM.append(", traceAgeTo=");
        sbM.append(date2);
        sbM.append(", calculationDurationMs=");
        sbM.append(i4);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
