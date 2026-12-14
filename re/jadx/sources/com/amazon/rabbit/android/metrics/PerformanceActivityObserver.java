package com.amazon.rabbit.android.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: PerformanceActivityObserver.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/metrics/PerformanceActivityObserver;", "", "getSessionName", "", "isObserving", "", "stopObserving", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PerformanceActivityObserver {
    String getSessionName();

    boolean isObserving();

    void stopObserving();
}
