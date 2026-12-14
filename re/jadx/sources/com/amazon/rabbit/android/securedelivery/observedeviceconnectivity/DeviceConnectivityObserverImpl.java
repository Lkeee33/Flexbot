package com.amazon.rabbit.android.securedelivery.observedeviceconnectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.amazon.rabbit.android.data.sync.broadcast.BroadcastIntentDefinitions;
import com.google.common.io.TempFileCreator$JavaNioCreator$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceConnectivityObserver.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\t2\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\nH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0004\u0018\u0001`\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/DeviceConnectivityObserverImpl;", "Landroid/content/BroadcastReceiver;", "Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/DeviceConnectivityObserver;", "localBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "<init>", "(Landroidx/localbroadcastmanager/content/LocalBroadcastManager;)V", "listener", "Lkotlin/Function0;", "", "Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/ConnectivityChangeListener;", "intentFilter", "Landroid/content/IntentFilter;", "onReceive", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "startObserver", "onConnectivityChanged", "stopObserver", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceConnectivityObserverImpl extends BroadcastReceiver implements DeviceConnectivityObserver {
    private final IntentFilter intentFilter;
    private Function0<Unit> listener;
    private final LocalBroadcastManager localBroadcastManager;

    public DeviceConnectivityObserverImpl(LocalBroadcastManager localBroadcastManager) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        this.localBroadcastManager = localBroadcastManager;
        this.intentFilter = TempFileCreator$JavaNioCreator$$ExternalSyntheticLambda1.m(BroadcastIntentDefinitions.INTENT_ACTION_NETWORK_AVAILABLE, BroadcastIntentDefinitions.INTENT_ACTION_NETWORK_UNAVAILABLE);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Function0<Unit> function0 = this.listener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.amazon.rabbit.android.securedelivery.observedeviceconnectivity.DeviceConnectivityObserver
    public void startObserver(Function0<Unit> onConnectivityChanged) {
        Intrinsics.checkNotNullParameter(onConnectivityChanged, "onConnectivityChanged");
        this.listener = onConnectivityChanged;
        this.localBroadcastManager.registerReceiver(this, this.intentFilter);
    }

    @Override // com.amazon.rabbit.android.securedelivery.observedeviceconnectivity.DeviceConnectivityObserver
    public void stopObserver() {
        this.listener = null;
        this.localBroadcastManager.unregisterReceiver(this);
    }
}
