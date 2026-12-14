package com.amazon.geo.client.navigation;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ParkingProcessingMetrics {
    final int mCalculationDurationMs;
    final int mLocationsInTrace;
    final int mLocationsInTraceSmoothed;
    final String mSmoothingAlgorithm;
    final Date mTraceAgeFrom;
    final Date mTraceAgeTo;

    public ParkingProcessingMetrics(String str, int i2, int i3, Date date, Date date2, int i4) {
        this.mSmoothingAlgorithm = str;
        this.mLocationsInTrace = i2;
        this.mLocationsInTraceSmoothed = i3;
        this.mTraceAgeFrom = date;
        this.mTraceAgeTo = date2;
        this.mCalculationDurationMs = i4;
    }

    public int getCalculationDurationMs() {
        return this.mCalculationDurationMs;
    }

    public int getLocationsInTrace() {
        return this.mLocationsInTrace;
    }

    public int getLocationsInTraceSmoothed() {
        return this.mLocationsInTraceSmoothed;
    }

    public String getSmoothingAlgorithm() {
        return this.mSmoothingAlgorithm;
    }

    public Date getTraceAgeFrom() {
        return this.mTraceAgeFrom;
    }

    public Date getTraceAgeTo() {
        return this.mTraceAgeTo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ParkingProcessingMetrics{mSmoothingAlgorithm=");
        sb.append(this.mSmoothingAlgorithm);
        sb.append(",mLocationsInTrace=");
        sb.append(this.mLocationsInTrace);
        sb.append(",mLocationsInTraceSmoothed=");
        sb.append(this.mLocationsInTraceSmoothed);
        sb.append(",mTraceAgeFrom=");
        sb.append(this.mTraceAgeFrom);
        sb.append(",mTraceAgeTo=");
        sb.append(this.mTraceAgeTo);
        sb.append(",mCalculationDurationMs=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.mCalculationDurationMs, sb);
    }
}
