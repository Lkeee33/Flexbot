package com.google.android.gms.internal.time;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfe {
    private static final zzez zza = new zzfc();
    private static final zzey zzb = new zzfd();

    public static zzew zza(Set set) {
        zzew zzewVar = new zzew(zza);
        zzewVar.zzf = zzb;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzewVar.zzg((zzdq) it.next());
        }
        return zzewVar;
    }
}
