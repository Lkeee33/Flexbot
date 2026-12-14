package com.amazon.rabbit.android.data.manager;

import com.amazon.rabbit.android.data.preferences.RabbitPreferences;

/* JADX INFO: compiled from: DeviceBootSessionProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/DeviceBootSessionProvider;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "getSessionId", "", "checkAndUpdateSessionId", "", "onDeviceRebooted", "RabbitPlatformLegacy-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceBootSessionProvider extends RabbitPreferences {
    void checkAndUpdateSessionId();

    String getSessionId();

    void onDeviceRebooted();
}
