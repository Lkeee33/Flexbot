package com.amazon.identity.auth.device.api;

import android.os.Bundle;
import com.amazon.fireos.sdk.annotations.FireOsSdk;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class DefaultCallback implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final DefaultCallback f1171a = new DefaultCallback();

    public static Callback nullToDefault(Callback callback) {
        return callback == null ? f1171a : callback;
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    @FireOsSdk
    public void onError(Bundle bundle) {
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    @FireOsSdk
    public void onSuccess(Bundle bundle) {
    }
}
