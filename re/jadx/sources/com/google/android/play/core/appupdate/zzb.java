package com.google.android.play.core.appupdate;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzb {
    private static zza zza;

    public static synchronized zza zza(Context context) {
        try {
            if (zza == null) {
                zza = new zzz(new zzi(com.google.android.play.core.appupdate.internal.zzz.zza(context)));
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}
