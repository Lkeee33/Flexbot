package com.google.android.gms.time;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.time.trustedtime.OnNewTimeSignalAvailableListener;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public interface TrustedTimeClient {
    void addTimeSignalListener(@NonNull OnNewTimeSignalAvailableListener onNewTimeSignalAvailableListener);

    @Nullable
    Long computeCurrentUnixEpochMillis();
}
