package com.amazon.rabbit.android.data.device;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationStateStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/device/NavigationStateStore;", "", "<init>", "()V", "isReactNativeNavigationFlowActive", "", "()Z", "setReactNativeNavigationFlowActive", "(Z)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationStateStore {
    private static volatile boolean isReactNativeNavigationFlowActive;
    public static final NavigationStateStore INSTANCE = new NavigationStateStore();
    public static final int $stable = 8;

    private NavigationStateStore() {
    }

    public final boolean isReactNativeNavigationFlowActive() {
        return isReactNativeNavigationFlowActive;
    }

    public final void setReactNativeNavigationFlowActive(boolean z2) {
        isReactNativeNavigationFlowActive = z2;
    }
}
