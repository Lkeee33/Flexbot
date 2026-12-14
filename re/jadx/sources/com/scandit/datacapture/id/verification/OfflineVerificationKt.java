package com.scandit.datacapture.id.verification;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: OfflineVerification.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OfflineVerificationKt {
    public static final void tryEnableOfflineVerification() throws IllegalAccessException, InvocationTargetException {
        try {
            Class.forName("com.scandit.datacapture.idaamvabarcodeverification.internal.sdk.AamvaBarcodeVerificationInitializer").getMethod("init", null).invoke(null, null);
        } catch (ClassNotFoundException unused) {
        }
    }
}
