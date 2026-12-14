package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.zzbr;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzu {
    private static zzp zza;

    public static synchronized zzp zza(Context context) {
        try {
            if (zza == null) {
                zza = new zze(new zzac(zzbr.zza(context)));
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}
