package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public interface ConnectionCallbacks {
    void onConnected(@Nullable Bundle bundle);

    void onConnectionSuspended(int i2);
}
