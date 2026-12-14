package com.amazon.geo.mapsv2.metrics.rendering;

import kotlin.Metadata;

/* JADX INFO: compiled from: RenderingMetric.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetric;", "", "<init>", "()V", "min", "", "max", "total", "frameCount", "", "getMin", "getMax", "getAvg", "addFrame", "", "value", "isEmpty", "", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RenderingMetric {
    private int frameCount;
    private double total;
    private double min = 2.147483647E9d;
    private double max = -2.147483648E9d;

    public final synchronized void addFrame(double value) {
        try {
            if (value < this.min) {
                this.min = value;
            }
            if (value > this.max) {
                this.max = value;
            }
            this.total += value;
            this.frameCount++;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final double getAvg() {
        int i2 = this.frameCount;
        if (i2 == 0) {
            return 0.0d;
        }
        return this.total / ((double) i2);
    }

    public final double getMax() {
        if (this.frameCount == 0) {
            return 0.0d;
        }
        return this.max;
    }

    public final double getMin() {
        if (this.frameCount == 0) {
            return 0.0d;
        }
        return this.min;
    }

    public final boolean isEmpty() {
        return getAvg() == 0.0d && getMax() == 0.0d && getMin() == 0.0d;
    }
}
