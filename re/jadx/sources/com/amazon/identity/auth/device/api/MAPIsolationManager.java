package com.amazon.identity.auth.device.api;

import android.content.Context;
import com.amazon.identity.auth.device.framework.IsolatedModeSwitcher;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class MAPIsolationManager {
    private MAPIsolationManager() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static synchronized boolean clientDrivenSwitchAppToIsolatedMode(Context context) {
        return IsolatedModeSwitcher.clientDrivenSwitchAppToIsolatedMode(context);
    }

    public static synchronized boolean clientDrivenSwitchAppToSSOMode(Context context) {
        return IsolatedModeSwitcher.clientDrivenSwitchAppToSSOMode(context);
    }

    public static synchronized boolean isAppInIsolatedMode(Context context) {
        return IsolatedModeSwitcher.isAppInIsolatedMode(context);
    }

    public static synchronized boolean isAppInSealedIsolationMode(Context context) {
        return IsolatedModeSwitcher.isAppInSealedIsolatedMode(context);
    }
}
