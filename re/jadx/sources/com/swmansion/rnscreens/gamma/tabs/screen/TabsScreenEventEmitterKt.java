package com.swmansion.rnscreens.gamma.tabs.screen;

import com.swmansion.rnscreens.utils.RNSLog;

/* JADX INFO: compiled from: TabsScreenEventEmitter.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TabsScreenEventEmitterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void logEventDispatch(int i2, String str) {
        RNSLog.INSTANCE.getClass();
        RNSLog.d(TabsScreenEventEmitter.TAG, "TabsScreen [" + i2 + "] emits event: " + str);
    }
}
