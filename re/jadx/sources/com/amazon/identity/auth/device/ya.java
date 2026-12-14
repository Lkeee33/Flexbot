package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPFuture;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ya implements bb {
    @Override // com.amazon.identity.auth.device.bb
    public final Bundle a() {
        throw new UnsupportedOperationException("getPrivacyRegulationsFromCacheOnly is not supported on FireOS");
    }

    @Override // com.amazon.identity.auth.device.bb
    public final MAPFuture<Bundle> a(Callback callback) {
        throw new UnsupportedOperationException("getPrivacyRegulations is not supported on FireOS");
    }
}
