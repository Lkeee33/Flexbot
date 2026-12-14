package com.amazon.weblab.mobile.metrics;

/* JADX INFO: loaded from: classes18.dex */
public interface IMobileWeblabMetricClient {
    void recordCounter(Metrics metrics, int i2);

    void recordTimer(Metrics metrics, double d2, boolean z2);

    IMobileWeblabMetric startTimer(Metrics metrics);
}
