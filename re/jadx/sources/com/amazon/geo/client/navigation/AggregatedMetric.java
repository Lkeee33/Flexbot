package com.amazon.geo.client.navigation;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class AggregatedMetric {
    final double mAvg;
    final int mCnt;
    final double mP0;
    final double mP100;
    final double mP50;
    final double mP99;

    public AggregatedMetric(double d2, double d3, double d4, double d5, double d6, int i2) {
        this.mP0 = d2;
        this.mP50 = d3;
        this.mP99 = d4;
        this.mP100 = d5;
        this.mAvg = d6;
        this.mCnt = i2;
    }

    public double getAvg() {
        return this.mAvg;
    }

    public int getCnt() {
        return this.mCnt;
    }

    public double getP0() {
        return this.mP0;
    }

    public double getP100() {
        return this.mP100;
    }

    public double getP50() {
        return this.mP50;
    }

    public double getP99() {
        return this.mP99;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AggregatedMetric{mP0=");
        sb.append(this.mP0);
        sb.append(",mP50=");
        sb.append(this.mP50);
        sb.append(",mP99=");
        sb.append(this.mP99);
        sb.append(",mP100=");
        sb.append(this.mP100);
        sb.append(",mAvg=");
        sb.append(this.mAvg);
        sb.append(",mCnt=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.mCnt, sb);
    }
}
