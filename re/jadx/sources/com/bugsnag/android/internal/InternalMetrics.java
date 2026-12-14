package com.bugsnag.android.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: InternalMetrics.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface InternalMetrics {
    void notifyAddCallback(String str);

    void notifyRemoveCallback(String str);

    void setBreadcrumbTrimMetrics(int i2, int i3);

    void setCallbackCounts(HashMap map);

    void setConfigDifferences(Map<String, ? extends Object> map);

    void setMetadataTrimMetrics(int i2, int i3);

    Map<String, Object> toJsonableMap();
}
