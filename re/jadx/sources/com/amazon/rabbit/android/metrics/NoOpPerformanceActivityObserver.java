package com.amazon.rabbit.android.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformanceActivityMetrics.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/metrics/NoOpPerformanceActivityObserver;", "Lcom/amazon/rabbit/android/metrics/PerformanceActivityObserver;", "sessionName", "", "<init>", "(Ljava/lang/String;)V", "getSessionName", "isObserving", "", "stopObserving", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpPerformanceActivityObserver implements PerformanceActivityObserver {
    public static final int $stable = 0;
    private final String sessionName;

    public NoOpPerformanceActivityObserver(String sessionName) {
        Intrinsics.checkNotNullParameter(sessionName, "sessionName");
        this.sessionName = sessionName;
    }

    @Override // com.amazon.rabbit.android.metrics.PerformanceActivityObserver
    public String getSessionName() {
        return this.sessionName;
    }

    @Override // com.amazon.rabbit.android.metrics.PerformanceActivityObserver
    public boolean isObserving() {
        return false;
    }

    @Override // com.amazon.rabbit.android.metrics.PerformanceActivityObserver
    public void stopObserving() {
    }
}
