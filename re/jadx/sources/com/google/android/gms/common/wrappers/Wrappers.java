package com.google.android.gms.common.wrappers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public class Wrappers {
    private static final Wrappers zzb = new Wrappers();

    @Nullable
    public PackageManagerWrapper zza = null;

    @NonNull
    public static PackageManagerWrapper packageManager(@NonNull Context context) {
        PackageManagerWrapper packageManagerWrapper;
        Wrappers wrappers = zzb;
        synchronized (wrappers) {
            try {
                if (wrappers.zza == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    wrappers.zza = new PackageManagerWrapper(context);
                }
                packageManagerWrapper = wrappers.zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return packageManagerWrapper;
    }
}
