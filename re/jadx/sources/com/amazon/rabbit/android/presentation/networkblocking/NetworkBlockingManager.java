package com.amazon.rabbit.android.presentation.networkblocking;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.networkmonitormanager.NetworkBlockingContract;
import com.amazon.rabbit.android.presentation.networkmonitormanager.NetworkMonitorManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkBlockingManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/networkblocking/NetworkBlockingManager;", "", "networkBlockingMonitor", "Lcom/amazon/rabbit/android/presentation/networkmonitormanager/NetworkMonitorManager;", "<init>", "(Lcom/amazon/rabbit/android/presentation/networkmonitormanager/NetworkMonitorManager;)V", "monitorConnection", "", "context", "Landroid/content/Context;", "stopMonitoringConnection", "configure", "contract", "Lcom/amazon/rabbit/android/presentation/networkmonitormanager/NetworkBlockingContract;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkBlockingManager {
    public static final int $stable = 8;
    private final NetworkMonitorManager networkBlockingMonitor;

    @Inject
    public NetworkBlockingManager(NetworkMonitorManager networkBlockingMonitor) {
        Intrinsics.checkNotNullParameter(networkBlockingMonitor, "networkBlockingMonitor");
        this.networkBlockingMonitor = networkBlockingMonitor;
    }

    public final void configure(NetworkBlockingContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        this.networkBlockingMonitor.configure(contract);
    }

    public final void monitorConnection(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.networkBlockingMonitor.monitorConnection(context);
    }

    public final void stopMonitoringConnection() {
        this.networkBlockingMonitor.stopMonitoringConnection();
    }
}
