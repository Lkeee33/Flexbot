package com.amazon.identity.auth.device.api;

import android.os.Bundle;
import com.amazon.fireos.sdk.annotations.FireOsSdk;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface AccountMigrationCallback {
    @FireOsSdk
    void onAccountAdded(String str, Bundle bundle);

    @FireOsSdk
    void onError(Bundle bundle);

    @FireOsSdk
    void onPostAuthFlowFinished(Bundle bundle);
}
