package com.amazon.rabbit.android.metrics.dcm;

/* JADX INFO: loaded from: classes28.dex */
public class DcmMetricsFactory {
    private static IDcmMetrics instance;

    public static IDcmMetrics getInstance() {
        if (instance == null) {
            instance = new DcmMetricsImpl();
        }
        return instance;
    }

    public static void setInstance(IDcmMetrics iDcmMetrics) {
        instance = iDcmMetrics;
    }
}
