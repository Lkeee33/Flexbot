package com.amazon.rabbit.android.log.metrics;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import kotlin.Metadata;

/* JADX INFO: compiled from: PeriodicMetricsRecorder.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/log/metrics/PeriodicMetricsRecorder;", "", "startNewCycle", "", "stopCurrentCycle", "getIntentFilter", "Landroid/content/IntentFilter;", "getBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PeriodicMetricsRecorder {
    BroadcastReceiver getBroadcastReceiver();

    IntentFilter getIntentFilter();

    void startNewCycle();

    void stopCurrentCycle();
}
