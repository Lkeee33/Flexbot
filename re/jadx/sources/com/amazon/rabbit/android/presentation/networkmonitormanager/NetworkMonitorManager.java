package com.amazon.rabbit.android.presentation.networkmonitormanager;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkMonitorManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/networkmonitormanager/NetworkMonitorManager;", "", "monitorConnection", "", "context", "Landroid/content/Context;", "stopMonitoringConnection", "configure", "contract", "Lcom/amazon/rabbit/android/presentation/networkmonitormanager/NetworkBlockingContract;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NetworkMonitorManager {
    void configure(NetworkBlockingContract contract);

    void monitorConnection(Context context);

    void stopMonitoringConnection();
}
