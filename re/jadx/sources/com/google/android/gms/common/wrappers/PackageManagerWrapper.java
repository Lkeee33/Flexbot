package com.google.android.gms.common.wrappers;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class PackageManagerWrapper {

    @NonNull
    public final Context zza;

    public PackageManagerWrapper(@NonNull Context context) {
        this.zza = context;
    }

    @NonNull
    public final PackageInfo getPackageInfo(int i2, @NonNull String str) throws PackageManager.NameNotFoundException {
        return this.zza.getPackageManager().getPackageInfo(str, i2);
    }
}
