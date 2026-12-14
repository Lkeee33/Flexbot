package com.google.android.play.core.splitinstall;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class SplitInstallManagerFactory {
    private SplitInstallManagerFactory() {
    }

    @NonNull
    public static SplitInstallManager create(@NonNull Context context) {
        return (SplitInstallManager) ((zze) zzu.zza(context)).zzl.zza();
    }
}
