package com.amazon.geo.client.navigation;

import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class AggregatedValues {
    final double mAverage;
    final int mCount;
    final double mMaximum;
    final double mMinimum;
    final double mP25Value;
    final double mP50Value;
    final double mP75Value;
    final double mP95Value;
    final double mP99Value;
    final double mStdDev;

    public AggregatedValues(int i2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
        this.mCount = i2;
        this.mAverage = d2;
        this.mStdDev = d3;
        this.mMinimum = d4;
        this.mP25Value = d5;
        this.mP50Value = d6;
        this.mP75Value = d7;
        this.mP95Value = d8;
        this.mP99Value = d9;
        this.mMaximum = d10;
    }

    public double getAverage() {
        return this.mAverage;
    }

    public int getCount() {
        return this.mCount;
    }

    public double getMaximum() {
        return this.mMaximum;
    }

    public double getMinimum() {
        return this.mMinimum;
    }

    public double getP25Value() {
        return this.mP25Value;
    }

    public double getP50Value() {
        return this.mP50Value;
    }

    public double getP75Value() {
        return this.mP75Value;
    }

    public double getP95Value() {
        return this.mP95Value;
    }

    public double getP99Value() {
        return this.mP99Value;
    }

    public double getStdDev() {
        return this.mStdDev;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AggregatedValues{mCount=");
        sb.append(this.mCount);
        sb.append(",mAverage=");
        sb.append(this.mAverage);
        sb.append(",mStdDev=");
        sb.append(this.mStdDev);
        sb.append(",mMinimum=");
        sb.append(this.mMinimum);
        sb.append(",mP25Value=");
        sb.append(this.mP25Value);
        sb.append(",mP50Value=");
        sb.append(this.mP50Value);
        sb.append(",mP75Value=");
        sb.append(this.mP75Value);
        sb.append(",mP95Value=");
        sb.append(this.mP95Value);
        sb.append(",mP99Value=");
        sb.append(this.mP99Value);
        sb.append(",mMaximum=");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.mMaximum, VectorFormat.DEFAULT_SUFFIX);
    }
}
