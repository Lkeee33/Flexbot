package com.amazon.rabbit.android.securedelivery.observedeviceconnectivity;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DeviceConnectivityObserver.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00030\u0005j\u0002`\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/DeviceConnectivityObserver;", "", "startObserver", "", "onConnectivityChanged", "Lkotlin/Function0;", "Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/ConnectivityChangeListener;", "stopObserver", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceConnectivityObserver {
    void startObserver(Function0<Unit> onConnectivityChanged);

    void stopObserver();
}
