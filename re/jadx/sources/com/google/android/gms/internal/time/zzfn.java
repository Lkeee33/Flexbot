package com.google.android.gms.internal.time;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfn {
    private static final zzfp zza = zzb(zzfp.zzd);

    private static zzfp zzb(String[] strArr) {
        zzfv zzfvVar;
        try {
            zzfvVar = zzfw.zza;
        } catch (NoClassDefFoundError unused) {
            zzfvVar = null;
        }
        if (zzfvVar != null) {
            return zzfvVar;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            try {
                return (zzfp) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th) {
                th = th;
                sb.append('\n');
                sb.append(str);
                sb.append(": ");
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb.append(th);
            }
        }
        throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
    }
}
